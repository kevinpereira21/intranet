package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.gateway.TicketGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.application.usecase.tickethistory.CreateTicketHistory;
import intranet.com.intranet.application.usecase.tickethistory.DeleteTicketHistory;
import intranet.com.intranet.application.usecase.tickethistory.FindTicketHistoryById;
import intranet.com.intranet.application.usecase.tickethistory.ListAllTicketHistory;
import intranet.com.intranet.application.usecase.tickethistory.ListTicketHistoryByTicketId;
import intranet.com.intranet.application.usecase.tickethistory.UpdateTicketHistory;
import intranet.com.intranet.domain.entity.Ticket;
import intranet.com.intranet.domain.entity.TicketHistory;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/tickethistory", "/api/historicochamado"})
@AllArgsConstructor
public class TicketHistoryRestController {

    private final CreateTicketHistory createTicketHistory;
    private final DeleteTicketHistory deleteTicketHistory;
    private final UpdateTicketHistory updateTicketHistory;
    private final FindTicketHistoryById findTicketHistoryById;
    private final ListAllTicketHistory listAllTicketHistory;
    private final ListTicketHistoryByTicketId listTicketHistoryByTicketId;
    private final TicketGateway ticketGateway;
    private final UserGateway userGateway;

    @GetMapping
    public ResponseEntity<List<TicketHistory>> findAll() {
        List<TicketHistory> ticketHistories = listAllTicketHistory.execute();
        return ResponseEntity.ok(ticketHistories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketHistory> findById(@PathVariable Integer id) {
        Optional<TicketHistory> ticketHistory = findTicketHistoryById.execute(id);

        return ticketHistory
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TicketHistory> create(@RequestBody TicketHistory ticketHistory) {
        TicketHistory newTicketHistory = createTicketHistory.execute(ticketHistory);
        return ResponseEntity.ok(newTicketHistory);
    }

    @GetMapping("/ticket/{ticketId}")
    public ResponseEntity<List<TicketHistory>> findByTicketId(@PathVariable Long ticketId) {
        List<TicketHistory> ticketHistories = listTicketHistoryByTicketId.execute(ticketId);
        return ResponseEntity.ok(ticketHistories);
    }

    @PostMapping("/ticket/{ticketId}")
    public ResponseEntity<TicketHistory> createForTicket(
            @PathVariable Long ticketId,
            @RequestBody TicketHistory ticketHistory,
            Authentication authentication
    ) {
        return ticketGateway.findById(ticketId.intValue())
                .map(ticket -> {
                    ticketHistory.setTicket(ticket);
                    userGateway.findByUsername(authentication.getName())
                            .ifPresent(ticketHistory::setAuthor);
                    ticketHistory.setDate(new java.sql.Timestamp(System.currentTimeMillis()));
                    TicketHistory newTicketHistory = createTicketHistory.execute(ticketHistory);
                    return ResponseEntity.ok(newTicketHistory);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketHistory> update(
            @PathVariable Long id,
            @RequestBody TicketHistory ticketHistory
    ) {
        ticketHistory.setId(id);

        return ResponseEntity.ok(
                updateTicketHistory.execute(ticketHistory)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteTicketHistory.execute(id);
        return ResponseEntity.noContent().build();
    }

}