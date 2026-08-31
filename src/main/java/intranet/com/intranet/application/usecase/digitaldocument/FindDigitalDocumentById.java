package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindDigitalDocumentById {

    private final DigitalDocumentGateway digitalDocumentGateway;

    public Optional<DigitalDocument> execute(Integer id) {
        return digitalDocumentGateway.findById(id);
    }
}
