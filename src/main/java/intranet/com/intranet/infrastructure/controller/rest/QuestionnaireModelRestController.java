package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.QuestionnaireModel;
import intranet.com.intranet.infrastructure.repository.QuestionnaireModelRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questionnaire-models")
@AllArgsConstructor
public class QuestionnaireModelRestController {

    private final QuestionnaireModelRepository repository;

    @GetMapping
    public ResponseEntity<List<QuestionnaireModel>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuestionnaireModel> findById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<QuestionnaireModel> create(@RequestBody QuestionnaireModel model) {
        return ResponseEntity.ok(repository.save(model));
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuestionnaireModel> update(@PathVariable Integer id, @RequestBody QuestionnaireModel model) {
        model.setId(id);
        return ResponseEntity.ok(repository.save(model));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
