package unit5;

import unit5.entity.Book;
import unit5.entity.User;
import unit5.repository.BookRepository;
import unit5.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserRepository userRepository, BookRepository bookRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        User userEntity = new User("user", "user@example.com");
        userEntity.setPassword(passwordEncoder.encode("user")); // Шифруем пароль "user"
        userRepository.save(userEntity);

        Book book1 = new Book("Война и мир", "Л. Толстой");
        book1.setUser(userEntity);
        bookRepository.save(book1);

        Book book2 = new Book("Анна Каренина", "Л. Толстой");
        book2.setUser(userEntity);
        bookRepository.save(book2);

        User anotherUser = new User("ivan", "ivan@example.com");
        anotherUser.setPassword(passwordEncoder.encode("12345")); // Пароль "12345"
        userRepository.save(anotherUser);

        log.info("Данные успешно загружены в базу");
    }
}