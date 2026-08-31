package intranet.com.intranet.application.usecase.digitaldocument;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.DigitalDocumentGateway;
import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteDigitalDocument {

    private final DigitalDocumentGateway digitalDocumentGateway;
    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;

    @Transactional
    public void execute(Integer id, Integer folderId) {
        DigitalDocumentFolder folder = digitalDocumentFolderGateway.findById(folderId)
                .orElseThrow(() -> new IllegalArgumentException("Pasta nao encontrada"));

        DigitalDocument digitalDocument = digitalDocumentGateway.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Documento nao encontrado"));

        folder.getDigitalDocuments().removeIf(document -> document.getId().equals(id));
        digitalDocumentFolderGateway.save(folder);

        digitalDocumentGateway.deleteById(digitalDocument.getId());
    }
}
