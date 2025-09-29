package repositories;

import models.Ticket;

import java.util.Map;
import java.util.TreeMap;

public class TicketRepository {

    private Map<Long, Ticket> tickets = new TreeMap<>();
     //we will have last saved it coz here we are saving entity also.
    private long lastSavedId = 0L;

    public Ticket saveTicket(Ticket ticket){
        ticket.setId(lastSavedId + 1);
        lastSavedId += 1;
        tickets.put(lastSavedId, ticket);
        return null;
    }
}
