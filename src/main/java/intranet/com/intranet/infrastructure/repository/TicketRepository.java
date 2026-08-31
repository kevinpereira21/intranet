package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Integer> {

    @Query("select distinct t from Ticket t " +
            "left join fetch t.category c " +
            "left join fetch c.department " +
            "left join fetch c.ticketSLA " +
            "left join fetch t.ticketItems ti " +
            "left join fetch ti.ticketItem " +
            "where t.id = :id")
    Optional<Ticket> findByIdWithDetails(@Param("id") Integer id);

    @Query("select distinct t from Ticket t " +
            "left join fetch t.category c " +
            "left join fetch c.department " +
            "left join fetch c.ticketSLA " +
            "left join fetch t.ticketItems ti " +
            "left join fetch ti.ticketItem " +
            "where c.department.id = :departmentId")
    List<Ticket> findByCategoryDepartmentId(@Param("departmentId") Integer departmentId);

        @Query("select distinct t from Ticket t " +
            "left join fetch t.category c " +
            "left join fetch c.department " +
            "left join fetch c.ticketSLA " +
            "left join fetch t.ticketItems ti " +
            "left join fetch ti.ticketItem " +
            "where t.requester.id = :requesterId")
        List<Ticket> findByRequesterId(@Param("requesterId") Integer requesterId);
}
