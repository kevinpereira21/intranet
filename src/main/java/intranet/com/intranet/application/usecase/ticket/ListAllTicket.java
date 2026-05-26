package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.domain.entity.Ticket;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllTicket {

    private final TicketGateway ticketGateway;

    public List<Ticket> execute(){
        return ticketGateway.findAll();
    }
}
