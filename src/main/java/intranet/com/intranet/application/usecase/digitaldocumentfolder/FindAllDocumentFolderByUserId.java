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
public class FindAllDocumentFolderByUserId {

    private final DigitalDocumentFolderGateway digitalDocumentFolderGateway;
    private final UserGateway userGateway;

    public List<DigitalDocumentFolder> execute(String username){
        Optional<User> user = userGateway.findByUsername(username);
        return digitalDocumentFolderGateway.findAllByUserId(
                user.get().getId(),
                resolveDepartmentId(user.get())
        );
    }

    public List<DigitalDocumentFolder> executeAll(String username){
        Optional<User> user = userGateway.findByUsername(username);
        return digitalDocumentFolderGateway.findAllAvailableByUserId(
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
