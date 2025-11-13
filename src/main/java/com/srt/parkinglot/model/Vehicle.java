package com.srt.parkinglot.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Vehicle{
    private String vehicleNo;
    private VehicleType vehicleType;
}
