package unit5.controller;

import unit5.entity.Book;
import unit5.entity.User;
import unit5.repository.BookRepository;
import unit5.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users/{userId}/books/new")
    public String newBookForm(@PathVariable(name = "userId") Long userId, Model model) {
        User user = userRepository.findById(userId).orElseThrow();
        Book book = new Book();
        book.setUser(user);
        model.addAttribute("book", book);
        return "book_form";
    }

    @PostMapping("/users/{userId}/books")
    public String saveBook(@PathVariable(name = "userId") Long userId, Book book, Model model) {
        User user = userRepository.findById(userId).orElseThrow();
        book.setUser(user);
        bookRepository.save(book);
        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(userId));
        return "books";
    }

    @GetMapping("/users/{userId}/books/{bookId}/edit")
    public String editBookForm(@PathVariable(name = "userId") Long userId, @PathVariable(name = "bookId") Long bookId, Model model) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        model.addAttribute("book", book);
        return "book_form";
    }

    @PostMapping("/users/{userId}/books/{bookId}")
    public String updateBook(@PathVariable(name = "userId") Long userId, @PathVariable(name = "bookId") Long bookId, Book book, Model model) {
        book.setId(bookId);
        bookRepository.save(book);
        User user = userRepository.findById(userId).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(userId));
        return "books";
    }

    @GetMapping("/users/{userId}/books/{bookId}/delete")
    public String deleteBook(@PathVariable(name = "userId") Long userId, @PathVariable(name = "bookId") Long bookId, Model model) {
        bookRepository.deleteById(bookId);
        User user = userRepository.findById(userId).orElseThrow();
        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findByUserId(userId));
        return "books";
    }
}