package intranet.com.intranet.application.usecase.ticketstatus;

import intranet.com.intranet.application.gateway.TicketStatusGateway;
import intranet.com.intranet.domain.entity.TicketStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllTicketStatus {

    private final TicketStatusGateway ticketStatusGateway;

    public List<TicketStatus> execute(){
        return ticketStatusGateway.findAll();
    }
}
