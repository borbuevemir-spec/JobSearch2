package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.model.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy, Long> {

    List<Vacancy> findByIsActiveTrue();

    List<Vacancy> findByAuthor(User author);

    List<Vacancy> findByCategory(Category category);

    @SuppressWarnings("SqlResolve")
    @Query(value = """
        SELECT v.* FROM vacancies v 
        JOIN responded_applicants ra ON v.id = ra.vacancy_id 
        JOIN resumes r ON ra.resume_id = r.id 
        WHERE r.applicant_id = :userId
        """, nativeQuery = true)
    List<Vacancy> findRespondedByUserId(@Param("userId") Long userId);

}