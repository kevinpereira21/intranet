package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.domain.enums.DigitalDocumentStatus;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;

@Service
@AllArgsConstructor
public class CreateDigitalDocument {

    private final DigitalDocumentGateway digitalDocumentGateway;
    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final UserGateway userGateway;

    @Transactional
    public DigitalDocument execute(Integer folderId, String contentHtml, String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado"));

        DigitalDocumentFolder folder = digitalDocumentFolderGateway.findById(folderId)
                .orElseThrow(() -> new IllegalArgumentException("Pasta nao encontrada"));

        DigitalDocument digitalDocument = new DigitalDocument();
        digitalDocument.setOpeningUser(user);
        digitalDocument.setOpeningDate(Timestamp.from(Instant.now()));
        digitalDocument.setContentHtml(contentHtml);
        digitalDocument.setStatus(DigitalDocumentStatus.STARTED);

        DigitalDocument savedDocument = digitalDocumentGateway.save(digitalDocument);

        if (folder.getDigitalDocuments() == null) {
            folder.setDigitalDocuments(new ArrayList<>());
        }

        folder.getDigitalDocuments().add(savedDocument);
        digitalDocumentFolderGateway.save(folder);

        return savedDocument;
    }
}
