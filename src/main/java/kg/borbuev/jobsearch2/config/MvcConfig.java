package kg.borbuev.jobsearch2.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.repository.UserRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.AbstractLocaleResolver;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;

import java.io.File;
import java.time.Duration;
import java.util.Locale;
import java.util.Objects;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    private final UserRepository userRepository;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String uploadDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadDir);
    }

    public MvcConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Bean
    public LocaleResolver localeResolver() {
        return new AbstractLocaleResolver() {
            private final CookieLocaleResolver cookieResolver = new CookieLocaleResolver("lang_fallback");

            {
                cookieResolver.setCookieMaxAge(Duration.ofDays(30));
                cookieResolver.setDefaultLocale(new Locale("ru"));
            }

            @Override
            public @NonNull Locale resolveLocale(@NonNull HttpServletRequest request) {
                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                if (auth != null && auth.isAuthenticated() && !Objects.equals(auth.getPrincipal(), "anonymousUser")) {
                    String email = auth.getName();
                    User user = userRepository.findByEmail(email).orElse(null);
                    if (user != null && user.getLanguage() != null) {
                        return new Locale(user.getLanguage());
                    }
                }

                return cookieResolver.resolveLocale(request);
            }

            @Override
            public void setLocale(@NonNull HttpServletRequest request, HttpServletResponse response, Locale locale) {
                if (locale == null) return;

                Authentication auth = SecurityContextHolder.getContext().getAuthentication();
                if (auth != null && auth.isAuthenticated() && !Objects.equals(auth.getPrincipal(), "anonymousUser")) {
                    String email = auth.getName();
                    User user = userRepository.findByEmail(email).orElse(null);
                    if (user != null) {
                        user.setLanguage(locale.getLanguage());
                        userRepository.save(user);
                    }
                }

                cookieResolver.setLocale(request, response, locale);
            }
        };
    }
}