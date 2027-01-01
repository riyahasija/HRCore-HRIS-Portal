package com.workSync.workSync.dtos;

import java.time.LocalTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttendanceRequestDTO {
    private LocalTime checkIn;
    private LocalTime checkOut;
}
