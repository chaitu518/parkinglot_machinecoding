package com.srt.parkinglot.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ParkingLotInitialize {
    public long carCapacity;
    public long bikeCapacity;
    public long truckCapacity;
}
