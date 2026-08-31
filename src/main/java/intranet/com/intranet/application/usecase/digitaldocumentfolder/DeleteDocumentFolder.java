package intranet.com.intranet.application.usecase.digitaldocumentfolder;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteDocumentFolder {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;

    public void execute(Integer id){
        digitalDocumentFolderGateway.deleteById(id);
    }
}
