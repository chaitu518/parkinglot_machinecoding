package com.srt.parkinglot.repository;

import com.srt.parkinglot.model.Ticket;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class InmemoryTicket {
    private Map<Long, Ticket> tickets;
    private long id=0;
    public InmemoryTicket() {
        tickets = new HashMap<>();
        id=0;
    }
    public Ticket getTicket(long id) {
        return tickets.get(id);
    }
    public Ticket saveTicket(Ticket ticket) {
        ticket.setId(++id);
        tickets.put(ticket.getId(), ticket);
        return ticket;
    }
}
