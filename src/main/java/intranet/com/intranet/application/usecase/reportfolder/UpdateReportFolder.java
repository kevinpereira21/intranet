package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateReportFolder {

    private final ReportFolderGateway reportFolderGateway;

    public ReportFolder execute(ReportFolder reportFolder){
        ReportFolder existingFolder = reportFolderGateway.findById(reportFolder.getId())
                .orElseThrow(() -> new IllegalArgumentException("Pasta nao encontrada"));

        existingFolder.setName(reportFolder.getName());
        existingFolder.setParentFolder(reportFolder.getParentFolder());
        existingFolder.setPublicFolder(reportFolder.isPublicFolder());
        existingFolder.setDepartmentAccess(reportFolder.isDepartmentAccess());
        existingFolder.setAllowedUsers(reportFolder.getAllowedUsers());

        return reportFolderGateway.save(existingFolder);
    }
}
