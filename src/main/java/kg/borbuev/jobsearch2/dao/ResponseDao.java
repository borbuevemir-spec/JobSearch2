package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.RespondedApplicant;
import lombok.RequiredArgsConstructor;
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
public class ResponseDao {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public void save(RespondedApplicant respondedApplicant) {
        String sql = "INSERT INTO responded_applicants (resume_id, vacancy_id, confirmation) " +
                "VALUES (:resume_id, :vacancy_id, :confirmation);";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("resume_id", respondedApplicant.getResumeId())
                .addValue("vacancy_id", respondedApplicant.getVacancyId())
                .addValue("confirmation", respondedApplicant.getConfirmation() != null ? respondedApplicant.getConfirmation() : true);

        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        if (keyHolder.getKey() != null) {
            respondedApplicant.setId(keyHolder.getKey().longValue());
        }
    }

    public Optional<RespondedApplicant> findById(Long id) {
        String sql = "SELECT * FROM responded_applicants WHERE id = ?;";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(RespondedApplicant.class), id)
                )
        );
    }

    public List<RespondedApplicant> findByVacancyId(Long vacancyId) {
        String sql = "SELECT * FROM responded_applicants WHERE vacancy_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(RespondedApplicant.class), vacancyId);
    }

    public void deleteById(Long id) {
        String sql = "DELETE FROM responded_applicants WHERE id = ?;";
        jdbcTemplate.update(sql, id);
    }
}