package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.usecase.department.*;
import intranet.com.intranet.domain.entity.Department;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping({"/api/departments","/api/departamentos"})
@AllArgsConstructor
public class DepartmentRestController {

    private final CreateDepartment createDepartment;
    private final ListAllDepartment listAllDepartment;
    private final FindDepartmentById findDepartmentById;
    private final UpdateDepartment updateDepartment;
    private final DeleteDepartment deleteDepartment;

    @GetMapping
    public ResponseEntity<List<Department>> findAll(){
        List<Department> departments = listAllDepartment.execute();
        return ResponseEntity.ok(departments);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> findById(@PathVariable Integer id){
        Optional<Department> department = findDepartmentById.execute(id);
        return department.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Department> create(@RequestBody Department department){
        Department newDepartment = createDepartment.execute(department);
        return ResponseEntity.ok(newDepartment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@PathVariable Integer id, @RequestBody Department department){
        department.setId(id);
        Department newDepartment = updateDepartment.execute(department);
        return ResponseEntity.ok(newDepartment);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        deleteDepartment.execute(id);
    }
}
