package intranet.com.intranet.application.usecase.ticketcategory;

import intranet.com.intranet.application.gateway.TicketCategoryGateway;
import intranet.com.intranet.domain.entity.TicketCategory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllTicketCategory {

    private final TicketCategoryGateway ticketCategoryGateway;

    public List<TicketCategory> execute() {
        return ticketCategoryGateway.findAll();
    }
}
