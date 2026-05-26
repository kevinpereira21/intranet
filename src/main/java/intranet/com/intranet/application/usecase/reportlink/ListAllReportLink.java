package intranet.com.intranet.application.usecase.reportlink;

import intranet.com.intranet.application.gateway.ReportLinkGateway;
import intranet.com.intranet.domain.entity.ReportLink;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllReportLink {

    private ReportLinkGateway reportLinkGateway;

    public List<ReportLink> execute(){
        return reportLinkGateway.findAll();
    }
}
