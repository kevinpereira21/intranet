package intranet.com.intranet.application.gateway;

import intranet.com.intranet.domain.entity.User;
import intranet.com.intranet.infrastructure.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class UserGateway {

    private final UserRepository userRepository;

    public User save(User user) {
        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    public Optional<User> findById(Integer id) {
        return userRepository.findById(id);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public List<User> findAllByDepartmentId(Integer departmentId) {
        return userRepository.findAllByDepartmentId(departmentId);
    }

    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }
}
