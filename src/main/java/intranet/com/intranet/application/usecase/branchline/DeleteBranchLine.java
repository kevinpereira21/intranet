package intranet.com.intranet.application.usecase.branchline;

import intranet.com.intranet.application.gateway.BranchLineGateway;
import intranet.com.intranet.domain.entity.BranchLine;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteBranchLine {

    private final BranchLineGateway branchLineGateway;

    public void execute(Integer id) {
        branchLineGateway.deleteById(id);
    }
}
