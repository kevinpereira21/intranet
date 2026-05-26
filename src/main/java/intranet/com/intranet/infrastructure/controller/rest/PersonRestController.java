package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.branchline.CreateBranchLine;
import intranet.com.intranet.application.usecase.person.*;
import intranet.com.intranet.domain.entity.Person;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/persons","/api/pessoas"})
@AllArgsConstructor
public class PersonRestController {

    private final CreatePerson createPerson;
    private final UpdatePerson updatePerson;
    private final DeletePerson deletePerson;
    private final ListAllPerson listAllPerson;
    private final FindPersonById findPersonById;

    @GetMapping
    public ResponseEntity<List<Person>> findAll(){
        List<Person> persons = listAllPerson.execute();
        return ResponseEntity.ok(persons);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Person> findById(@PathVariable Integer id){
        Optional<Person> person = findPersonById.execute(id);
        return person.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Person> create(@RequestBody Person person){
        return ResponseEntity.ok(createPerson.execute(person));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> update(@PathVariable Integer id, @RequestBody Person person){
        person.setId(id);
        return ResponseEntity.ok(updatePerson.execute(person));
    }

    @DeleteMapping("/{id}")
    public void  delete(@PathVariable Integer id){
        deletePerson.execute(id);
    }
}
