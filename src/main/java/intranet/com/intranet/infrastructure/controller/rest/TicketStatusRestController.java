package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.ticketstatus.CreateTicketStatus;
import intranet.com.intranet.application.usecase.ticketstatus.DeleteTicketStatus;
import intranet.com.intranet.application.usecase.ticketstatus.FindTicketStatusById;
import intranet.com.intranet.application.usecase.ticketstatus.ListAllTicketStatus;
import intranet.com.intranet.application.usecase.ticketstatus.UpdateTicketStatus;
import intranet.com.intranet.domain.entity.TicketStatus;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/ticketstatus", "/api/statuschamado"})
@AllArgsConstructor
public class TicketStatusRestController {

    private final CreateTicketStatus createTicketStatus;
    private final DeleteTicketStatus deleteTicketStatus;
    private final UpdateTicketStatus updateTicketStatus;
    private final FindTicketStatusById findTicketStatusById;
    private final ListAllTicketStatus listAllTicketStatus;

    @GetMapping
    public ResponseEntity<List<TicketStatus>> findAll() {
        List<TicketStatus> ticketStatuses = listAllTicketStatus.execute();
        return ResponseEntity.ok(ticketStatuses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketStatus> findById(@PathVariable Integer id) {
        Optional<TicketStatus> ticketStatus = findTicketStatusById.execute(id);

        return ticketStatus
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TicketStatus> create(@RequestBody TicketStatus ticketStatus) {
        TicketStatus newTicketStatus = createTicketStatus.execute(ticketStatus);
        return ResponseEntity.ok(newTicketStatus);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketStatus> update(
            @PathVariable Integer id,
            @RequestBody TicketStatus ticketStatus
    ) {
        ticketStatus.setId(id);

        return ResponseEntity.ok(
                updateTicketStatus.execute(ticketStatus)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteTicketStatus.execute(id);
        return ResponseEntity.noContent().build();
    }

}