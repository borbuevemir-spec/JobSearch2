package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Page<Resume> findByApplicant(User applicant, Pageable pageable);

    Page<Resume> findByCategory(Category category, Pageable pageable);

}