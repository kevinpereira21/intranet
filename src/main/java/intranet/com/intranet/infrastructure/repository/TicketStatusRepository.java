package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketStatusRepository extends JpaRepository<TicketStatus, Integer> {
}
