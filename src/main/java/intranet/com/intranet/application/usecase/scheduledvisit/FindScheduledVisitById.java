package intranet.com.intranet.application.usecase.scheduledvisit;

import intranet.com.intranet.application.gateway.ScheduledVisitGateway;
import intranet.com.intranet.domain.entity.ScheduledVisit;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindScheduledVisitById {

    private final ScheduledVisitGateway scheduledVisitGateway;

    public Optional<ScheduledVisit> execute(Integer id) {
        return scheduledVisitGateway.findById(id);
    }
}
