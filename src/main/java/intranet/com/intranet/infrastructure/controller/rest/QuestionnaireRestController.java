package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.domain.entity.Questionnaire;
import intranet.com.intranet.infrastructure.repository.QuestionnaireRepository;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@RestController
@RequestMapping("/api/questionnaires")
@AllArgsConstructor
public class QuestionnaireRestController {

    private final QuestionnaireRepository repository;

    @GetMapping
    public ResponseEntity<List<Questionnaire>> findAll() {
        return ResponseEntity.ok(repository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Questionnaire> findById(@PathVariable Integer id) {
        return repository.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Questionnaire> create(@RequestBody Questionnaire questionnaire) {
        questionnaire.setCreated(new Timestamp(System.currentTimeMillis()));
        return ResponseEntity.ok(repository.save(questionnaire));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Questionnaire> update(@PathVariable Integer id, @RequestBody Questionnaire questionnaire) {
        return repository.findById(id)
                .map(existing -> {
                    if (isFullySigned(existing)) {
                        throw new ResponseStatusException(BAD_REQUEST, "Questionário finalizado não pode ser editado");
                    }
                    questionnaire.setId(id);
                    if (questionnaire.getCreated() == null) {
                        questionnaire.setCreated(existing.getCreated());
                    }
                    if (questionnaire.getCreated() == null) {
                        questionnaire.setCreated(new Timestamp(System.currentTimeMillis()));
                    }
                    return ResponseEntity.ok(repository.save(questionnaire));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isFullySigned(Questionnaire questionnaire) {
        return (hasText(questionnaire.getResponsibleSignatureDataUrl()) || hasText(questionnaire.getSignatureDataUrl()))
                && hasText(questionnaire.getAuditorSignatureDataUrl());
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
