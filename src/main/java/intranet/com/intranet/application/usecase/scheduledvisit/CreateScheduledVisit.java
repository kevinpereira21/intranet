package intranet.com.intranet.application.usecase.scheduledvisit;

import intranet.com.intranet.application.gateway.ScheduledVisitGateway;
import intranet.com.intranet.domain.entity.ScheduledVisit;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateScheduledVisit {

    private final ScheduledVisitGateway scheduledVisitGateway;

    public ScheduledVisit execute(ScheduledVisit scheduledVisit) {
        return scheduledVisitGateway.save(scheduledVisit);
    }
}
