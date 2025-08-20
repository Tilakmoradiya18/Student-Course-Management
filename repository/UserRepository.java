package student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import student_management.User;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
}
