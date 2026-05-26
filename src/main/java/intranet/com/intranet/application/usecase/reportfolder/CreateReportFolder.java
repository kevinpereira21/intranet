package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateReportFolder {

    private final ReportFolderGateway reportFolderGateway;

    public ReportFolder execute(ReportFolder reportFolder){
        return reportFolderGateway.save(reportFolder);
    }
}
