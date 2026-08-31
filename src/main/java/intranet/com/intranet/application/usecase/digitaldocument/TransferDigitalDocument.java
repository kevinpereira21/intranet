package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.User;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@AllArgsConstructor
public class TransferDigitalDocument {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final DigitalDocumentGateway digitalDocumentGateway;
    private final UserGateway userGateway;

    @Transactional
    public void execute(Integer documentId, Integer sourceFolderId, Integer destinationFolderId, String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao encontrado"));

        DigitalDocumentFolder sourceFolder = digitalDocumentFolderGateway.findById(sourceFolderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pasta de origem nao encontrada"));

        DigitalDocumentFolder destinationFolder = digitalDocumentFolderGateway.findById(destinationFolderId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pasta de destino nao encontrada"));

        validateFolderOwner(sourceFolder, user);
        validateFolderOwner(destinationFolder, user);

        DigitalDocument document = digitalDocumentGateway.findById(documentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Documento nao encontrado"));

        boolean documentInSource = sourceFolder.getDigitalDocuments()
                .stream()
                .anyMatch(existingDocument -> existingDocument.getId().equals(documentId));

        if (!documentInSource) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Documento nao pertence a pasta de origem");
        }

        sourceFolder.getDigitalDocuments()
                .removeIf(existingDocument -> existingDocument.getId().equals(documentId));

        digitalDocumentFolderGateway.save(sourceFolder);

        boolean documentAlreadyInDestination = destinationFolder.getDigitalDocuments()
                .stream()
                .anyMatch(existingDocument -> existingDocument.getId().equals(documentId));

        if (!documentAlreadyInDestination) {
            destinationFolder.getDigitalDocuments().add(document);
        }

        digitalDocumentFolderGateway.save(destinationFolder);
    }

    private void validateFolderOwner(DigitalDocumentFolder folder, User user) {
        if (folder.getUser() == null || !folder.getUser().getId().equals(user.getId())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "A pasta de destino precisa ser sua");
        }
    }
}
