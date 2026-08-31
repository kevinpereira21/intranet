package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TicketHistoryRepository extends JpaRepository<TicketHistory,Integer> {
    List<TicketHistory> findByTicket_Id(Long ticketId);
}
