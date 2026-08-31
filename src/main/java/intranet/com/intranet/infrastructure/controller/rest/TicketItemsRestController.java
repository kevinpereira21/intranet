package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.TicketItem;
import intranet.com.intranet.infrastructure.repository.TicketItemsRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/ticketitems"})
@AllArgsConstructor
public class TicketItemsRestController {

    private final TicketItemsRepository ticketItemsRepository;

    @GetMapping
    public ResponseEntity<List<TicketItem>> findAll(){
        return ResponseEntity.ok(ticketItemsRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TicketItem> findById(@PathVariable Integer id){
        Optional<TicketItem> ticketItem = ticketItemsRepository.findById(id);

        return ticketItem
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/bycategory/{categoryId}")
    public ResponseEntity<List<TicketItem>> findByCategory(@PathVariable Integer categoryId){
        return ResponseEntity.ok(ticketItemsRepository.findByCategory_Id(categoryId));
    }

    @PostMapping
    public ResponseEntity<TicketItem> create(@RequestBody TicketItem ticketItem){
        return ResponseEntity.ok(ticketItemsRepository.save(ticketItem));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketItem> update(@PathVariable Integer id,
                                             @RequestBody TicketItem ticketItem){
        ticketItem.setId(id);
        return ResponseEntity.ok(ticketItemsRepository.save(ticketItem));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id){
        ticketItemsRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
