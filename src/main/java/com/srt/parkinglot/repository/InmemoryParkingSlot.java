package com.srt.parkinglot.repository;

import com.srt.parkinglot.model.ParkingSlot;
import lombok.Getter;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
@Getter
public class InmemoryParkingSlot {
    private Map<Long, ParkingSlot> parkingSlots;
    private long id;
    public InmemoryParkingSlot() {
        parkingSlots = new HashMap<Long, ParkingSlot>();
        id=0;

    }

    public ParkingSlot getParkingSlot(long id) {
        return parkingSlots.get(id);
    }
    public ParkingSlot saveParkingSlot(ParkingSlot parkingSlot) {
        parkingSlot.setId(++id);
        this.parkingSlots.put(parkingSlot.getId(), parkingSlot);
        return parkingSlot;
    }
    public void updateParkingSlot(ParkingSlot parkingSlot) {
        this.parkingSlots.put(parkingSlot.getId(), parkingSlot);
    }
}
