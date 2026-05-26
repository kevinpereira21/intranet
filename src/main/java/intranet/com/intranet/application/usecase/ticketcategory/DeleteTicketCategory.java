package intranet.com.intranet.application.usecase.ticketcategory;

import intranet.com.intranet.application.gateway.TicketCategoryGateway;
import intranet.com.intranet.domain.entity.TicketCategory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteTicketCategory {

    private final TicketCategoryGateway ticketCategoryGateway;

    public void execute(Integer id) {
        ticketCategoryGateway.deleteById(id);
    }
}
