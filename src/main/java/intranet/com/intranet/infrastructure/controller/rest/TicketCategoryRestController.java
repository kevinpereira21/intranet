package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.ticketcategory.CreateTicketCategory;
import intranet.com.intranet.application.usecase.ticketcategory.DeleteTicketCategory;
import intranet.com.intranet.application.usecase.ticketcategory.FindTicketCategoryById;
import intranet.com.intranet.application.usecase.ticketcategory.ListAllTicketCategory;
import intranet.com.intranet.application.usecase.ticketcategory.UpdateTicketCategory;
import intranet.com.intranet.domain.entity.TicketCategory;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/ticketcategories", "/api/categoriasticket"})
@AllArgsConstructor
public class TicketCategoryRestController {

    private final CreateTicketCategory createTicketCategory;
    private final DeleteTicketCategory deleteTicketCategory;
    private final UpdateTicketCategory updateTicketCategory;
    private final FindTicketCategoryById findTicketCategoryById;
    private final ListAllTicketCategory listAllTicketCategory;

    @GetMapping
    public ResponseEntity<List<TicketCategory>> findAll() {
        List<TicketCategory> ticketCategories = listAllTicketCategory.execute();
        return ResponseEntity.ok(ticketCategories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketCategory> findById(@PathVariable Integer id) {
        Optional<TicketCategory> ticketCategory = findTicketCategoryById.execute(id);

        return ticketCategory
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TicketCategory> create(@RequestBody TicketCategory ticketCategory) {
        TicketCategory newTicketCategory = createTicketCategory.execute(ticketCategory);
        return ResponseEntity.ok(newTicketCategory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketCategory> update(
            @PathVariable Integer id,
            @RequestBody TicketCategory ticketCategory
    ) {
        ticketCategory.setId(id);

        return ResponseEntity.ok(
                updateTicketCategory.execute(ticketCategory)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        deleteTicketCategory.execute(id);
        return ResponseEntity.noContent().build();
    }

}