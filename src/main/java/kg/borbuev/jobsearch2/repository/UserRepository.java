package kg.borbuev.jobsearch2.repository;

import kg.borbuev.jobsearch2.enums.AccountType;
import kg.borbuev.jobsearch2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByName(String name);

    List<User> findByPhoneNumber(String phoneNumber);

    Page<User> findByAccountType(AccountType accountType, Pageable pageable);

    Optional<User> findByResetPasswordToken(String token);

}