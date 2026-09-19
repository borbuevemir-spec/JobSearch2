package kg.borbuev.jobsearch2.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final DataSource dataSource;
    private final PasswordEncoder encoder;

    @Autowired
    public void configureGlobal(AuthenticationManagerBuilder auth) {
        String userAdapter = "select email as username, password, is_enabled as enabled from users " +
                "where email = ?;";
        String roleAdapter = "select u.email as username, CONCAT('ROLE_', r.role) as role from users u " +
                "inner join roles r on u.role_id = r.id " +
                "where u.email = ?;";
        auth.jdbcAuthentication()
                .dataSource(dataSource)
                .passwordEncoder(encoder)
                .usersByUsernameQuery(userAdapter)
                .authoritiesByUsernameQuery(roleAdapter);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.
                sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                .httpBasic(Customizer.withDefaults())
                .formLogin(AbstractHttpConfigurer::disable)
                .logout(AbstractHttpConfigurer::disable)
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/").permitAll()
                        .requestMatchers("/profile").authenticated()
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/index").permitAll()
                        .requestMatchers("/api/users/register").permitAll()
                        .requestMatchers("/api/users/exists").permitAll()
                        .requestMatchers("/profile").authenticated()
                        .requestMatchers("/profile/edit").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies/active").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies/category/{id}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies/{id}").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/users").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/users/search-by-name").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/users/search-by-phone").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/users/search-by-email").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST, "/api/resumes").hasRole("APPLICANT")
                        .requestMatchers(HttpMethod.PUT, "/api/resumes/{id}").hasRole("APPLICANT")
                        .requestMatchers(HttpMethod.DELETE, "/api/resumes/{id}").hasRole("APPLICANT")
                        .requestMatchers(HttpMethod.POST, "/api/responses").hasRole("APPLICANT")
                        .requestMatchers(HttpMethod.POST, "/api/vacancies").hasRole("EMPLOYER")
                        .requestMatchers(HttpMethod.PUT, "/api/vacancies/{id}").hasRole("EMPLOYER")
                        .requestMatchers(HttpMethod.DELETE, "/api/vacancies/{id}").hasRole("EMPLOYER")
                        .requestMatchers(HttpMethod.GET, "/api/resumes/**").hasAnyRole("EMPLOYER", "ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/responses/vacancy/**").hasRole("EMPLOYER")
                        .requestMatchers(HttpMethod.PUT, "/api/users/{id}").authenticated()
                        .requestMatchers(HttpMethod.POST, "/api/users/{id}/avatar").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/users/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies/responded/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/responses/user/{id}").authenticated()
                        .requestMatchers(HttpMethod.GET, "/api/responses/{id}").authenticated()
                        .requestMatchers(HttpMethod.DELETE, "/api/responses/{id}").authenticated()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}