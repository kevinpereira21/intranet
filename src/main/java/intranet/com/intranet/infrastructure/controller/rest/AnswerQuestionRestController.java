package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.AnswerQuestion;
import intranet.com.intranet.infrastructure.repository.AnswerQuestionRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answer-questions")
@AllArgsConstructor
public class AnswerQuestionRestController {

    private final AnswerQuestionRepository repository;

    @GetMapping
    public ResponseEntity<List<AnswerQuestion>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnswerQuestion> findById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AnswerQuestion> create(@RequestBody AnswerQuestion answerQuestion) {
        return ResponseEntity.ok(repository.save(answerQuestion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AnswerQuestion> update(@PathVariable Integer id, @RequestBody AnswerQuestion answerQuestion) {
        answerQuestion.setId(id);
        return ResponseEntity.ok(repository.save(answerQuestion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
