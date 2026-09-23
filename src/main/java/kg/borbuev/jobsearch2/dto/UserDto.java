package kg.borbuev.jobsearch2.dto;

import jakarta.validation.constraints.*;
import kg.borbuev.jobsearch2.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "{user.name.required}")
    private String name;

    @NotBlank(message = "{user.surname.required}")
    private String surname;

    @NotBlank(message = "{user.password.required}")
    @Size(min = 8, max = 24, message = "{user.password.size}")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,24}$", message = "{user.password.pattern}")
    private String password;

    @NotBlank(message = "{user.email.required}")
    @Email(message = "{user.email.invalid}")
    private String email;

    @NotBlank(message = "{user.phone.required}")
    @Pattern(regexp = "^\\+?\\d{1,4}?[-.\\s]?\\(?\\d{1,3}?\\)?[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,9}$", message = "{user.phone.invalid}")
    private String phone;

    @NotNull(message = "{user.account_type.required}")
    private AccountType accountType;

    private String avatarUrl;

    @NotNull(message = "{user.age.required}")
    @Min(value = 14, message = "{user.age.min}")
    @Max(value = 100, message = "{user.age.max}")
    private Integer age;
}