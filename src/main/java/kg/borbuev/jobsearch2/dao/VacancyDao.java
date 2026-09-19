package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.Vacancy;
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
public class VacancyDao {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public List<Vacancy> findAll() {
        String sql = "select * from vacancies;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class));
    }

    public List<Vacancy> findActive() {
        String sql = "select * from vacancies where is_active = true;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class));
    }

    public Optional<Vacancy> findById(Long id) {
        String sql = "select * from vacancies where id = ?;";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), id)
                )
        );
    }

    public List<Vacancy> findByCategory(Long categoryId) {
        String sql = "select * from vacancies where category_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), categoryId);
    }

    public List<Vacancy> findRespondedByUserId(Long userId) {
        String sql = "SELECT v.* FROM vacancies v " +
                "JOIN responded_applicants ra ON v.id = ra.vacancy_id " +
                "JOIN resumes r ON ra.resume_id = r.id " +
                "WHERE r.applicant_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), userId);
    }

    public List<Vacancy> findByAuthorId(Long authorId) {
        String sql = "select * from vacancies where author_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Vacancy.class), authorId);
    }

    public void save(Vacancy vacancy) {
        String sql = "insert into vacancies " +
                "(category_id, author_id, title, description, city, " +
                "salary_from, salary_to, exp_from, exp_to, is_active, created_time, updated_time)" +
                "values (:category_id, :author_id, :title, :description, :city, " +
                ":salary_from, :salary_to, :exp_from, :exp_to, :is_active, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("category_id", vacancy.getCategoryId())
                .addValue("author_id", vacancy.getAuthorId())
                .addValue("title", vacancy.getTitle())
                .addValue("description", vacancy.getDescription())
                .addValue("city", vacancy.getCity())
                .addValue("salary_from", vacancy.getSalaryFrom())
                .addValue("salary_to", vacancy.getSalaryTo())
                .addValue("exp_from", vacancy.getExpFrom())
                .addValue("exp_to", vacancy.getExpTo())
                .addValue("is_active", vacancy.getIsActive() != null ? vacancy.getIsActive() : true);

        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        if (keyHolder.getKeys() != null) {
            Number idNumber = (Number) keyHolder.getKeys().get("id");
            if (idNumber == null) {
                idNumber = (Number) keyHolder.getKeys().get("ID");
            }
            if (idNumber != null) {
                vacancy.setId(idNumber.longValue());
            }
        }
    }

    public void update(Vacancy vacancy) {
        String sql = "UPDATE vacancies SET category_id = ?, title = ?, description = ?, city = ?, " +
                "salary_from = ?, salary_to = ?, exp_from = ?, exp_to = ?, is_active = ?, updated_time = CURRENT_TIMESTAMP " +
                "WHERE id = ?;";
        jdbcTemplate.update(sql, vacancy.getCategoryId(), vacancy.getTitle(), vacancy.getDescription(), vacancy.getCity(),
                vacancy.getSalaryFrom(), vacancy.getSalaryTo(), vacancy.getExpFrom(), vacancy.getExpTo(), vacancy.getIsActive(), vacancy.getId());
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM vacancies WHERE id = ?;";
        jdbcTemplate.update(sql, id);
    }
}