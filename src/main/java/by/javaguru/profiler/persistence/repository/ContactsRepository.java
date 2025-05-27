package by.javaguru.profiler.persistence.repository;

import by.javaguru.profiler.persistence.model.Contacts;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ContactsRepository extends JpaRepository<Contacts, Long> {


}