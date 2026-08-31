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

    public List<ReportFolder> findByIdReportFolder(Long idReportFolder, Integer userId, Integer departmentId) {
        return reportFolderRepository.findByParentFolderId(idReportFolder, userId, departmentId);
    }

    public List<ReportFolder> findByParentFolderIsNull(Integer userId, Integer departmentId) {
        return reportFolderRepository.findByParentFolderIsNull(userId, departmentId);
    }

    public List<ReportFolder> findAllAccessible(Integer userId, Integer departmentId) {
        return reportFolderRepository.findAllAccessible(userId, departmentId);
    }

    public void deleteById(Long id){
        reportFolderRepository.deleteById(id);
    }


}
