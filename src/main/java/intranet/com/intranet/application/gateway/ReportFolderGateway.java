package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.ReportFolder;
import intranet.com.intranet.infrastructure.repository.ReportFolderRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ReportFolderGateway {

    private ReportFolderRepository reportFolderRepository;

    public ReportFolder save(ReportFolder reportFolder) {
        return reportFolderRepository.save(reportFolder);
    }

    public Optional<ReportFolder> findById(Long id) {
        return reportFolderRepository.findById(id);
    }

    public List<ReportFolder> findAll() {
        return reportFolderRepository.findAll();
    }

    public List<ReportFolder> findByIdReportFolder(Long idReportFolder) {
        return reportFolderRepository.findByParentFolderId(idReportFolder);
    }

    public List<ReportFolder> findByParentFolderIsNull() {
        return reportFolderRepository.findByParentFolderIsNull();
    }

    public void deleteById(Long id){
        reportFolderRepository.deleteById(id);
    }


}
