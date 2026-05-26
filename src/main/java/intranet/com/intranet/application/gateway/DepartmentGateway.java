package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.Department;
import intranet.com.intranet.infrastructure.repository.DepartmentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class DepartmentGateway {

    private DepartmentRepository departmentRepository;

    public Optional<Department> findById(Integer id) {
        return departmentRepository.findById(id);
    }

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }
}
