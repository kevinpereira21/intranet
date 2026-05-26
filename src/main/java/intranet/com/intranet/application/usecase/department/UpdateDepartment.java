package intranet.com.intranet.application.usecase.department;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import intranet.com.intranet.domain.entity.Department;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UpdateDepartment {

    private final DepartmentGateway departmentGateway;

    public Department execute(Department department){
        return departmentGateway.save(department);
    }
}
