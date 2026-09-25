package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

}