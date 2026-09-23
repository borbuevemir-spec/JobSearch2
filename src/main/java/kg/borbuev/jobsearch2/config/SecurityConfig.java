package kg.borbuev.jobsearch2.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
        http
                .sessionManagement(session -> session.sessionCreationPolicy
                        (SessionCreationPolicy.IF_REQUIRED))
                .formLogin(form -> form
                        .loginPage("/auth/login")
                        .loginProcessingUrl("/auth/login")
                        .defaultSuccessUrl("/profile", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutUrl("/auth/logout")
                        .logoutSuccessUrl("/")
                        .permitAll()
                )
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/", "/index", "/error").permitAll()
                        .requestMatchers("/vacancies/list", "/vacancies/{id}").permitAll()
                        .requestMatchers("/auth/register", "/auth/login").permitAll()
                        .requestMatchers("/css/**", "/js/**", "/errors/**").permitAll()
                        .requestMatchers("/api/users/register", "/api/users/exists").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/vacancies/**").permitAll()
                        .requestMatchers("/profile", "/profile/edit").authenticated()
                        .requestMatchers("/api/responses/**").authenticated()
                        .requestMatchers("/api/users/**").authenticated()
                        .requestMatchers("/vacancies/create", "/vacancies/*/edit", "/vacancies/*/refresh").hasRole("EMPLOYER")
                        .requestMatchers("/resumes/list").hasAnyRole("EMPLOYER", "ADMIN")
                        .requestMatchers("/resumes/create", "/resumes/*/edit", "/resumes/*/refresh").hasRole("APPLICANT")
                        .requestMatchers(HttpMethod.GET, "/api/users/**").hasRole("ADMIN")
                        .requestMatchers("/api/resumes/**").hasAnyRole("APPLICANT", "EMPLOYER", "ADMIN")
                        .requestMatchers("/api/vacancies/**").hasRole("EMPLOYER")
                        .requestMatchers("/api/responses/vacancy/**").hasRole("EMPLOYER")
                        .requestMatchers("/companies/list", "/companies/{id}").authenticated()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}