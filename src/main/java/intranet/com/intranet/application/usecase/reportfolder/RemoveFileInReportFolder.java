package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.File;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RemoveFileInReportFolder {

    private final ReportFolderGateway reportFolderGateway;

    public void execute(ReportFolder reportFolder, File file){

        reportFolder.getFiles().removeIf(f -> f.getId().equals(file.getId()));

        reportFolderGateway.save(reportFolder);
    }
}
