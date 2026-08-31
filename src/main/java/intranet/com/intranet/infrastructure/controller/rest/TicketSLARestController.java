package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.TicketSLA;
import intranet.com.intranet.infrastructure.repository.TicketSLARepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/ticketslas"})
@AllArgsConstructor
public class TicketSLARestController {

    private final TicketSLARepository ticketSLARepository;

    @GetMapping
    public ResponseEntity<List<TicketSLA>> findAll() {
        return ResponseEntity.ok(ticketSLARepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketSLA> findById(@PathVariable Integer id) {
        Optional<TicketSLA> ticketSLA = ticketSLARepository.findById(id);

        return ticketSLA
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TicketSLA> create(@RequestBody TicketSLA ticketSLA) {
        return ResponseEntity.ok(ticketSLARepository.save(ticketSLA));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketSLA> update(
            @PathVariable Integer id,
            @RequestBody TicketSLA ticketSLA
    ) {
        ticketSLA.setId(id);
        return ResponseEntity.ok(ticketSLARepository.save(ticketSLA));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        ticketSLARepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
