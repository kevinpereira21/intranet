package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.DigitalDocumentShipment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DigitalDocumentShipmentRepository extends JpaRepository<DigitalDocumentShipment, Integer> {

    @Query("""
        SELECT DISTINCT s
        FROM DigitalDocumentShipment s
        JOIN FETCH s.document d
        LEFT JOIN FETCH d.signatures
        LEFT JOIN FETCH s.sender sender
        LEFT JOIN FETCH sender.person
        JOIN FETCH s.destinationDepartment
        LEFT JOIN FETCH s.destinationUser destinationUser
        LEFT JOIN FETCH destinationUser.person
        WHERE s.receiveDate IS NULL
        AND s.destinationDepartment.id = :departmentId
        AND (s.destinationUser IS NULL OR s.destinationUser.id = :userId)
        ORDER BY s.sendDate DESC
    """)
    List<DigitalDocumentShipment> findPendingForUserDepartment(@Param("departmentId") Integer departmentId,
                                                               @Param("userId") Integer userId);
}
