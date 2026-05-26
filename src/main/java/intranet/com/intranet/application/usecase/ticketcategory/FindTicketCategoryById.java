package intranet.com.intranet.application.usecase.ticketcategory;

import intranet.com.intranet.application.gateway.TicketCategoryGateway;
import intranet.com.intranet.domain.entity.TicketCategory;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindTicketCategoryById {

    private TicketCategoryGateway ticketCategoryGateway;

    public Optional<TicketCategory> execute(Integer id){
        return ticketCategoryGateway.findById(id);
    }
}
