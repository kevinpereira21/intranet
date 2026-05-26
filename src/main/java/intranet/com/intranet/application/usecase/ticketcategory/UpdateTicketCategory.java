package intranet.com.intranet.application.usecase.ticketcategory;

import intranet.com.intranet.application.gateway.TicketCategoryGateway;
import intranet.com.intranet.domain.entity.TicketCategory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateTicketCategory {

    private final TicketCategoryGateway ticketCategoryGateway;

    public TicketCategory execute(TicketCategory ticketCategory) {
        return ticketCategoryGateway.save(ticketCategory);
    }
}
