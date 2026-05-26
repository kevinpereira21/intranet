package intranet.com.intranet.application.usecase.scheduledvisit;

import intranet.com.intranet.application.gateway.ScheduledVisitGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteScheduledVisit {

    private final ScheduledVisitGateway scheduledVisitGateway;

    public void execute(Integer id) {
        scheduledVisitGateway.deleteById(id);
    }
}
