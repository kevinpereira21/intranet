package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.TicketStatus;
import intranet.com.intranet.infrastructure.repository.TicketStatusRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class TicketStatusGateway {

    private final TicketStatusRepository ticketStatusRepository;

    public Optional<TicketStatus> findById(Integer id) {
        return ticketStatusRepository.findById(id);
    }

    public List<TicketStatus> findAll() {
        return ticketStatusRepository.findAll();
    }

    public TicketStatus save(TicketStatus ticketStatus) {
        return ticketStatusRepository.save(ticketStatus);
    }

    public void deleteById(Integer id) {
        ticketStatusRepository.deleteById(id);
    }
}
