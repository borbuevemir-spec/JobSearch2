package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.model.Vacancy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy, Long> {

    Page<Vacancy> findByIsActiveTrue(Pageable pageable);

    Page<Vacancy> findByAuthor(User author, Pageable pageable);

    Page<Vacancy> findByCategory(Category category, Pageable pageable);

    @SuppressWarnings("SqlResolve")
    @Query(value = """
        SELECT v.* FROM vacancies v\s
        JOIN responded_applicants ra ON v.id = ra.vacancy_id\s
        JOIN resumes r ON ra.resume_id = r.id\s
        WHERE r.applicant_id = :userId
       \s""",
            countQuery = """
        SELECT count(*) FROM vacancies v\s
        JOIN responded_applicants ra ON v.id = ra.vacancy_id\s
        JOIN resumes r ON ra.resume_id = r.id\s
        WHERE r.applicant_id = :userId
       \s""",
            nativeQuery = true)
    Page<Vacancy> findRespondedByUserId(@Param("userId") Long userId, Pageable pageable);

    @SuppressWarnings("SqlResolve")
    @Query(value = """
        SELECT v.* FROM vacancies v\s
        LEFT JOIN responded_applicants ra ON v.id = ra.vacancy_id\s
        WHERE v.is_active = true\s
        GROUP BY v.id\s
        ORDER BY COUNT(ra.resume_id) DESC
       \s""",
            countQuery = """
        SELECT COUNT(*) FROM vacancies v\s
        WHERE v.is_active = true
       \s""",
            nativeQuery = true)
    Page<Vacancy> findByIsActiveTrueOrderByResponsesCountDesc(Pageable pageable);

    @Query("SELECT v FROM Vacancy v WHERE v.isActive = true " +
            "AND (LOWER(v.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(v.description) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Vacancy> searchGlobal(@Param("search") String search, Pageable pageable);

    @Query("SELECT v FROM Vacancy v WHERE v.isActive = true " +
            "AND v.category.id = :catId AND (LOWER(v.title) " +
            "LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(v.description) " +
            "LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Vacancy> searchByCategory(@Param("search") String search, @Param("catId") Long catId, Pageable pageable);

}