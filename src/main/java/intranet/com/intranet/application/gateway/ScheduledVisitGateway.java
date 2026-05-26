package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.ScheduledVisit;
import intranet.com.intranet.infrastructure.repository.ScheduledVisitRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ScheduledVisitGateway {

    private final ScheduledVisitRepository scheduledVisitRepository;

    public Optional<ScheduledVisit> findById(Integer id) {
        return scheduledVisitRepository.findById(id);
    }

    public ScheduledVisit save(ScheduledVisit scheduledVisit) {
        return scheduledVisitRepository.save(scheduledVisit);
    }

    public List<ScheduledVisit> findAll() {
        return scheduledVisitRepository.findAll();
    }

    public void deleteById(Integer id) {
        scheduledVisitRepository.deleteById(id);
    }
}
