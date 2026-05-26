package intranet.com.intranet.application.usecase.person;

import intranet.com.intranet.application.gateway.PersonGateway;
import intranet.com.intranet.domain.entity.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdatePerson {

    private PersonGateway personGateway;

    public Person execute(Person person){
        return personGateway.save(person);
    }
}
