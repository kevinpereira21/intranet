package intranet.com.intranet.application.usecase.reportfolder;

import intranet.com.intranet.application.gateway.ReportFolderGateway;
import intranet.com.intranet.domain.entity.ReportFolder;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class FindByParentFolder {

    private final ReportFolderGateway reportFolderGateway;

    public List<ReportFolder> execute(Long id) {
        return reportFolderGateway.findByIdReportFolder(id);
    }
;}
