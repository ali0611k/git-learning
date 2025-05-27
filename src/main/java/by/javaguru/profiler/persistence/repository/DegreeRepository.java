package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Degree;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface DegreeRepository extends JpaRepository<Degree, Long> {
    List<Degree> findAllByOrderByName();
    Optional<Degree> findByName(String name);
}
