package intranet.com.intranet.application.usecase.tickethistory;

import intranet.com.intranet.application.gateway.TicketHistoryGateway;
import intranet.com.intranet.domain.entity.TicketHistory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateTicketHistory {

    private final TicketHistoryGateway ticketHistoryGateway;

    public TicketHistory execute(TicketHistory ticketHistory){
        return ticketHistoryGateway.save(ticketHistory);
    }
}
