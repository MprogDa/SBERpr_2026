package unit5.repository;

import unit5.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Поиск книг по ID пользователя
    List<Book> findByUserId(Long userId);

    // Поиск по автору
    List<Book> findByAuthor(String author);

    // Поиск по части названия
    List<Book> findByTitleContaining(String titlePart);
}