package intranet.com.intranet.application.usecase.digitaldocumentfolder;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindDocumentFolderById {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;

    public Optional<DigitalDocumentFolder> execute(Integer id) {
        return digitalDocumentFolderGateway.findById(id);
    }
}
