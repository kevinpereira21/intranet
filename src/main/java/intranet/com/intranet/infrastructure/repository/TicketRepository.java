package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    @Query("select distinct t from Ticket t " +
            "left join fetch t.category c " +
            "left join fetch c.department " +
            "left join fetch t.ticketItems ti " +
            "left join fetch ti.ticketItem " +
            "where c.department.id = :departmentId")
    List<Ticket> findByCategoryDepartmentId(@Param("departmentId") Integer departmentId);
}
