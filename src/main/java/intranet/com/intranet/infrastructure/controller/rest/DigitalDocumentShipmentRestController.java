package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.digitaldocument.ListPendingDigitalDocumentShipments;
import intranet.com.intranet.application.usecase.digitaldocument.ReceiveDigitalDocumentShipment;
import intranet.com.intranet.application.usecase.digitaldocument.RejectDigitalDocumentShipment;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import intranet.com.intranet.domain.entity.DigitalDocumentSignature;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.util.List;

@RestController
@RequestMapping({"/api/digital-document-shipments", "/api/documentos-digitais-remessas"})
@AllArgsConstructor
public class DigitalDocumentShipmentRestController {

    private final ListPendingDigitalDocumentShipments listPendingDigitalDocumentShipments;
    private final ReceiveDigitalDocumentShipment receiveDigitalDocumentShipment;
    private final RejectDigitalDocumentShipment rejectDigitalDocumentShipment;

    @GetMapping("/pending")
    public ResponseEntity<List<DigitalDocumentShipmentDto>> findPending(Authentication authentication) {
        return ResponseEntity.ok(
                listPendingDigitalDocumentShipments.execute(authentication.getName())
                        .stream()
                        .map(this::toDto)
                        .toList()
        );
    }

    @PostMapping("/{id}/receive")
    public ResponseEntity<Void> receive(@PathVariable Integer id,
                                        @RequestBody ReceiveDigitalDocumentShipmentRequest request,
                                        Authentication authentication) {
        receiveDigitalDocumentShipment.execute(id, request.getFolderId(), authentication.getName());

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/reject")
    public ResponseEntity<Void> reject(@PathVariable Integer id,
                                       @RequestBody RejectDigitalDocumentShipmentRequest request,
                                       Authentication authentication) {
        rejectDigitalDocumentShipment.execute(id, request.getReason(), authentication.getName());

        return ResponseEntity.ok().build();
    }

    private DigitalDocumentShipmentDto toDto(DigitalDocumentShipment shipment) {
        DigitalDocument document = shipment.getDocument();

        return new DigitalDocumentShipmentDto(
                shipment.getId(),
                shipment.getMessage(),
                shipment.getSendDate(),
                shipment.getDestinationDepartment() != null ? shipment.getDestinationDepartment().getName() : "",
                resolveUserName(shipment.getDestinationUser()),
                resolveUserName(shipment.getSender()),
                new DigitalDocumentDto(
                        document.getId(),
                        document.getStatus() != null ? document.getStatus().name() : "",
                        document.getOpeningDate(),
                        document.getContentHtml(),
                        document.getSignatures()
                                .stream()
                                .map(signature -> new DigitalDocumentSignatureDto(
                                        signature.getId(),
                                        signature.getSignerName(),
                                        signature.getDate()
                                ))
                                .toList()
                )
        );
    }

    private String resolveUserName(User user) {
        if (user == null) {
            return "";
        }

        if (user.getPerson() != null && user.getPerson().getName() != null && !user.getPerson().getName().isBlank()) {
            return user.getPerson().getName();
        }

        return user.getUsername();
    }

    public record DigitalDocumentShipmentDto(
            Integer id,
            String message,
            Timestamp sendDate,
            String destinationDepartmentName,
            String destinationUserName,
            String senderName,
            DigitalDocumentDto document
    ) {
    }

    public record DigitalDocumentDto(
            Integer id,
            String status,
            Timestamp openingDate,
            String contentHtml,
            List<DigitalDocumentSignatureDto> signatures
    ) {
    }

    public record DigitalDocumentSignatureDto(
            Integer id,
            String signerName,
            Timestamp date
    ) {
    }

    @Getter
    @Setter
    public static class ReceiveDigitalDocumentShipmentRequest {
        private Integer folderId;
    }

    @Getter
    @Setter
    public static class RejectDigitalDocumentShipmentRequest {
        private String reason;
    }
}
