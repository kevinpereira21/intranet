package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.Questions;
import intranet.com.intranet.infrastructure.repository.QuestionsRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@AllArgsConstructor
public class QuestionsRestController {

    private final QuestionsRepository repository;

    @GetMapping
    public ResponseEntity<List<Questions>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Questions> findById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Questions> create(@RequestBody Questions questions) {
        return ResponseEntity.ok(repository.save(questions));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Questions> update(@PathVariable Integer id, @RequestBody Questions questions) {
        questions.setId(id);
        return ResponseEntity.ok(repository.save(questions));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
