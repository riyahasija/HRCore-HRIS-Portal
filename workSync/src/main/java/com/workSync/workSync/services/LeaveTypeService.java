package com.workSync.workSync.services;

import com.workSync.workSync.dtos.LeaveTypeRequestDTO;
import com.workSync.workSync.models.LeaveType;
import com.workSync.workSync.repositories.LeaveTypeRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeaveTypeService {

    private final LeaveTypeRepository leaveTypeRepository;

    public LeaveTypeService(LeaveTypeRepository leaveTypeRepository) {
        this.leaveTypeRepository = leaveTypeRepository;
    }

    public LeaveType getById(int id) {
        LeaveType item = leaveTypeRepository.getById(id);
        if (item == null) {
            throw new IllegalArgumentException("LeaveType not found");
        }
        return item;
    }

    public List<LeaveType> getAll() { return leaveTypeRepository.getAll(); }

    public int create(LeaveTypeRequestDTO body) {
        validate(body);
        return leaveTypeRepository.add(body.getName(), body.getYearlyQuota(), !Boolean.FALSE.equals(body.getPaid()));
    }

    public void update(int id, LeaveTypeRequestDTO body) {
        getById(id);
        validate(body);
        leaveTypeRepository.update(id, body.getName(), body.getYearlyQuota(), !Boolean.FALSE.equals(body.getPaid()));
    }

    public void delete(int id) {
        getById(id);
        leaveTypeRepository.delete(id);
    }

    private void validate(LeaveTypeRequestDTO body) {
        if (body.getName() == null || body.getName().isBlank()
                || body.getYearlyQuota() == null || body.getYearlyQuota() < 0) {
            throw new IllegalArgumentException("Name and a valid yearly quota are required");
        }
    }
}
