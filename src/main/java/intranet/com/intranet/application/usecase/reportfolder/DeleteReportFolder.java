package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteReportFolder {

    private ReportFolderGateway reportFolderGateway;

    public void execute(Long id){
        reportFolderGateway.deleteById(id);
    }
}
