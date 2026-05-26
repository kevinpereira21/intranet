package intranet.com.intranet.application.usecase.department;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import intranet.com.intranet.domain.entity.Department;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class FindDepartmentById {

    private final DepartmentGateway departmentGateway;

    public Optional<Department>  execute(Integer id){
        return departmentGateway.findById(id);
    }
}
