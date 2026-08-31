package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.DigitalDocument;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.infrastructure.repository.DigitalDocumentFolderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class DigitalDocumentFolderGateway {

    private final DigitalDocumentFolderRepository digitalDocumentFolderRepository;

    public List<DigitalDocumentFolder> findAll(){
        return digitalDocumentFolderRepository.findAll();
    }

    public List<DigitalDocumentFolder> findAllByUserId(Integer id, Integer departmentId){
        return digitalDocumentFolderRepository.findAllByUserId(id, departmentId);
    }

    public List<DigitalDocumentFolder> findAllAvailableByUserId(Integer id, Integer departmentId){
        return digitalDocumentFolderRepository.findAllAvailableByUserId(id, departmentId);
    }

    public List<DigitalDocumentFolder> findAllByDigitalDocumentId(Integer documentId){
        return digitalDocumentFolderRepository.findAllByDigitalDocumentId(documentId);
    }

    public Optional<DigitalDocumentFolder> findById(Integer id){
        return digitalDocumentFolderRepository.findById(id);
    }

    public DigitalDocumentFolder save(DigitalDocumentFolder documentFolder){
        return digitalDocumentFolderRepository.save(documentFolder);
    }

    public void deleteById(Integer id){
        digitalDocumentFolderRepository.deleteById(id);
    }

    public List<DigitalDocumentFolder> findAllByParentFolderId(Integer parentId, Integer userId, Integer departmentId){
        return digitalDocumentFolderRepository.findAllByParentFolderId(parentId, userId, departmentId);
    }


}
