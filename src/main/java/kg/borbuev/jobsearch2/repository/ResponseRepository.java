package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.model.RespondedApplicant;
import kg.borbuev.jobsearch2.model.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResponseRepository extends JpaRepository<RespondedApplicant, Long> {

    List<RespondedApplicant> findByVacancy(Vacancy vacancy);

    boolean existsByVacancyIdAndResumeId(Long vacancyId, Long resumeId);

    List<RespondedApplicant> findByVacancyId(Long vacancyId);

}