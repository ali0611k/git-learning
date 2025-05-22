package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {


    @Query("SELECT (count(me)=?2) FROM Course me where me.id IN (?1)")
    Boolean existsAllByIds(List<Integer> coursesIds, Integer size);
}
