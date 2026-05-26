package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.Person;
import intranet.com.intranet.infrastructure.repository.PersonRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class PersonGateway {

    private PersonRepository personRepository;

    public Optional<Person> findById(Integer id) {
        return personRepository.findById(id);
    }

    public List<Person> findAll() {
        return personRepository.findAll();
    }

    public Person save(Person person) {
        return personRepository.save(person);
    }

    public void deleteById(Integer id) {
        personRepository.deleteById(id);
    }


}