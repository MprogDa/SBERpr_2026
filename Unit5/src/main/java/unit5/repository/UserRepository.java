package unit5.repository;


import unit5.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Поиск по email
    Optional<User> findByEmail(String email);

    // Поиск по части имени
    List<User> findByNameContainingIgnoreCase(String namePart);
}