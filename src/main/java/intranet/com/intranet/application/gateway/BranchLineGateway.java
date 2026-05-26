package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.BranchLine;
import intranet.com.intranet.infrastructure.repository.BranchLineRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class BranchLineGateway {

    private final BranchLineRepository branchLineRepository;

    public Optional<BranchLine> findById(Integer id) {
        return branchLineRepository.findById(id);
    }

    public List<BranchLine> findAll() {
        return branchLineRepository.findAll();
    }

    public BranchLine save(BranchLine branchLine) {
        return branchLineRepository.save(branchLine);
    }

    public void deleteById(Integer id) {
        branchLineRepository.deleteById(id);
    }
}
