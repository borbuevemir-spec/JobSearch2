package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.RespondedApplicant;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ResponseDao {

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
}