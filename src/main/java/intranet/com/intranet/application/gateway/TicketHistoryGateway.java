package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.TicketHistory;
import intranet.com.intranet.infrastructure.repository.TicketHistoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class TicketHistoryGateway {

    private final TicketHistoryRepository ticketHistoryRepository;

    public TicketHistory save(TicketHistory ticketHistory){
        return ticketHistoryRepository.save(ticketHistory);
    }

    public Optional<TicketHistory> findById(Integer id){
        return ticketHistoryRepository.findById(id);
    }

    public List<TicketHistory> findAll(){
        return ticketHistoryRepository.findAll();
    }

    public List<TicketHistory> findByTicketId(Long ticketId) {
        return ticketHistoryRepository.findByTicket_Id(ticketId);
    }

    public void deleteById(Integer id){
        ticketHistoryRepository.deleteById(id);
    }
}
