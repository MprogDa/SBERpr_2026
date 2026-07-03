package unit5;

import unit5.entity.Book;
import unit5.entity.User;
import unit5.repository.BookRepository;
import unit5.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataLoader.class);

    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public DataLoader(UserRepository userRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {

        User user1 = new User("Иван", "ivan@example.com");
        userRepository.save(user1);

        Book book1 = new Book("Война и мир", "Л. Толстой");
        book1.setUser(user1);
        bookRepository.save(book1);

        Book book2 = new Book("Анна Каренина", "Л. Толстой");
        book2.setUser(user1);
        bookRepository.save(book2);

        User user2 = new User("Мария", "maria@example.com");
        userRepository.save(user2);

        Book book3 = new Book("Мастер и Маргарита", "М. Булгаков");
        book3.setUser(user2);
        bookRepository.save(book3);

        User user3 = new User("Иван2", "ivan@example.com");
        userRepository.save(user1);


        log.info("Данные успешно загружены в базу");
    }
}