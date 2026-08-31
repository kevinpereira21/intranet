package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.DigitalDocumentFolder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DigitalDocumentFolderRepository  extends JpaRepository<DigitalDocumentFolder,Integer> {
    @Query("""
        SELECT DISTINCT d
        FROM DigitalDocumentFolder d
        LEFT JOIN d.allowedUsers allowedUser
        LEFT JOIN d.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE (
            d.user.id = :userId
            OR d.publicFolder = true
            OR allowedUser.id = :userId
            OR (d.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
        AND d.parentFolder IS NULL
    """)
    List<DigitalDocumentFolder> findAllByUserId(@Param("userId") Integer userId,
                                                @Param("departmentId") Integer departmentId);

    @Query("""
        SELECT DISTINCT d
        FROM DigitalDocumentFolder d
        LEFT JOIN d.allowedUsers allowedUser
        LEFT JOIN d.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE (
            d.user.id = :userId
            OR d.publicFolder = true
            OR allowedUser.id = :userId
            OR (d.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
        AND d.parentFolder IS NULL
    """)
    List<DigitalDocumentFolder> findAccessibleRootFolders(@Param("userId") Integer userId,
                                                          @Param("departmentId") Integer departmentId);

    @Query("""
        SELECT DISTINCT d
        FROM DigitalDocumentFolder d
        LEFT JOIN d.allowedUsers allowedUser
        LEFT JOIN d.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE (
            d.user.id = :userId
            OR d.publicFolder = true
            OR allowedUser.id = :userId
            OR (d.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
        ORDER BY d.name
    """)
    List<DigitalDocumentFolder> findAllAvailableByUserId(@Param("userId") Integer userId,
                                                         @Param("departmentId") Integer departmentId);

    @Query("""
        SELECT d
        FROM DigitalDocumentFolder d
        JOIN d.digitalDocuments document
        WHERE document.id = :documentId
    """)
    List<DigitalDocumentFolder> findAllByDigitalDocumentId(@Param("documentId") Integer documentId);

    @Query("""
        SELECT DISTINCT d
        FROM DigitalDocumentFolder d
        LEFT JOIN d.allowedUsers allowedUser
        LEFT JOIN d.user owner
        LEFT JOIN owner.person ownerPerson
        LEFT JOIN ownerPerson.department ownerDepartment
        WHERE d.parentFolder.id = :parentId
        AND (
            d.user.id = :userId
            OR d.publicFolder = true
            OR allowedUser.id = :userId
            OR (d.departmentAccess = true AND ownerDepartment.id = :departmentId)
        )
    """)
    List<DigitalDocumentFolder> findAllByParentFolderId(@Param("parentId") Integer parentId,
                                                        @Param("userId") Integer userId,
                                                        @Param("departmentId") Integer departmentId);
}
