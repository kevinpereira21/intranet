package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.Ticket;
import intranet.com.intranet.domain.enums.TicketStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

@Service
@AllArgsConstructor
public class CreateTicket {

    private final TicketGateway ticketGateway;
    private final UserGateway userGateway;

    public Ticket execute(Ticket ticket, String username) {
        ticket.setStatus(TicketStatus.GLOBAL_QUEUE);
        ticket.setOpen(new Timestamp(System.currentTimeMillis()));
        ticket.setTechnician(null);
        userGateway.findByUsername(username).ifPresent(ticket::setRequester);
        return ticketGateway.save(ticket);
    }
}
