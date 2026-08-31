package intranet.com.intranet.infrastructure.controller.rest;

import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserRestController {

    private final UserGateway userGateway;

    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        List<User> users = userGateway.findAll();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<User>> findAllByDepartmentId(@PathVariable Integer departmentId) {
        return ResponseEntity.ok(userGateway.findAllByDepartmentId(departmentId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Integer id) {
        return userGateway.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<User> save(@RequestBody User user) {
        User savedUser = userGateway.save(user);
        return ResponseEntity.ok(savedUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable Integer id, @RequestBody User user) {
        return userGateway.findById(id)
                .map(existingUser -> {
                    user.setId(id);
                    User updatedUser = userGateway.save(user);
                    return ResponseEntity.ok(updatedUser);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Integer id) {
        if (userGateway.findById(id).isPresent()) {
            userGateway.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
