package intranet.com.intranet.application.usecase.reportlink;

import intranet.com.intranet.application.gateway.ReportLinkGateway;
import intranet.com.intranet.domain.entity.ReportLink;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindReportLinkById {

    private ReportLinkGateway reportLinkGateway;

    public Optional<ReportLink> execute(Integer id){
        return reportLinkGateway.findById(id);
    }
}
