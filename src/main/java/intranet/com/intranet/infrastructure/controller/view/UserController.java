package intranet.com.intranet.infrastructure.controller.view;


import intranet.com.intranet.application.gateway.PersonGateway;
import intranet.com.intranet.application.gateway.RoleGateway;
import intranet.com.intranet.application.gateway.UserGateway;
import intranet.com.intranet.domain.entity.Person;
import intranet.com.intranet.domain.entity.Role;
import intranet.com.intranet.domain.entity.User;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private static final String VIEW = "pages/users";

    private final UserGateway userGateway;
    private final RoleGateway roleGateway;
    private final PersonGateway personGateway;
    private final PasswordEncoder passwordEncoder;

    @GetMapping
    public String index(Model model) {
        List<User> users = userGateway.findAll();
        model.addAttribute("users", users);
        return VIEW + "/index";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("user", new User());
        addFormAttributes(model);
        return VIEW + "/form";
    }

    @PostMapping
    public String save(
            @ModelAttribute User user,
            @RequestParam(required = false) List<Integer> roleIds,
            @RequestParam(required = false) Integer personId,
            @RequestParam(required = false) String passwordConfirmation,
            RedirectAttributes redirectAttributes) {
        try {
            if (user.getPassword() == null || user.getPassword().isBlank()) {
                redirectAttributes.addFlashAttribute("error", "Informe a senha do usuário.");
                return "redirect:/users/create";
            }

            if (!user.getPassword().equals(passwordConfirmation)) {
                redirectAttributes.addFlashAttribute("error", "As senhas informadas não correspondem.");
                return "redirect:/users/create";
            }

            if (userGateway.findByUsername(user.getUsername()).isPresent()) {
                redirectAttributes.addFlashAttribute("error", "Já existe um usuário com este nome de acesso.");
                return "redirect:/users/create";
            }

            applyRelations(user, roleIds, personId);

            if (user.getPassword() != null && !user.getPassword().isBlank()) {
                user.setPassword(passwordEncoder.encode(user.getPassword()));
            }

            userGateway.save(user);
            redirectAttributes.addFlashAttribute("success", "Usuário salvo com sucesso!");
            return "redirect:/users";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Erro ao salvar usuário: " + e.getMessage());
            return "redirect:/users/create";
        }
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model, RedirectAttributes redirectAttributes) {
        return userGateway.findById(id)
                .map(user -> {
                    model.addAttribute("user", user);
                    addFormAttributes(model);
                    return VIEW + "/form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Usuário não encontrado!");
                    return "redirect:/users";
                });
    }

    @PostMapping("/{id}")
    public String update(
            @PathVariable Integer id,
            @ModelAttribute User user,
            @RequestParam(required = false) List<Integer> roleIds,
            @RequestParam(required = false) Integer personId,
            @RequestParam(required = false) String passwordConfirmation,
            RedirectAttributes redirectAttributes) {
        return userGateway.findById(id)
                .map(existingUser -> {
                    Optional<User> userWithSameUsername = userGateway.findByUsername(user.getUsername());
                    if (userWithSameUsername.isPresent() && !userWithSameUsername.get().getId().equals(id)) {
                        redirectAttributes.addFlashAttribute("error", "Já existe um usuário com este nome de acesso.");
                        return "redirect:/users/edit/" + id;
                    }

                    user.setId(id);
                    applyRelations(user, roleIds, personId);

                    if (user.getPassword() == null || user.getPassword().isBlank()) {
                        user.setPassword(existingUser.getPassword());
                    } else {
                        if (!user.getPassword().equals(passwordConfirmation)) {
                            redirectAttributes.addFlashAttribute("error", "As senhas informadas não correspondem.");
                            return "redirect:/users/edit/" + id;
                        }
                        user.setPassword(passwordEncoder.encode(user.getPassword()));
                    }

                    userGateway.save(user);
                    redirectAttributes.addFlashAttribute("success", "Usuário atualizado com sucesso!");
                    return "redirect:/users";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "Usuário não encontrado!");
                    return "redirect:/users";
                });
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        if (userGateway.findById(id).isPresent()) {
            userGateway.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Usuário excluído com sucesso!");
        } else {
            redirectAttributes.addFlashAttribute("error", "Usuário não encontrado!");
        }
        return "redirect:/users";
    }

    private void addFormAttributes(Model model) {
        model.addAttribute("roles", roleGateway.findAll());
        model.addAttribute("persons", personGateway.findAll());
    }

    private void applyRelations(User user, List<Integer> roleIds, Integer personId) {
        if (roleIds != null && !roleIds.isEmpty()) {
            List<Role> roles = roleIds.stream()
                    .map(roleGateway::findById)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
            user.setRoles(roles);
        }

        Person person = personId == null ? null : personGateway.findById(personId).orElse(null);
        user.setPerson(person);
    }
}
