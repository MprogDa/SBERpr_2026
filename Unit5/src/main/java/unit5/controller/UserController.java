package unit5.controller;

import unit5.entity.User;
import unit5.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String home() {
        return "redirect:/users";
    }

    @GetMapping("/users")
    public String listUsers(Authentication authentication, Model model) {
        boolean isAdmin = authentication.getAuthorities().toString().contains("ROLE_ADMIN");

        if (isAdmin) {
            model.addAttribute("users", userRepository.findAll());
        } else {
            User currentUser = userRepository.findByName(authentication.getName()).orElseThrow();
            model.addAttribute("users", List.of(currentUser));
        }

        model.addAttribute("isAdmin", isAdmin);
        return "users";
    }

    @GetMapping("/users/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        return "user_form";
    }

    @PostMapping("/users")
    public String saveUser(User user, Model model) {
        if (user.getPassword() == null || user.getPassword().isEmpty()) {
            if (user.getId() != null) {
                User existingUser = userRepository.findById(user.getId()).orElseThrow();
                user.setPassword(existingUser.getPassword());
            } else {
                user.setPassword(passwordEncoder.encode("12345"));
            }
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }

        userRepository.save(user);
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/users/{id}/edit")
    public String editUserForm(@PathVariable(name = "id") Long id, Model model) {
        User user = userRepository.findById(id).orElseThrow();
        model.addAttribute("user", user);
        return "user_form";
    }

    @GetMapping("/users/{id}/delete")
    public String deleteUser(@PathVariable(name = "id") Long id, Model model) {
        userRepository.deleteById(id);
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/users/{id}/books")
    public String listBooks(@PathVariable(name = "id") Long id, Authentication authentication, Model model) {
        boolean isAdmin = authentication.getAuthorities().toString().contains("ROLE_ADMIN");

        if (!isAdmin) {
            User currentUser = userRepository.findByName(authentication.getName()).orElseThrow();
            if (!currentUser.getId().equals(id)) {
                model.addAttribute("users", List.of(currentUser));
                model.addAttribute("isAdmin", false);
                return "users";
            }
        }

        User user = userRepository.findById(id).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("books", user.getBooks());
        return "books";
    }
}