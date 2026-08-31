package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.ReportFolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportFolderRepository extends JpaRepository<ReportFolder, Long> {

    @Query("""
        SELECT DISTINCT r
        FROM ReportFolder r
        LEFT JOIN r.allowedUsers allowedUser
        LEFT JOIN r.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE r.parentFolder.id = :parentId
        AND (
            owner.id = :userId
            OR r.publicFolder = true
            OR allowedUser.id = :userId
            OR (:departmentId IS NOT NULL AND r.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
    """)
    List<ReportFolder> findByParentFolderId(@Param("parentId") Long parentId,
                                            @Param("userId") Integer userId,
                                            @Param("departmentId") Integer departmentId);

    @Query("""
        SELECT DISTINCT r
        FROM ReportFolder r
        LEFT JOIN r.allowedUsers allowedUser
        LEFT JOIN r.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE r.parentFolder IS NULL
        AND (
            owner.id = :userId
            OR r.publicFolder = true
            OR allowedUser.id = :userId
            OR (:departmentId IS NOT NULL AND r.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
    """)
    List<ReportFolder> findByParentFolderIsNull(@Param("userId") Integer userId,
                                                @Param("departmentId") Integer departmentId);

    @Query("""
        SELECT DISTINCT r
        FROM ReportFolder r
        LEFT JOIN r.allowedUsers allowedUser
        LEFT JOIN r.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE (
            owner.id = :userId
            OR r.publicFolder = true
            OR allowedUser.id = :userId
            OR (:departmentId IS NOT NULL AND r.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
        ORDER BY r.name
    """)
    List<ReportFolder> findAllAccessible(@Param("userId") Integer userId,
                                         @Param("departmentId") Integer departmentId);

}
