package com.workSync.workSync.models;

import java.time.LocalDate;
import java.time.LocalTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Attendance {
    private int attendanceId;
    private int employeeId;
    private LocalDate workDate;
    private LocalTime checkIn;
    private LocalTime checkOut;
}
