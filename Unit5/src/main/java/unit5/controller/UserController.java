package unit5.controller;

import unit5.entity.User;
import unit5.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }

    @GetMapping("/users/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        return "user_form";
    }

    @PostMapping("/users")
    public String saveUser(User user, Model model) {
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
    public String listBooks(@PathVariable(name = "id") Long id, Model model) {
        User user = userRepository.findById(id).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("books", user.getBooks());
        return "books";
    }
}