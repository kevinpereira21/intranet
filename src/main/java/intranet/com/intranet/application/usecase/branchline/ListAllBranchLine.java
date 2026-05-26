package intranet.com.intranet.application.usecase.branchline;

import intranet.com.intranet.application.gateway.BranchLineGateway;
import intranet.com.intranet.domain.entity.BranchLine;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllBranchLine {

    private final BranchLineGateway branchLineGateway;

    public List<BranchLine> execute() {
        return branchLineGateway.findAll();
    }
}
