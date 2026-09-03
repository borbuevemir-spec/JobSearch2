package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.EducationInfo;
import kg.borbuev.jobsearch2.model.Resume;
import kg.borbuev.jobsearch2.model.WorkExperienceInfo;
import lombok.*;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ResumeDao {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public List<Resume> findAll() {
        String sql = "select * from resumes;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class));
    }

    public Optional<Resume> findById(Long id) {
        String sql = "select * from resumes where id = ?;";

        Resume resume = DataAccessUtils.singleResult(
                jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), id)
        );

        if (resume == null) {
            return Optional.empty();
        }

        String expSql = "select * from work_experience_infos where resume_id = ?;";
        List<WorkExperienceInfo> experiences =
                jdbcTemplate.query(expSql, new BeanPropertyRowMapper<>(WorkExperienceInfo.class), id);
        resume.setExperiences(experiences);

        String eduSql = "select * from education_infos where resume_id = ?;";
        List<EducationInfo> educations =
                jdbcTemplate.query(eduSql, new BeanPropertyRowMapper<>(EducationInfo.class), id);
        resume.setEducations(educations);

        return Optional.of(resume);
    }

    public List<Resume> findByCategory(Long categoryId) {
        String sql = "select * from resumes where category_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), categoryId);
    }

    public List<Resume> findByApplicant(Long applicantId) {
        String sql = "select * from resumes where applicant_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), applicantId);
    }

    @Transactional
    public void save(Resume resume) {
        String sql = "insert into resumes " +
                "(category_id, applicant_id, title, description, city, " +
                "salary_from, salary_to, is_active, created_date, updated_time) " +
                "values (:category_id, :applicant_id, :title, :description, :city, " +
                ":salary_from, :salary_to, :is_active, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("category_id", resume.getCategoryId())
                .addValue("applicant_id", resume.getApplicantId())
                .addValue("title", resume.getTitle())
                .addValue("description", resume.getDescription())
                .addValue("city", resume.getCity())
                .addValue("salary_from", resume.getSalaryFrom())
                .addValue("salary_to", resume.getSalaryTo())
                .addValue("is_active", true);

        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        Long generatedId = null;
        if (keyHolder.getKey() != null) {
            generatedId = keyHolder.getKey().longValue();
            resume.setId(generatedId);
        }

        if (generatedId != null) {

            if (resume.getExperiences() != null && !resume.getExperiences().isEmpty()) {
                String insertExpSql = "insert into work_experience_infos " +
                        "(resume_id, years, company_name, position, responsibilities) " +
                        "values (?, ?, ?, ?, ?);";
                for (WorkExperienceInfo exp : resume.getExperiences()) {
                    jdbcTemplate.update(insertExpSql,
                            generatedId,
                            exp.getYears(),
                            exp.getCompanyName(),
                            exp.getPosition(),
                            exp.getResponsibilities());
                }
            }

            if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
                String insertEduSql = "insert into education_infos " +
                        "(resume_id, institution, program, degree, start_date, end_date) " +
                        "values (?, ?, ?, ?, ?, ?);";
                for (EducationInfo edu : resume.getEducations()) {
                    jdbcTemplate.update(insertEduSql,
                            generatedId,
                            edu.getInstitution(),
                            edu.getProgram(),
                            edu.getDegree(),
                            edu.getStartDate(),
                            edu.getEndDate());
                }
            }
        }
    }

    @Transactional
    public void update(Resume resume) {
        String updateResumeSql = "update resumes set title = ?, description = ?, " +
                "city = ?, salary_from = ?, salary_to = ?, updated_time = CURRENT_TIMESTAMP " +
                "where id = ?;";
        jdbcTemplate.update(updateResumeSql, resume.getTitle(), resume.getDescription(), resume.getCity(),
                resume.getSalaryFrom(), resume.getSalaryTo(), resume.getId());

        Long resumeId = resume.getId();

        String deleteExpSql = "delete from work_experience_infos where resume_id = ?;";
        jdbcTemplate.update(deleteExpSql, resumeId);

        if (resume.getExperiences() != null && !resume.getExperiences().isEmpty()) {
            String insertExpSql = "insert into work_experience_infos " +
                    "(resume_id, years, company_name, position, responsibilities) " +
                    "values (?, ?, ?, ?, ?);";
            for (WorkExperienceInfo exp : resume.getExperiences()) {
                jdbcTemplate.update(insertExpSql,
                        resumeId,
                        exp.getYears(),
                        exp.getCompanyName(),
                        exp.getPosition(),
                        exp.getResponsibilities());
            }
        }

        String deleteEduSql = "delete from education_infos where resume_id = ?;";
        jdbcTemplate.update(deleteEduSql, resumeId);

        if (resume.getEducations() != null && !resume.getEducations().isEmpty()) {
            String insertEduSql = "insert into education_infos " +
                    "(resume_id, institution, program, degree, start_date, end_date) " +
                    "values (?, ?, ?, ?, ?, ?);";
            for (EducationInfo edu : resume.getEducations()) {
                jdbcTemplate.update(insertEduSql,
                        resumeId,
                        edu.getInstitution(),
                        edu.getProgram(),
                        edu.getDegree(),
                        edu.getStartDate(),
                        edu.getEndDate());
            }
        }
    }

    @Transactional
    public void deleteById(Long id) {
        String deleteExpSql = "delete from work_experience_infos where resume_id = ?;";
        jdbcTemplate.update(deleteExpSql, id);

        String deleteEduSql = "delete from education_infos where resume_id = ?;";
        jdbcTemplate.update(deleteEduSql, id);

        String deleteResumeSql = "delete from resumes where id = ?;";
        jdbcTemplate.update(deleteResumeSql, id);
    }
}