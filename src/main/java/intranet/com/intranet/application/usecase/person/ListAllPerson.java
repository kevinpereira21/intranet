package intranet.com.intranet.application.usecase.person;

import intranet.com.intranet.application.gateway.PersonGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import intranet.com.intranet.domain.entity.Person;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllPerson {

    private final PersonGateway personGateway;

    public List<Person> execute() {
        return personGateway.findAll();
    }
}