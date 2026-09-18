package kg.borbuev.jobsearch2.dao;

import kg.borbuev.jobsearch2.model.User;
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
public class UserDao {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public List<User> findAll() {
        String sql = "select * from users;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class));
    }

    public Optional<User> findById(Long id) {
        String sql = "select * from users where id = ?;";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), id)
                )
        );
    }

    public Optional<User> findByEmail(String email) {
        String sql = "select * from users where email = ?;";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), email)
                )
        );
    }

    public List<User> findByName(String name) {
        String sql = "select * from users where name = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), name);
    }

    public List<User> findByPhoneNumber(String phoneNumber) {
        String sql = "select * from users where phone_number = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), phoneNumber);
    }

    public List<User> findApplicantsByVacancyId(Long vacancyId) {
        String sql = "SELECT u.* FROM users u " +
                "JOIN resumes r ON u.id = r.applicant_id " +
                "JOIN responded_applicants ra ON r.id = ra.resume_id " +
                "WHERE ra.vacancy_id = ?;";
        return jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(User.class), vacancyId);
    }

    public void save(User user) {
        String sql = "insert into users " +
                "(name, surname, age, email, password, phone_number, avatar, account_type, is_enabled, role_id) " +
                "values (:name, :surname, :age, :email, :password, :phone_number, :avatar, :account_type, :is_enabled, :role_id);";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("name", user.getName())
                .addValue("surname", user.getSurname())
                .addValue("age", user.getAge())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword())
                .addValue("phone_number", user.getPhoneNumber())
                .addValue("avatar", user.getAvatar())
                .addValue("account_type", user.getAccountType() != null ? user.getAccountType().name() : null)
                .addValue("is_enabled", user.getIsEnabled())
                .addValue("role_id", user.getRoleId());

        namedParameterJdbcTemplate.update(sql, params, keyHolder);

        if (keyHolder.getKey() != null) {
            user.setId(keyHolder.getKey().longValue());
        }
    }

    public void update(User user) {
        String sql = "update users set name = :name, surname = :surname, age = :age, " +
                "email = :email, password = :password, phone_number = :phone_number, " +
                "avatar = :avatar, account_type = :account_type where id = :id;";

        namedParameterJdbcTemplate.update(sql, new MapSqlParameterSource()
                .addValue("id", user.getId())
                .addValue("name", user.getName())
                .addValue("surname", user.getSurname())
                .addValue("age", user.getAge())
                .addValue("email", user.getEmail())
                .addValue("password", user.getPassword())
                .addValue("phone_number", user.getPhoneNumber())
                .addValue("avatar", user.getAvatar())
                .addValue("account_type", user.getAccountType() != null ? user.getAccountType().name() : null)
        );
    }

    public void deleteById(Long id) {
        String deleteEmployerMessagesSql = "DELETE FROM messages WHERE responded_applicant_id IN " +
                "(SELECT id FROM responded_applicants WHERE vacancy_id IN " +
                "(SELECT id FROM vacancies WHERE author_id = ?));";
        jdbcTemplate.update(deleteEmployerMessagesSql, id);

        String deleteEmployerResponsesSql = "DELETE FROM responded_applicants WHERE vacancy_id IN " +
                "(SELECT id FROM vacancies WHERE author_id = ?);";
        jdbcTemplate.update(deleteEmployerResponsesSql, id);

        String deleteVacanciesSql = "DELETE FROM vacancies WHERE author_id = ?;";
        jdbcTemplate.update(deleteVacanciesSql, id);

        String deleteApplicantMessagesSql = "DELETE FROM messages WHERE responded_applicant_id IN " +
                "(SELECT id FROM responded_applicants WHERE resume_id IN " +
                "(SELECT id FROM resumes WHERE applicant_id = ?));";
        jdbcTemplate.update(deleteApplicantMessagesSql, id);

        String deleteApplicantResponsesSql = "DELETE FROM responded_applicants WHERE resume_id IN " +
                "(SELECT id FROM resumes WHERE applicant_id = ?);";
        jdbcTemplate.update(deleteApplicantResponsesSql, id);

        String deleteExpSql = "DELETE FROM work_experience_infos WHERE resume_id IN (SELECT id FROM resumes WHERE applicant_id = ?);";
        jdbcTemplate.update(deleteExpSql, id);

        String deleteEduSql = "DELETE FROM education_infos WHERE resume_id IN (SELECT id FROM resumes WHERE applicant_id = ?);";
        jdbcTemplate.update(deleteEduSql, id);

        String deleteContactsSql = "DELETE FROM contact_infos WHERE resume_id IN (SELECT id FROM resumes WHERE applicant_id = ?);";
        jdbcTemplate.update(deleteContactsSql, id);

        String deleteResumesSql = "DELETE FROM resumes WHERE applicant_id = ?;";
        jdbcTemplate.update(deleteResumesSql, id);

        String deleteUserSql = "DELETE FROM users WHERE id = ?;";
        jdbcTemplate.update(deleteUserSql, id);
    }
}