package kg.borbuev.jobsearch2.dto;

import jakarta.validation.constraints.*;
import kg.borbuev.jobsearch2.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.URL;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Surname is required")
    private String surname;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 24, message = "Password length must be between 8 and 24")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).{8,24}$",
            message = "Password should contain at least one uppercase letter and one number")
    private String password;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email address format")
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^\\+?\\d{1,4}?[-.\\s]?\\(?\\d{1,3}?\\)?[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,4}[-.\\s]?\\d{1,9}$",
            message = "Invalid phone number format")
    private String phone;

    @NotNull(message = "Account type is required")
    private AccountType accountType;

    @URL(message = "Avatar URL must be a valid web link")
    private String avatarUrl;

    @NotNull(message = "Age is required")
    @Min(value = 14, message = "Age must be at least 14")
    @Max(value = 100, message = "Age must be less than 100")
    private Integer age;
}