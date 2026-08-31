package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.DigitalDocumentoHistory;
import intranet.com.intranet.infrastructure.repository.DigitalDocumentHistoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class DigitalDocumentHistoryGateway {

    private final DigitalDocumentHistoryRepository digitalDocumentHistoryRepository;

    public DigitalDocumentoHistory save(DigitalDocumentoHistory history) {
        return digitalDocumentHistoryRepository.save(history);
    }
}
