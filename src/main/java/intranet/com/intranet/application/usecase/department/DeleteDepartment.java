package intranet.com.intranet.application.usecase.department;

import intranet.com.intranet.application.gateway.DepartmentGateway;
import intranet.com.intranet.domain.entity.Department;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DeleteDepartment {

    private final DepartmentGateway departmentGateway;

    public void execute(Integer id){
        departmentGateway.deleteById(id);
    }
}
