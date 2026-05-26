package intranet.com.intranet.application.usecase.ticketstatus;

import intranet.com.intranet.application.gateway.TicketStatusGateway;
import intranet.com.intranet.domain.entity.TicketStatus;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindTicketStatusById {

    private final TicketStatusGateway ticketStatusGateway;

    public Optional<TicketStatus> execute(Integer id){
        return ticketStatusGateway.findById(id);
    }
}
