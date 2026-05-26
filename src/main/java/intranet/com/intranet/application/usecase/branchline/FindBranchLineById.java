package intranet.com.intranet.application.usecase.branchline;

import intranet.com.intranet.application.gateway.BranchLineGateway;
import intranet.com.intranet.domain.entity.BranchLine;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindBranchLineById {

    private final BranchLineGateway branchLineGateway;

    public Optional<BranchLine> execute(Integer id) {
        return branchLineGateway.findById(id);
    }
}
