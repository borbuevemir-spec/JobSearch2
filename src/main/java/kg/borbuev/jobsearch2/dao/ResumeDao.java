package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.Resume;
import lombok.*;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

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
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), id)
                )
        );
    }

    public List<Resume> findByCategory(Long categoryId) {
        String sql = "select * from resumes where category_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), categoryId);
    }

    public List<Resume> findByApplicant(Long applicantId) {
        String sql = "select * from resumes where applicant_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Resume.class), applicantId);
    }

    public void save(Resume resume) {
        String sql = "insert into resumes (category_id, applicant_id, title, description, city, salary_from, salary_to, is_active, experience, created_date, updated_time) " +
                "values (:category_id, :applicant_id, :title, :description, :city, :salary_from, :salary_to, :is_active, :experience, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("category_id", resume.getCategoryId())
                .addValue("applicant_id", resume.getApplicantId())
                .addValue("title", resume.getTitle())
                .addValue("description", resume.getDescription())
                .addValue("city", resume.getCity())
                .addValue("salary_from", resume.getSalaryFrom())
                .addValue("salary_to", resume.getSalaryTo())
                .addValue("is_active", true)
                .addValue("experience", resume.getExperience());

        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        if (keyHolder.getKey() != null) {
            resume.setId(keyHolder.getKey().longValue());
        }
    }

    public void update(Resume resume) {
        String sql = "update resumes set title = ?, description = ?, city = ?, salary_from = ?, salary_to = ?, experience = ?, updated_time = CURRENT_TIMESTAMP " +
                "where id = ?;";
        jdbcTemplate.update(sql, resume.getTitle(), resume.getDescription(), resume.getCity(),
                resume.getSalaryFrom(), resume.getSalaryTo(), resume.getExperience(), resume.getId());
    }

    public void deleteById(Long id) {
        String sql = "delete from resumes where id = ?;";
        jdbcTemplate.update(sql, id);
    }
}