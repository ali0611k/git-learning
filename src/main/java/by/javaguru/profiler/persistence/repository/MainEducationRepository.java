package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.MainEducation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MainEducationRepository extends JpaRepository<MainEducation, Long> {

    @Query("SELECT (count(me)=?2) FROM MainEducation me where me.id IN (?1)")
    Boolean existsAllByIds(List<Integer> mainEducationIds, Integer size);


}
