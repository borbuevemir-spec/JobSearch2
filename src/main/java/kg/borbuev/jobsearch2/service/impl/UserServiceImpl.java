package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.UserDao;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.exception.EmailUniquenessException;
import kg.borbuev.jobsearch2.exception.PhoneNumberUniquenessException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final PasswordEncoder encoder;
    private final UserDao userDao;

    @Override
    public List<UserDto> getUsersList() {
        return userDao.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserDto register(UserDto userDto) {

        if (existsByEmail(userDto.getEmail())) {
            throw new EmailUniquenessException();
        }

        if (!userDao.findByPhoneNumber(userDto.getPhone()).isEmpty()) {
            throw new PhoneNumberUniquenessException();
        }

        User user = new User();

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setPassword(encoder.encode(userDto.getPassword()));
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhone());
        user.setAccountType(userDto.getAccountType());
        user.setAvatar(userDto.getAvatarUrl());
        user.setIsEnabled(Boolean.TRUE);
        user.setAge(userDto.getAge());

        switch (userDto.getAccountType()) {
            case EMPLOYER -> user.setRoleId(3L);
            case ADMIN -> user.setRoleId(1L);
            default -> user.setRoleId(2L);
        }

        userDao.save(user);
        return mapToDto(user);
    }

    @Override
    public UserDto editUser(Long id, UserDto userDto) {
        User user = userDao.findById(id).orElseThrow(UserNotFoundException::new);

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhoneNumber(userDto.getPhone());
        user.setAccountType(userDto.getAccountType());
        user.setAvatar(userDto.getAvatarUrl());
        user.setAge(userDto.getAge());

        userDao.update(user);
        return mapToDto(user);
    }

    @Override
    public void deleteUser(Long id) {
        userDao.findById(id).orElseThrow(UserNotFoundException::new);
        userDao.deleteById(id);
    }

    @Override
    public UserDto getById(Long id) {
        User user = userDao.findById(id).orElseThrow(UserNotFoundException::new);
        return mapToDto(user);
    }

    @Override
    public List<UserDto> getByName(String name) {
        return userDao.findByName(name).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public List<UserDto> getByPhoneNumber(String phoneNumber) {
        if (phoneNumber != null) {

            if (phoneNumber.startsWith(" ")) {
                phoneNumber = "+" + phoneNumber.trim();
            }

            phoneNumber = phoneNumber.replaceAll("[\\s\\-()]", "");
        }

        return userDao.findByPhoneNumber(phoneNumber).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserDto getByEmail(String email) {
        User user = userDao.findByEmail(email).orElseThrow(UserNotFoundException::new);
        return mapToDto(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userDao.findByEmail(email).isPresent();
    }

    @Override
    public void uploadAvatar(Long id, MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("file: Uploaded file cannot be empty");
        }

        User user = userDao.findById(id).orElseThrow(UserNotFoundException::new);

        try {
            String uploadDir = "uploads/avatars/";
            Path uploadPath = Paths.get(uploadDir);

            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String uniqueFilename = UUID.randomUUID() + fileExtension;

            Path filePath = uploadPath.resolve(uniqueFilename);

            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            String avatarUrl = "/uploads/avatars/" + uniqueFilename;
            user.setAvatar(avatarUrl);

            userDao.update(user);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload avatar file on the server. Reason: " + e.getMessage());
        }
    }

    private UserDto mapToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .password(user.getPassword())
                .email(user.getEmail())
                .phone(user.getPhoneNumber())
                .accountType(user.getAccountType())
                .avatarUrl(user.getAvatar())
                .age(user.getAge())
                .build();
    }
}