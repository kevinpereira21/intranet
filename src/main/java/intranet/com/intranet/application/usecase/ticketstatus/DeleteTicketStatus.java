package intranet.com.intranet.application.usecase.ticketstatus;

import intranet.com.intranet.application.gateway.TicketStatusGateway;
import intranet.com.intranet.domain.entity.TicketStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicketStatus {

    private final TicketStatusGateway ticketStatusGateway;

    public void execute(Integer id){
        ticketStatusGateway.deleteById(id);
    }
}
