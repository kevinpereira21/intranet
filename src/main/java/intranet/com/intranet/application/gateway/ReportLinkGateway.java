package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.ReportLink;
import intranet.com.intranet.infrastructure.repository.ReportLinkRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class ReportLinkGateway {

    private final ReportLinkRepository reportLinkRepository;

    public Optional<ReportLink> findById(Integer id) {
        return  reportLinkRepository.findById(id);
    }

    public ReportLink save(ReportLink reportLink) {
        return reportLinkRepository.save(reportLink);
    }

    public List<ReportLink> findAll() {
        return reportLinkRepository.findAll();
    }

    public void deleteById(Integer id) {
        reportLinkRepository.deleteById(id);
    }
}
