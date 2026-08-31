package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateDigitalDocument {

    private final DigitalDocumentGateway digitalDocumentGateway;

    public DigitalDocument execute(Integer id, String contentHtml) {
        DigitalDocument digitalDocument = digitalDocumentGateway.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Documento nao encontrado"));

        if (digitalDocument.getSignatures() != null && !digitalDocument.getSignatures().isEmpty()) {
            throw new IllegalStateException("Documento assinado nao pode ser editado");
        }

        digitalDocument.setContentHtml(contentHtml);

        return digitalDocumentGateway.save(digitalDocument);
    }
}
