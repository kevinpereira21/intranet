package intranet.com.intranet.application.usecase.department;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import intranet.com.intranet.domain.entity.Department;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ListAllDepartment {

    private final DepartmentGateway departmentGateway;

    public List<Department> execute(){
        return departmentGateway.findAll();
    }
}
