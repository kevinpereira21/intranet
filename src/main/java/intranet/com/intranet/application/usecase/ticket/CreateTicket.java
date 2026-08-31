package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.application.usecase.tickethistory.CreateTicketHistory;
import intranet.com.intranet.domain.entity.TicketHistory;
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
    private final CreateTicketHistory createTicketHistory;

    public Ticket execute(Ticket ticket, String username) {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        ticket.setStatus(TicketStatus.GLOBAL_QUEUE);
        ticket.setOpen(now);
        ticket.setUpdated(now);
        ticket.setTechnician(null);
        userGateway.findByUsername(username).ifPresent(ticket::setRequester);
        Ticket savedTicket = ticketGateway.save(ticket);

        TicketHistory history = new TicketHistory();
        history.setTicket(savedTicket);
        history.setDescription("CHAMADO CRIADO: status definido como " + TicketStatus.GLOBAL_QUEUE.getDescription());
        history.setDate(now);
        history.setAuthor(savedTicket.getRequester());
        createTicketHistory.execute(history);

        return savedTicket;
    }
}
