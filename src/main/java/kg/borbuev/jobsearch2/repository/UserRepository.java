package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByName(String name);

    List<User> findByPhoneNumber(String phoneNumber);

    @SuppressWarnings("SqlResolve")
    @Query(value = """
        SELECT u.* FROM users u
        JOIN resumes r ON u.id = r.applicant_id
        JOIN responded_applicants ra ON r.id = ra.resume_id
        WHERE ra.vacancy_id = :vacancyId
        """, nativeQuery = true)
    List<User> findApplicantsByVacancyId(@Param("vacancyId") Long vacancyId);

   Page<User> findByAccountType(AccountType accountType, Pageable pageable);

   Optional<User> findByResetPasswordToken(String token);

}