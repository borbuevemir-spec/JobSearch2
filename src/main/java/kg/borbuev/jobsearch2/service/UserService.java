package kg.borbuev.jobsearch2.service;

import kg.borbuev.jobsearch2.dto.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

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

}