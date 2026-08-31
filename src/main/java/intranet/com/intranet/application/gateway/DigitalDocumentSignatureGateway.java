package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.DigitalDocumentSignature;
import intranet.com.intranet.infrastructure.repository.DigitalDocumentSignatureRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DigitalDocumentSignatureGateway {

    private final DigitalDocumentSignatureRepository digitalDocumentSignatureRepository;

    public boolean existsByDocumentIdAndUserId(Integer documentId, Integer userId) {
        return digitalDocumentSignatureRepository.existsByDocumentIdAndUserId(documentId, userId);
    }

    public DigitalDocumentSignature save(DigitalDocumentSignature signature) {
        return digitalDocumentSignatureRepository.save(signature);
    }
}
