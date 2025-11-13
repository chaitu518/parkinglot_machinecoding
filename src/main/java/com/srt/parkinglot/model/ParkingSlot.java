package com.srt.parkinglot.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class ParkingSlot {
    private long id;
    private VehicleType vehicleType;
    private boolean occupied = false;

    public ParkingSlot(long id, VehicleType vehicleType) {
        this.id = id;
        this.vehicleType = vehicleType;
    }
}
