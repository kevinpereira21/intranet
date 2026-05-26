package intranet.com.intranet.application.usecase.tickethistory;

import intranet.com.intranet.application.gateway.TicketHistoryGateway;
import intranet.com.intranet.domain.entity.TicketHistory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindTicketHistoryById {

    private final TicketHistoryGateway ticketHistoryGateway;

    public Optional<TicketHistory> execute(Integer id){
        return ticketHistoryGateway.findById(id);
    }
}
