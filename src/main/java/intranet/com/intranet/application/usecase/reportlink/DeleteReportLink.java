package intranet.com.intranet.application.usecase.reportlink;

import intranet.com.intranet.application.gateway.ReportLinkGateway;
import intranet.com.intranet.domain.entity.ReportLink;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteReportLink {

    private final ReportLinkGateway reportLinkGateway;

    public void execute(Integer id){
        reportLinkGateway.deleteById(id);
    }
}
