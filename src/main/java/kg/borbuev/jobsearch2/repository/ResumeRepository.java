package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.Category;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    Page<Resume> findByApplicant(User applicant, Pageable pageable);

    Page<Resume> findByCategory(Category category, Pageable pageable);

    List<Resume> findByApplicantIdAndIsActiveTrue(Long applicantId);

    @Query("SELECT r FROM Resume r WHERE r.isActive = true " +
            "AND (LOWER(r.title) LIKE LOWER(CONCAT('%', :search, '%')) " +
            "OR LOWER(r.description) LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Resume> searchGlobal(@Param("search") String search, Pageable pageable);

    @Query("SELECT r FROM Resume r WHERE r.isActive = true " +
            "AND r.category.id = :categoryId AND (LOWER(r.title) " +
            "LIKE LOWER(CONCAT('%', :search, '%')) OR LOWER(r.description) " +
            "LIKE LOWER(CONCAT('%', :search, '%')))")
    Page<Resume> searchByCategory(@Param("search") String search, @Param("categoryId") Long categoryId, Pageable pageable);

    Page<Resume> findByIsActiveTrue(Pageable pageable);

}