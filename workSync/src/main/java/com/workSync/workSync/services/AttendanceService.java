package com.workSync.workSync.services;

import com.workSync.workSync.dtos.AttendanceRequestDTO;
import com.workSync.workSync.models.Attendance;
import com.workSync.workSync.repositories.AttendanceRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final AccessService accessService;

    public AttendanceService(AttendanceRepository attendanceRepository, AccessService accessService) {
        this.attendanceRepository = attendanceRepository;
        this.accessService = accessService;
    }

    public Attendance getById(int id) {
        Attendance item = attendanceRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("Attendance not found");
        }
        return item;
    }

    public List<Attendance> getAll() { return attendanceRepository.getAll(); }

    public List<Attendance> getMine(UserDetails user) {
        return attendanceRepository.getByEmployee(accessService.current(user).getEmployeeId());
    }

    public List<Attendance> getTeam(UserDetails user) {
        return attendanceRepository.getByManager(accessService.current(user).getEmployeeId());
    }

    @Transactional
    public int checkIn(UserDetails user) {
        int employeeId = accessService.current(user).getEmployeeId();
        java.time.LocalDate today = java.time.LocalDate.now();
        if (attendanceRepository.getByDate(employeeId, today) != null) {
            throw new IllegalArgumentException("Already checked in today");
        }
        return attendanceRepository.add(employeeId, today, LocalTime.now().withNano(0), null);
    }

    @Transactional
    public void checkOut(UserDetails user) {
        int employeeId = accessService.current(user).getEmployeeId();
        Attendance a = attendanceRepository.getByDate(employeeId, java.time.LocalDate.now());
        if (a == null || a.getCheckOut() != null) {
            throw new IllegalArgumentException("No open check-in for today");
        }
        attendanceRepository.update(a.getAttendanceId(), employeeId, a.getWorkDate(), a.getCheckIn(),
                LocalTime.now().withNano(0));
    }

    // HR correction
    public void update(int id, AttendanceRequestDTO body) {
        Attendance a = getById(id);
        if (body.getCheckIn() == null
                || (body.getCheckOut() != null && body.getCheckOut().isBefore(body.getCheckIn()))) {
            throw new IllegalArgumentException("Invalid times");
        }
        attendanceRepository.update(id, a.getEmployeeId(), a.getWorkDate(), body.getCheckIn(), body.getCheckOut());
    }

    public void delete(int id) {
        getById(id);
        attendanceRepository.delete(id);
    }
}
