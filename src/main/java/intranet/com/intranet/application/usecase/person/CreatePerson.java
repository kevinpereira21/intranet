package intranet.com.intranet.application.usecase.person;

import intranet.com.intranet.application.gateway.PersonGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import intranet.com.intranet.domain.entity.Person;

@Service
@AllArgsConstructor
public class CreatePerson {

    private final PersonGateway personGateway;

    public Person execute(Person person) {
        return personGateway.save(person);
    }
}