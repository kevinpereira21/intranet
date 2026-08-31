package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentHistoryGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentShipmentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.domain.entity.DigitalDocumentoHistory;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.domain.enums.DigitalDocumentStatus;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.Instant;

@Service
@AllArgsConstructor
public class RejectDigitalDocumentShipment {

    private final DigitalDocumentShipmentGateway digitalDocumentShipmentGateway;
    private final DigitalDocumentGateway digitalDocumentGateway;
    private final DigitalDocumentHistoryGateway digitalDocumentHistoryGateway;
    private final UserGateway userGateway;

    @Transactional
    public void execute(Integer shipmentId, String reason, String username) {
        if (reason == null || reason.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o motivo da rejeicao");
        }

        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        DigitalDocumentShipment shipment = findPendingShipmentForUser(shipmentId, user);
        DigitalDocument document = shipment.getDocument();

        DigitalDocumentoHistory history = new DigitalDocumentoHistory();
        history.setDigitalDocument(document);
        history.setUser(user);
        history.setDate(Timestamp.from(Instant.now()));
        history.setDescription("Remessa rejeitada: " + reason.trim());

        DigitalDocumentoHistory savedHistory = digitalDocumentHistoryGateway.save(history);

        document.getHistory().add(savedHistory);
        document.setStatus(DigitalDocumentStatus.REJECTED);

        shipment.setReceiver(user);
        shipment.setReceiveDate(Timestamp.from(Instant.now()));

        digitalDocumentGateway.save(document);
        digitalDocumentShipmentGateway.save(shipment);
    }

    private DigitalDocumentShipment findPendingShipmentForUser(Integer shipmentId, User user) {
        DigitalDocumentShipment shipment = digitalDocumentShipmentGateway.findById(shipmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tramitacao nao encontrada"));

        if (shipment.getReceiveDate() != null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tramitacao ja processada");
        }

        if (user.getPerson() == null
                || user.getPerson().getDepartment() == null
                || shipment.getDestinationDepartment() == null
                || !shipment.getDestinationDepartment().getId().equals(user.getPerson().getDepartment().getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tramitacao nao pertence ao departamento do usuario");
        }

        if (shipment.getDestinationUser() != null && !shipment.getDestinationUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Tramitacao direcionada a outro usuario");
        }

        return shipment;
    }
}
