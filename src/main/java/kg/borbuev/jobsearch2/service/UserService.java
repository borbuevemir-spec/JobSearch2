package kg.borbuev.jobsearch2.service;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.model.User;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.multipart.MultipartFile;

import java.io.UnsupportedEncodingException;
import java.util.List;

public interface UserService {

    UserDto register(UserDto userDto);

    UserDto editUser(Long id, UserDto userDto);

    void deleteUser(Long id);

    List<UserDto> getUsersList();

    UserDto getById(Long id);

    List<UserDto> getByName(String name);

    List<UserDto> getByPhoneNumber(String phoneNumber);

    UserDto getByEmail(String email);

    boolean existsByEmail(String email);

    void uploadAvatar(Long id, MultipartFile file);

    Page<UserDto> getCompaniesList(int page, int size);

    void updateResetPasswordToken(String token, String email);

    User getByResetPasswordToken(String token);

    void updatePassword(User user, String newPassword);

    void makeResetPasswordLink(HttpServletRequest request)
            throws UsernameNotFoundException, MessagingException, UnsupportedEncodingException;

}