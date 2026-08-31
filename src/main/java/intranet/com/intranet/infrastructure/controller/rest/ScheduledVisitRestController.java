package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.scheduledvisit.CreateScheduledVisit;
import intranet.com.intranet.application.usecase.scheduledvisit.DeleteScheduledVisit;
import intranet.com.intranet.application.usecase.scheduledvisit.FindScheduledVisitById;
import intranet.com.intranet.application.usecase.scheduledvisit.ListAllScheduledVisit;
import intranet.com.intranet.application.usecase.scheduledvisit.UpdateScheduledVisit;
import intranet.com.intranet.domain.entity.ScheduledVisit;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/scheduledvisits", "/api/visitasagendadas"})
@AllArgsConstructor
public class ScheduledVisitRestController {

    private final CreateScheduledVisit createScheduledVisit;
    private final DeleteScheduledVisit deleteScheduledVisit;
    private final UpdateScheduledVisit updateScheduledVisit;
    private final FindScheduledVisitById findScheduledVisitById;
    private final ListAllScheduledVisit listAllScheduledVisit;

    @GetMapping
    public ResponseEntity<List<ScheduledVisit>> findAll() {
        List<ScheduledVisit> scheduledVisits = listAllScheduledVisit.execute();
        return ResponseEntity.ok(scheduledVisits);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduledVisit> findById(@PathVariable Integer id) {
        Optional<ScheduledVisit> scheduledVisit = findScheduledVisitById.execute(id);

        return scheduledVisit
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ScheduledVisit> create(@RequestBody ScheduledVisit scheduledVisit) {
        ScheduledVisit newScheduledVisit = createScheduledVisit.execute(scheduledVisit);
        return ResponseEntity.ok(newScheduledVisit);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduledVisit> update(
            @PathVariable Integer id,
            @RequestBody ScheduledVisit scheduledVisit
    ) {
        scheduledVisit.setId(id);

        return ResponseEntity.ok(
                updateScheduledVisit.execute(scheduledVisit)
        );
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ScheduledVisit> cancel(@PathVariable Integer id) {
        return findScheduledVisitById.execute(id)
                .map(scheduledVisit -> {
                    scheduledVisit.setCancelled(true);
                    ScheduledVisit updated = updateScheduledVisit.execute(scheduledVisit);
                    return ResponseEntity.ok(updated);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteScheduledVisit.execute(id);
        return ResponseEntity.noContent().build();
    }

}