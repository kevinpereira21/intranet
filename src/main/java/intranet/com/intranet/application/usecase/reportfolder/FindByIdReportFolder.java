package intranet.com.intranet.application.usecase.reportfolder;

import ch.qos.logback.core.model.Model;
import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindByIdReportFolder {

    private final ReportFolderGateway reportFolderGateway;

    public Optional<ReportFolder> execute(Long id) {
        return reportFolderGateway.findById(id);
    }
}
