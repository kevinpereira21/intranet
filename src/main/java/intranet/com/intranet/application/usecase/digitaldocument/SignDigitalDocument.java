package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentSignatureGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentSignature;
import intranet.com.intranet.domain.entity.User;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.sql.Timestamp;
import java.time.Instant;

@Service
@AllArgsConstructor
public class SignDigitalDocument {

    private final DigitalDocumentGateway digitalDocumentGateway;
    private final DigitalDocumentSignatureGateway digitalDocumentSignatureGateway;
    private final UserGateway userGateway;

    @Transactional
    public DigitalDocument execute(Integer documentId, String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        DigitalDocument document = digitalDocumentGateway.findById(documentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Documento nao encontrado"));

        if (digitalDocumentSignatureGateway.existsByDocumentIdAndUserId(documentId, user.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Documento ja assinado por este usuario");
        }

        Timestamp signedAt = Timestamp.from(Instant.now());
        String signerName = resolveSignerName(user);

        DigitalDocumentSignature signature = new DigitalDocumentSignature();
        signature.setDocument(document);
        signature.setUser(user);
        signature.setSignerName(signerName);
        signature.setDate(signedAt);
        signature.setSignedContentHtml(buildSignedContentHtml(document, signerName, signedAt));

        document.getSignatures().add(signature);

        return digitalDocumentGateway.save(document);
    }

    private String resolveSignerName(User user) {
        if (user.getPerson() != null && user.getPerson().getName() != null && !user.getPerson().getName().isBlank()) {
            return user.getPerson().getName();
        }

        return user.getUsername();
    }

    private String buildSignedContentHtml(DigitalDocument document, String signerName, Timestamp signedAt) {
        return """
                %s
                <hr>
                <section>
                    <p><strong>Assinado eletronicamente</strong></p>
                    <p>%s - %s</p>
                </section>
                """.formatted(document.getContentHtml(), signerName, signedAt);
    }
}
