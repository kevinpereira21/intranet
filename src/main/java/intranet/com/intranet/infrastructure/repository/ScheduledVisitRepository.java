package intranet.com.intranet.infrastructure.repository;

import intranet.com.intranet.domain.entity.ScheduledVisit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduledVisitRepository extends JpaRepository<ScheduledVisit,Integer>{
}
