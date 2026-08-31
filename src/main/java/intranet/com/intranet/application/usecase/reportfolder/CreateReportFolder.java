package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class CreateReportFolder {

    private final ReportFolderGateway reportFolderGateway;
    private final UserGateway userGateway;

    public ReportFolder execute(ReportFolder reportFolder, String username){
        User user = userGateway.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Usuario nao encontrado"));

        reportFolder.setUser(user);
        reportFolder.setCreatedAt(LocalDateTime.now());

        return reportFolderGateway.save(reportFolder);
    }
}
