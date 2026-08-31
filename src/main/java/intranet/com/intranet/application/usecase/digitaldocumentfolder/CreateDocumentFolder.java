package intranet.com.intranet.application.usecase.digitaldocumentfolder;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CreateDocumentFolder {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final UserGateway userGateway;

    public DigitalDocumentFolder execute(DigitalDocumentFolder documentFolder, String username) {
        Optional<User> user = userGateway.findByUsername(username);
        documentFolder.setUser(user.get());
        documentFolder.setCreatedAt(LocalDateTime.now());
        return digitalDocumentFolderGateway.save(documentFolder);
    }
}
