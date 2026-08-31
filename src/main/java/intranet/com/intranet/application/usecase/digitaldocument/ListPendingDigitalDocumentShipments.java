package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentShipmentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@AllArgsConstructor
public class ListPendingDigitalDocumentShipments {

    private final DigitalDocumentShipmentGateway digitalDocumentShipmentGateway;
    private final UserGateway userGateway;

    public List<DigitalDocumentShipment> execute(String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        if (user.getPerson() == null || user.getPerson().getDepartment() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario sem departamento vinculado");
        }

        return digitalDocumentShipmentGateway.findPendingForUserDepartment(
                user.getPerson().getDepartment().getId(),
                user.getId()
        );
    }
}
