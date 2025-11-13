package com.srt.parkinglot.dto;

import com.srt.parkinglot.model.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class TotalFee {
    private long id;
    private long parkingSlotId;
    private String vehicleNumber;
    private VehicleType vehicleType;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private long totalFee;
}
