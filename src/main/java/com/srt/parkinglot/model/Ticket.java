package com.srt.parkinglot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class Ticket {
    private long id;
    private long parkingSlotId;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Ticket() {

    }
}
