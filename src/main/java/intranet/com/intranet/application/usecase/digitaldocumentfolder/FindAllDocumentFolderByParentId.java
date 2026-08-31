package intranet.com.intranet.application.usecase.digitaldocumentfolder;

import intranet.com.intranet.application.gateway.DigitalDocumentFolderGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class FindAllDocumentFolderByParentId {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final UserGateway userGateway;

    public List<DigitalDocumentFolder> execute(Integer parentId, String username){
        Optional<User> user = userGateway.findByUsername(username);

        return digitalDocumentFolderGateway.findAllByParentFolderId(
                parentId,
                user.get().getId(),
                resolveDepartmentId(user.get())
        );
    }

    private Integer resolveDepartmentId(User user) {
        if (user.getPerson() == null || user.getPerson().getDepartment() == null) {
            return null;
        }

        return user.getPerson().getDepartment().getId();
    }
}
