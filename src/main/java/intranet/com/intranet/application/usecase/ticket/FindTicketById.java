package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.domain.entity.Ticket;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindTicketById {

    private final TicketGateway ticketGateway;

    public Optional<Ticket> execute(Integer id){
        return ticketGateway.findById(id);
    }
}
