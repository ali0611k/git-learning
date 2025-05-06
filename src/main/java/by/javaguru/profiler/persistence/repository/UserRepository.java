package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
