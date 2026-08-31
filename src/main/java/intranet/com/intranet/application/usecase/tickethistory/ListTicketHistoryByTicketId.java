package intranet.com.intranet.application.usecase.tickethistory;

import intranet.com.intranet.application.gateway.TicketHistoryGateway;
import intranet.com.intranet.domain.entity.TicketHistory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListTicketHistoryByTicketId {

    private final TicketHistoryGateway ticketHistoryGateway;

    public List<TicketHistory> execute(Long ticketId) {
        return ticketHistoryGateway.findByTicketId(ticketId);
    }
}
