package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentShipmentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.Department;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.domain.enums.DigitalDocumentStatus;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.Instant;

@Service
@AllArgsConstructor
public class SendDigitalDocument {

    private final DigitalDocumentShipmentGateway digitalDocumentShipmentGateway;
    private final DigitalDocumentGateway digitalDocumentGateway;
    private final DepartmentGateway departmentGateway;
    private final UserGateway userGateway;

    public DigitalDocumentShipment execute(Integer documentId,
                                           Integer destinationDepartmentId,
                                           Integer destinationUserId,
                                           String message,
                                           String username) {
        User sender = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        DigitalDocument document = digitalDocumentGateway.findById(documentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Documento nao encontrado"));

        Department destinationDepartment = departmentGateway.findById(destinationDepartmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Departamento nao encontrado"));

        User destinationUser = null;

        if (destinationUserId != null) {
            destinationUser = userGateway.findById(destinationUserId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario de destino nao encontrado"));

            if (destinationUser.getPerson() == null
                    || destinationUser.getPerson().getDepartment() == null
                    || !destinationUser.getPerson().getDepartment().getId().equals(destinationDepartmentId)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario de destino nao pertence ao departamento informado");
            }
        }

        DigitalDocumentShipment shipment = new DigitalDocumentShipment();
        shipment.setDocument(document);
        shipment.setSender(sender);
        shipment.setDestinationDepartment(destinationDepartment);
        shipment.setDestinationUser(destinationUser);
        shipment.setMessage(message);
        shipment.setSendDate(Timestamp.from(Instant.now()));

        document.setStatus(DigitalDocumentStatus.RECEIPT);
        digitalDocumentGateway.save(document);

        return digitalDocumentShipmentGateway.save(shipment);
    }
}
