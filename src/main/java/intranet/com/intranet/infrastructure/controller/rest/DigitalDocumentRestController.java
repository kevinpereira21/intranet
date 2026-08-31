package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.digitaldocument.CreateDigitalDocument;
import intranet.com.intranet.application.usecase.digitaldocument.DeleteDigitalDocument;
import intranet.com.intranet.application.usecase.digitaldocument.FindDigitalDocumentById;
import intranet.com.intranet.application.usecase.digitaldocument.GenerateDigitalDocumentPdf;
import intranet.com.intranet.application.usecase.digitaldocument.SendDigitalDocument;
import intranet.com.intranet.application.usecase.digitaldocument.SignDigitalDocument;
import intranet.com.intranet.application.usecase.digitaldocument.TransferDigitalDocument;
import intranet.com.intranet.application.usecase.digitaldocument.UpdateDigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocument;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping({"/api/digital-documents", "/api/documentos-digitais"})
@AllArgsConstructor
public class DigitalDocumentRestController {

    private final CreateDigitalDocument createDigitalDocument;
    private final FindDigitalDocumentById findDigitalDocumentById;
    private final UpdateDigitalDocument updateDigitalDocument;
    private final DeleteDigitalDocument deleteDigitalDocument;
    private final SignDigitalDocument signDigitalDocument;
    private final SendDigitalDocument sendDigitalDocument;
    private final TransferDigitalDocument transferDigitalDocument;
    private final GenerateDigitalDocumentPdf generateDigitalDocumentPdf;

    @GetMapping("/{id}")
    public ResponseEntity<DigitalDocument> findById(@PathVariable Integer id) {
        Optional<DigitalDocument> digitalDocument = findDigitalDocumentById.execute(id);

        return digitalDocument
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DigitalDocument> create(@RequestBody CreateDigitalDocumentRequest request,
                                                  Authentication authentication) {
        DigitalDocument digitalDocument = createDigitalDocument.execute(
                request.getFolderId(),
                request.getContentHtml(),
                authentication.getName()
        );

        return ResponseEntity.ok(digitalDocument);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DigitalDocument> update(@PathVariable Integer id,
                                                  @RequestBody UpdateDigitalDocumentRequest request) {
        return ResponseEntity.ok(
                updateDigitalDocument.execute(id, request.getContentHtml())
        );
    }

    @PostMapping("/{id}/sign")
    public ResponseEntity<DigitalDocument> sign(@PathVariable Integer id,
                                                Authentication authentication) {
        return ResponseEntity.ok(
                signDigitalDocument.execute(id, authentication.getName())
        );
    }

    @PostMapping("/{id}/shipments")
    public ResponseEntity<Void> send(@PathVariable Integer id,
                                     @RequestBody SendDigitalDocumentRequest request,
                                     Authentication authentication) {
        sendDigitalDocument.execute(
                id,
                request.getDestinationDepartmentId(),
                request.getDestinationUserId(),
                request.getMessage(),
                authentication.getName()
        );

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/transfer")
    public ResponseEntity<Void> transfer(@PathVariable Integer id,
                                         @RequestBody TransferDigitalDocumentRequest request,
                                         Authentication authentication) {
        transferDigitalDocument.execute(
                id,
                request.getSourceFolderId(),
                request.getDestinationFolderId(),
                authentication.getName()
        );

        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/pdf")
    public ResponseEntity<byte[]> viewPdf(@PathVariable Integer id) {
        return pdfResponse(id, false);
    }

    @GetMapping("/{id}/pdf/download")
    public ResponseEntity<byte[]> downloadPdf(@PathVariable Integer id) {
        return pdfResponse(id, true);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id,
                                       @RequestBody DeleteDigitalDocumentRequest request) {
        deleteDigitalDocument.execute(id, request.getFolderId());

        return ResponseEntity.noContent().build();
    }

    private ResponseEntity<byte[]> pdfResponse(Integer id, boolean attachment) {
        byte[] pdf = generateDigitalDocumentPdf.execute(id);
        String filename = "documento-digital-" + id + ".pdf";

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.builder(attachment ? "attachment" : "inline")
                                .filename(filename)
                                .build()
                                .toString())
                .body(pdf);
    }

    @Getter
    @Setter
    public static class CreateDigitalDocumentRequest {
        private Integer folderId;
        private String contentHtml;
    }

    @Getter
    @Setter
    public static class UpdateDigitalDocumentRequest {
        private String contentHtml;
    }

    @Getter
    @Setter
    public static class DeleteDigitalDocumentRequest {
        private Integer folderId;
    }

    @Getter
    @Setter
    public static class SendDigitalDocumentRequest {
        private String message;
        private Integer destinationDepartmentId;
        private Integer destinationUserId;
    }

    @Getter
    @Setter
    public static class TransferDigitalDocumentRequest {
        private Integer sourceFolderId;
        private Integer destinationFolderId;
    }
}
