package intranet.com.intranet.application.usecase.person;

import intranet.com.intranet.application.gateway.PersonGateway;
import intranet.com.intranet.domain.entity.Person;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeletePerson {

    private final PersonGateway personGateway;

    public void execute(Integer id){
        personGateway.deleteById(id);
    }
}
