package com.srt.parkinglot.controller;

import com.srt.parkinglot.dto.ParkingLotInitialize;
import com.srt.parkinglot.dto.TotalFee;
import com.srt.parkinglot.model.ParkingSlot;
import com.srt.parkinglot.model.Ticket;
import com.srt.parkinglot.model.Vehicle;
import com.srt.parkinglot.service.ParkingLotService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController()
@RequestMapping("/api/v1/parking_lot")
public class ParkingLotController {
    private ParkingLotService parkingLotService;
    public ParkingLotController(ParkingLotService parkingLotService) {
        this.parkingLotService = parkingLotService;
    }

    @GetMapping("parking_slots")
    public List<ParkingSlot> getParkingSlots() {
        return parkingLotService.getParkingSlots();
    }

    @PostMapping("/initialize")
    public List<ParkingSlot> initializeParkingSlots(@RequestBody ParkingLotInitialize parkingLotInitialize) {
        return parkingLotService.initiateParkingSlot(parkingLotInitialize);
    }
    @PostMapping("/park")
    public Ticket assignTicket(@RequestBody Vehicle vehicle) {
        Ticket ticket = new Ticket();
        ticket.setVehicleNumber(vehicle.getVehicleNo());
        ticket.setVehicleType(vehicle.getVehicleType());
        return parkingLotService.initiateTicket(ticket);
    }
    @GetMapping("/unpark/{ticket_id}")
    public TotalFee unPark(@PathVariable("ticket_id") long ticketId) {
        return parkingLotService.uparkVehicle(ticketId);

    }

}
