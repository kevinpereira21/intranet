package intranet.com.intranet.infrastructure.security;

import intranet.com.intranet.application.gateway.PersonGateway;
import intranet.com.intranet.application.gateway.RoleGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.Person;
import intranet.com.intranet.domain.entity.Role;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@AllArgsConstructor
public class SecurityDataInitializer implements CommandLineRunner {

    private final RoleGateway roleGateway;
    private final UserGateway userGateway;
    private final PersonGateway personGateway;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role rootRole = createRoleIfMissing("ROOT");
        Role coordinatorRole = createRoleIfMissing("COORDENADOR");
        Role driverRole = createRoleIfMissing("INFORMATICA");
        Role contactRole = createRoleIfMissing("CONTATO");

        createUserIfMissing("root", "root123", List.of(rootRole));
        createUserIfMissing("coordenador", "coordenador123", List.of(coordinatorRole));
        createUserIfMissing("informatica", "informatica123", List.of(driverRole));
        createUserIfMissing("contato", "contato123", List.of(contactRole));
    }

    private Role createRoleIfMissing(String roleName) {
        Optional<Role> existingRole = roleGateway.findByName(roleName);
        return existingRole.orElseGet(() -> {
            Role role = new Role();
            role.setName(roleName);
            return roleGateway.save(role);
        });
    }

    private void createUserIfMissing(String username, String password, List<Role> roles) {
        Optional<User> existingUser = userGateway.findByUsername(username);
        if (existingUser.isEmpty()) {
            // Create Person first
            Person person = new Person();
            person.setEmail(username + "@melc.com");
            person = personGateway.save(person);

            // Create User
            User user = new User();
            user.setUsername(username);
            user.setPassword(passwordEncoder.encode(password));
            user.setRoles(roles);
            user.setPerson(person);
            userGateway.save(user);
        }
    }

    private String getDisplayName(String username) {
        switch (username) {
            case "root": return "Administrador";
            case "coordenador": return "Coordenador";
            case "motorista": return "Motorista";
            case "contato": return "Contato";
            default: return username;
        }
    }
}
