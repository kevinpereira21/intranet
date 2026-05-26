package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.TicketHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketHistoryRepository extends JpaRepository<TicketHistory,Integer> {
}
