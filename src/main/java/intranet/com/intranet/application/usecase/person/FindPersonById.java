package intranet.com.intranet.application.usecase.person;

import intranet.com.intranet.application.gateway.PersonGateway;
import intranet.com.intranet.domain.entity.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindPersonById {

    private PersonGateway personGateway;

    public Optional<Person> execute(Integer id){
        return personGateway.findById(id);
    }
}
