package kg.borbuev.jobsearch2.model;

import jakarta.persistence.*;
import kg.borbuev.jobsearch2.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 100)
    private String surname;

    private Integer age;

    @Column(nullable = false, length = 100)
    private String email;

    @Column(nullable = false, length = 256)
    private String password;

    @Column(name = "phone_number", length = 50)
    private String phoneNumber;

    private String avatar;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", nullable = false, length = 50)
    private AccountType accountType;

    @Column(name = "is_enabled")
    private Boolean isEnabled;

    @Column(name = "role_id")
    private Long roleId;
}