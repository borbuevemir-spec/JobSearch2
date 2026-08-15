package kg.borbuev.jobsearch2.dto;

import lombok.Data;

@Data
public class UserDto {
    private Long id;
    private String name;
    private String surname;
    private String password;
    private String email;
    private String phone;
    private String role;
    private String avatarUrl;
}