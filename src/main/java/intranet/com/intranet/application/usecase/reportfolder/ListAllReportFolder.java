package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllReportFolder {

    private final ReportFolderGateway reportFolderGateway;
    private final UserGateway userGateway;

    public List<ReportFolder> execute() {
        return reportFolderGateway.findAll();
    }

    public List<ReportFolder> execute(String username) {
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado"));

        return reportFolderGateway.findAllAccessible(user.getId(), resolveDepartmentId(user));
    }

    private Integer resolveDepartmentId(User user) {
        if (user.getPerson() == null || user.getPerson().getDepartment() == null) {
            return null;
        }

        return user.getPerson().getDepartment().getId();
    }
}
