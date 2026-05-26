package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.TicketCategory;
import intranet.com.intranet.infrastructure.repository.TicketCategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class TicketCategoryGateway {

    private final TicketCategoryRepository ticketCategoryRepository;

    public Optional<TicketCategory> findById(Integer id) {
        return ticketCategoryRepository.findById(id);
    }

    public TicketCategory save(TicketCategory ticketCategory) {
        return ticketCategoryRepository.save(ticketCategory);
    }

    public List<TicketCategory> findAll() {
        return ticketCategoryRepository.findAll();
    }

    public void deleteById(Integer id) {
        ticketCategoryRepository.deleteById(id);
    }
}
