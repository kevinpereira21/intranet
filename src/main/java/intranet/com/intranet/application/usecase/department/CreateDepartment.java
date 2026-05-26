package intranet.com.intranet.application.usecase.department;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import intranet.com.intranet.domain.entity.Department;

@Service
@AllArgsConstructor
public class CreateDepartment {

    private final DepartmentGateway departmentGateway;

    public Department execute(Department department) {
        return departmentGateway.save(department);
    }
}
