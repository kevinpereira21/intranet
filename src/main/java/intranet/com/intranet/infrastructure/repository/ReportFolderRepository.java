package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.ReportFolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportFolderRepository extends JpaRepository<ReportFolder, Long> {

    List<ReportFolder> findByParentFolderId(Long parentId);

    List<ReportFolder> findByParentFolderIsNull();

}
