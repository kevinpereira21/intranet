package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.TicketItem;
import intranet.com.intranet.infrastructure.repository.TicketItemsRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping({"/api/ticketitems"})
@AllArgsConstructor
public class TicketItemsRestController {

    private final TicketItemsRepository ticketItemsRepository;

    @GetMapping
    public ResponseEntity<List<TicketItem>> findAll(){
        return ResponseEntity.ok(ticketItemsRepository.findAll());
    }

    @GetMapping("/bycategory/{categoryId}")
    public ResponseEntity<List<TicketItem>> findByCategory(@PathVariable Integer categoryId){
        return ResponseEntity.ok(ticketItemsRepository.findByCategory_Id(categoryId));
    }

}
