package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentShipmentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.domain.enums.DigitalDocumentStatus;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;

@Service
@AllArgsConstructor
public class ReceiveDigitalDocumentShipment {

    private final DigitalDocumentShipmentGateway digitalDocumentShipmentGateway;
    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final DigitalDocumentGateway digitalDocumentGateway;
    private final UserGateway userGateway;

    @Transactional
    public void execute(Integer shipmentId, Integer folderId, String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        DigitalDocumentShipment shipment = findPendingShipmentForUser(shipmentId, user);
        DigitalDocumentFolder folder = digitalDocumentFolderGateway.findById(folderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pasta nao encontrada"));

        if (folder.getUser() == null || !folder.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Pasta nao pertence ao usuario logado");
        }

        DigitalDocument document = shipment.getDocument();

        digitalDocumentFolderGateway.findAllByDigitalDocumentId(document.getId())
                .forEach(currentFolder -> {
                    currentFolder.getDigitalDocuments()
                            .removeIf(existingDocument -> existingDocument.getId().equals(document.getId()));

                    digitalDocumentFolderGateway.save(currentFolder);
                });

        if (folder.getDigitalDocuments() == null) {
            folder.setDigitalDocuments(new ArrayList<>());
        }

        boolean documentAlreadyInFolder = folder.getDigitalDocuments()
                .stream()
                .anyMatch(existingDocument -> existingDocument.getId().equals(document.getId()));

        if (!documentAlreadyInFolder) {
            folder.getDigitalDocuments().add(document);
        }

        shipment.setReceiver(user);
        shipment.setReceiveDate(Timestamp.from(Instant.now()));
        document.setStatus(DigitalDocumentStatus.RECEIVED);

        digitalDocumentFolderGateway.save(folder);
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
