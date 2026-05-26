package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.TicketCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketCategoryRepository extends JpaRepository<TicketCategory, Integer> {
}
