package intranet.com.intranet.application.usecase.digitaldocumentfolder;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateDocumentFolder {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;

    public DigitalDocumentFolder execute(DigitalDocumentFolder documentFolder, String username) {
        DigitalDocumentFolder existingFolder = digitalDocumentFolderGateway.findById(documentFolder.getId())
                .orElseThrow(() -> new IllegalArgumentException("Pasta nao encontrada"));

        existingFolder.setName(documentFolder.getName());
        existingFolder.setParentFolder(documentFolder.getParentFolder());
        existingFolder.setPublicFolder(documentFolder.isPublicFolder());
        existingFolder.setDepartmentAccess(documentFolder.isDepartmentAccess());
        existingFolder.setAllowedUsers(documentFolder.getAllowedUsers());

        return digitalDocumentFolderGateway.save(existingFolder);
    }
}
