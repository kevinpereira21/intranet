package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.domain.entity.Ticket;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateTicket {

    private final TicketGateway ticketGateway;

    public Ticket execute(Ticket ticket){
        return ticketGateway.save(ticket);
    }
}
