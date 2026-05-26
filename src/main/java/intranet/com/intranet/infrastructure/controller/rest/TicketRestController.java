package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.ticket.CreateTicket;
import intranet.com.intranet.application.usecase.ticket.DeleteTicket;
import intranet.com.intranet.application.usecase.ticket.FindTicketById;
import intranet.com.intranet.application.usecase.ticket.ListAllTicket;
import intranet.com.intranet.application.usecase.ticket.UpdateTicket;
import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.Ticket;
import intranet.com.intranet.infrastructure.controller.rest.dto.TicketKanbanDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping({"/api/tickets"})
@AllArgsConstructor
public class TicketRestController {

    private final CreateTicket createTicket;
    private final DeleteTicket deleteTicket;
    private final UpdateTicket updateTicket;
    private final FindTicketById findTicketById;
    private final ListAllTicket listAllTicket;
    private final TicketGateway ticketGateway;
    private final UserGateway userGateway;

    @GetMapping
    public ResponseEntity<List<Ticket>> findAll(){
        return ResponseEntity.ok(listAllTicket.execute());
    }

    @GetMapping("/department")
    public ResponseEntity<List<TicketKanbanDto>> findByDepartment(Authentication authentication){
        List<Ticket> tickets = userGateway.findByUsername(authentication.getName())
                .map(user -> {
                    if (user.getPerson() != null && user.getPerson().getDepartment() != null) {
                        return ticketGateway.findByCategoryDepartmentId(user.getPerson().getDepartment().getId());
                    }
                    return List.<Ticket>of();
                })
                .orElse(List.of());

        return ResponseEntity.ok(tickets.stream()
                .map(this::toKanbanDto)
                .collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> findById(@PathVariable Integer id){
        Optional<Ticket> t = findTicketById.execute(id);
        return t.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody Ticket ticket, Authentication authentication){
        return ResponseEntity.ok(createTicket.execute(ticket, authentication.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> update(@PathVariable Integer id, @RequestBody Ticket ticket){
        ticket.setId(id.longValue());
        return ResponseEntity.ok(updateTicket.execute(ticket));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        deleteTicket.execute(id);
        return ResponseEntity.noContent().build();
    }

    private TicketKanbanDto toKanbanDto(Ticket ticket) {
        String categoryName = ticket.getCategory() != null ? ticket.getCategory().getName() : null;
        String departmentName = ticket.getCategory() != null && ticket.getCategory().getDepartment() != null
                ? ticket.getCategory().getDepartment().getName() : null;
        String requesterName = ticket.getRequester() != null ? ticket.getRequester().getUsername() : null;
        String technicianName = ticket.getTechnician() != null ? ticket.getTechnician().getUsername() : null;
        String openDate = ticket.getOpen() != null ? ticket.getOpen().toString() : null;

        List<TicketKanbanDto.TicketItemQuantityDto> items = List.of();
        if (ticket.getTicketItems() != null) {
            items = ticket.getTicketItems().stream()
                    .map(item -> {
                        String itemName = item.getTicketItem() != null ? item.getTicketItem().getName() : null;
                        return new TicketKanbanDto.TicketItemQuantityDto(itemName, item.getQuantity());
                    })
                    .collect(Collectors.toList());
        }

        return new TicketKanbanDto(
                ticket.getId(),
                ticket.getStatus(),
                ticket.getStatus() != null ? ticket.getStatus().getDescription() : null,
                ticket.getDescription(),
                categoryName,
                departmentName,
                requesterName,
                technicianName,
                openDate,
                items
        );
    }

}
