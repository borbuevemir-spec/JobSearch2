package kg.borbuev.jobsearch2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.security.autoconfigure.SecurityAutoConfiguration;
import org.springframework.boot.security.autoconfigure.UserDetailsServiceAutoConfiguration;

@SpringBootApplication
public class JobSearch2Application {

    public static void main(String[] args) {
        SpringApplication.run(JobSearch2Application.class, args);
    }

}