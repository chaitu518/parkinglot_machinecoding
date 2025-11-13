package com.srt.parkinglot.service;

import com.srt.parkinglot.dto.ParkingLotInitialize;
import com.srt.parkinglot.dto.TotalFee;
import com.srt.parkinglot.model.ParkingSlot;
import com.srt.parkinglot.model.Ticket;
import com.srt.parkinglot.model.VehicleType;
import com.srt.parkinglot.repository.InmemoryParkingSlot;
import com.srt.parkinglot.repository.InmemoryTicket;
import org.springframework.stereotype.Service;


import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ParkingLotService {
    private final InmemoryTicket inmemoryTicket;
    private InmemoryParkingSlot parkingSlot;
    public ParkingLotService(InmemoryParkingSlot parkingSlot, InmemoryTicket inmemoryTicket) {
        this.parkingSlot = parkingSlot;
        this.inmemoryTicket = inmemoryTicket;
    }
    public List<ParkingSlot> getParkingSlots() {
        List<ParkingSlot> parkingSlots = new ArrayList<>();
        Map<Long,ParkingSlot> parkingSlotMap = parkingSlot.getParkingSlots();
        for (Map.Entry<Long, ParkingSlot> entry : parkingSlotMap.entrySet()) {
            ParkingSlot parkingSlot = entry.getValue();
            parkingSlots.add(parkingSlot);
        }
        return parkingSlots;
    }
    public List<ParkingSlot> initiateParkingSlot(ParkingLotInitialize parkingLotInitialize) {
        List<ParkingSlot> parkingSlotslist = new ArrayList<ParkingSlot>();

        //bike
        for(long i = 0; i<parkingLotInitialize.getBikeCapacity(); i++){
            ParkingSlot parkingSlot1 = new ParkingSlot(0, VehicleType.Bike);
            parkingSlotslist.add(parkingSlot.saveParkingSlot( parkingSlot1));
        }

        //car
        for(long i = 0; i<parkingLotInitialize.getCarCapacity(); i++){
            ParkingSlot parkingSlot1 = new ParkingSlot(0, VehicleType.Car);
            parkingSlotslist.add(parkingSlot.saveParkingSlot( parkingSlot1));
        }

        //Truck
        for(long i = 0; i<parkingLotInitialize.getTruckCapacity(); i++){
            ParkingSlot parkingSlot1 = new ParkingSlot(0, VehicleType.Truck);
            parkingSlotslist.add(parkingSlot.saveParkingSlot( parkingSlot1));
        }
        return parkingSlotslist;
    }
    public Ticket initiateTicket(Ticket ticket) {
        ticket.setStartDate(LocalDateTime.now());
        long parkingSlotId = availableParkingSlots(ticket.getVehicleType());
        ticket.setParkingSlotId(parkingSlotId);
        ParkingSlot parkingSlot1 = parkingSlot.getParkingSlot(parkingSlotId);
        parkingSlot1.setOccupied(true);
        parkingSlot.updateParkingSlot(parkingSlot1);
        return inmemoryTicket.saveTicket(ticket);
    }
    public long availableParkingSlots(VehicleType vehicleType) {
        Map<Long, ParkingSlot> parkingSlotMap = parkingSlot.getParkingSlots();
        for(Map.Entry<Long, ParkingSlot> parkingSlotEntry : parkingSlotMap.entrySet()){
            if(parkingSlotEntry.getValue().getVehicleType() == vehicleType && !parkingSlotEntry.getValue().isOccupied()){
                return parkingSlotEntry.getKey();
            }
        }
        throw new RuntimeException("No parking slot found for vehicle type " + vehicleType);
    }
    public TotalFee uparkVehicle(long ticketId) {
        Ticket ticket = inmemoryTicket.getTicket(ticketId);
        if(ticket==null){
            throw new RuntimeException("Ticket not found");
        }
        ticket.setEndDate(LocalDateTime.now());
        ParkingSlot parkingSlot1 = parkingSlot.getParkingSlot(ticket.getParkingSlotId());
        if(parkingSlot1==null){
            throw new RuntimeException("Parking slot not found");
        }
        parkingSlot1.setOccupied(false);
        parkingSlot.updateParkingSlot(parkingSlot1);
        long amount = caluclateParkingHours(ticket.getVehicleType(),ticket.getStartDate(),ticket.getEndDate());
        TotalFee totalFee = new TotalFee(ticket.getId(),ticket.getParkingSlotId(),ticket.getVehicleNumber(),ticket.getVehicleType(),ticket.getStartDate(),ticket.getEndDate(),amount);
        return totalFee;
    }
    public long getVehicleCostPerHour(VehicleType vehicleType) {
        if(vehicleType==VehicleType.Bike){
            return 20;
        }
        else if(vehicleType==VehicleType.Car){
            return 30;
        }
        else if(vehicleType==VehicleType.Truck){
            return 40;
        }
        else{
            throw new RuntimeException("Vehicle type not found");
        }
    }
    public long caluclateParkingHours(VehicleType vehicleType, LocalDateTime startDate, LocalDateTime endDate) {
        long vehicleCostPerHour = getVehicleCostPerHour(vehicleType);
        Duration duration = Duration.between(startDate, endDate);
        long noOfHours = duration.toHours();
        return vehicleCostPerHour*noOfHours;
    }
}
