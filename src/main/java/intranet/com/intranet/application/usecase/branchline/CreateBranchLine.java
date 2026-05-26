package intranet.com.intranet.application.usecase.branchline;

import intranet.com.intranet.application.gateway.BranchLineGateway;
import intranet.com.intranet.domain.entity.BranchLine;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CreateBranchLine {

    private final BranchLineGateway branchLineGateway;

    public BranchLine execute(BranchLine branchLine) {

        return branchLineGateway.save(branchLine);
    }
}
