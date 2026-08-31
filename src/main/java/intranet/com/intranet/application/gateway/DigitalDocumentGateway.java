package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.infrastructure.repository.DigitalDocumentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class DigitalDocumentGateway {

    private final DigitalDocumentRepository digitalDocumentRepository;

    public Optional<DigitalDocument> findById(Integer id) {
        return digitalDocumentRepository.findById(id);
    }

    public DigitalDocument save(DigitalDocument digitalDocument) {
        return digitalDocumentRepository.save(digitalDocument);
    }

    public void deleteById(Integer id) {
        digitalDocumentRepository.deleteById(id);
    }
}
