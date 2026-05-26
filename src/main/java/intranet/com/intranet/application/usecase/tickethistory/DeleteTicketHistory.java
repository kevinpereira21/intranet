package intranet.com.intranet.application.usecase.tickethistory;

import intranet.com.intranet.application.gateway.TicketHistoryGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicketHistory {

    private final TicketHistoryGateway ticketHistoryGateway;

    public void execute(Integer id){
        ticketHistoryGateway.deleteById(id);
    }
}
