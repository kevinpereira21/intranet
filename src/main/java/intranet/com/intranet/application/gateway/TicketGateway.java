package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.Ticket;
import intranet.com.intranet.infrastructure.repository.TicketRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class TicketGateway {

    private final TicketRepository ticketRepository;

    public Optional<Ticket> findById(Integer id){
        return ticketRepository.findByIdWithDetails(id);
    }

    public List<Ticket> findAll(){
        return ticketRepository.findAll();
    }

    public Ticket save(Ticket ticket){
        return ticketRepository.save(ticket);
    }

    public List<Ticket> findByCategoryDepartmentId(Integer departmentId) {
        return ticketRepository.findByCategoryDepartmentId(departmentId);
    }

    public List<Ticket> findByRequesterId(Integer requesterId) {
        return ticketRepository.findByRequesterId(requesterId);
    }

    public void deleteById(Integer id){
        ticketRepository.deleteById(id);
    }




}
