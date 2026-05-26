package intranet.com.intranet.application.usecase.scheduledvisit;

import intranet.com.intranet.application.gateway.ScheduledVisitGateway;
import intranet.com.intranet.domain.entity.ScheduledVisit;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllScheduledVisit {

    private final ScheduledVisitGateway scheduledVisitGateway;

    public List<ScheduledVisit> execute() {
        return scheduledVisitGateway.findAll();
    }
}
