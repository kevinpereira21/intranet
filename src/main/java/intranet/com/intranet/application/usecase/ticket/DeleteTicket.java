package intranet.com.intranet.application.usecase.ticket;

import intranet.com.intranet.application.gateway.TicketGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicket {

    private final TicketGateway ticketGateway;

    public void execute(Integer id){
        ticketGateway.deleteById(id);
    }
}
