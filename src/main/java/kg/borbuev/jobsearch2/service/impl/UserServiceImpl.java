package kg.borbuev.jobsearch2.service.impl;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.exception.EmailUniquenessException;
import kg.borbuev.jobsearch2.exception.PhoneNumberUniquenessException;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.Role;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.repository.UserRepository;
import kg.borbuev.jobsearch2.service.EmailService;
import kg.borbuev.jobsearch2.service.UserService;
import kg.borbuev.jobsearch2.util.Utility;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder encoder;
    private final UserRepository userRepository;
    private final EmailService emailService;

    @Override
    public List<UserDto> getUsersList() {
        return userRepository.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserDto register(UserDto userDto) {

        if (existsByEmail(userDto.getEmail())) {
            throw new EmailUniquenessException();
        }

        if (!userRepository.findByPhoneNumber(userDto.getPhone()).isEmpty()) {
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

        Role role = new Role();
        switch (userDto.getAccountType()) {
            case EMPLOYER -> role.setId(3L);
            case ADMIN -> role.setId(1L);
            default -> role.setId(2L);
        }
        user.setRole(role);

        if (userDto.getAvatarUrl() == null || userDto.getAvatarUrl().trim().isEmpty()) {
            user.setAvatar("https://dicebear.com" + user.getName());
        } else {
            user.setAvatar(userDto.getAvatarUrl());
        }

        userRepository.save(user);
        return mapToDto(user);
    }

    @Override
    public UserDto editUser(Long id, UserDto userDto) {
        User user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setPhoneNumber(userDto.getPhone());
        user.setAge(userDto.getAge());

        if (userDto.getAvatarUrl() != null && !userDto.getAvatarUrl().trim().isEmpty()) {
            user.setAvatar(userDto.getAvatarUrl());
        }

        if (userDto.getPassword() != null && !userDto.getPassword().trim().isEmpty()
                && !userDto.getPassword().equals(user.getPassword())) {
            user.setPassword(encoder.encode(userDto.getPassword()));
        }

        userRepository.save(user);
        return mapToDto(user);
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        userRepository.deleteById(id);
    }

    @Override
    public UserDto getById(Long id) {
        User user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        return mapToDto(user);
    }

    @Override
    public List<UserDto> getByName(String name) {
        return userRepository.findByName(name).stream()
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

        return userRepository.findByPhoneNumber(phoneNumber).stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserDto getByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(UserNotFoundException::new);
        return mapToDto(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Override
    public void uploadAvatar(Long id, MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("file: Uploaded file cannot be empty");
        }

        User user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);

        try {
            String uploadDir = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;
            File dir = new File(uploadDir);
            if (!dir.exists() && !dir.mkdirs()) {
                throw new IOException("Failed to create directory: " + dir.getAbsolutePath());
            }

            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            String uniqueFilename = UUID.randomUUID() + fileExtension;
            File destinationFile = new File(uploadDir + uniqueFilename);
            file.transferTo(destinationFile);
            String avatarUrl = "/uploads/" + uniqueFilename;
            user.setAvatar(avatarUrl);

            userRepository.save(user);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload avatar file on the server. Reason: " + e.getMessage());
        }
    }

    @Override
    public Page<UserDto> getCompaniesList(int page, int size) {
        org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page, size);
        return userRepository.findByAccountType(kg.borbuev.jobsearch2.enums.AccountType.EMPLOYER, pageable)
                .map(this::mapToDto);
    }

    @Override
    public void updateResetPasswordToken(String token, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Could not find any user with the email " + email));
        user.setResetPasswordToken(token);
        userRepository.saveAndFlush(user);
    }

    @Override
    public User getByResetPasswordToken(String token) {
        return userRepository.findByResetPasswordToken(token).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    @Override
    public void updatePassword(User user, String newPassword) {
        String encodedPassword = encoder.encode(newPassword);
        user.setPassword(encodedPassword);
        user.setResetPasswordToken(null);
        userRepository.saveAndFlush(user);
    }

    @Override
    public void makeResetPasswordLink(HttpServletRequest request) throws UsernameNotFoundException, MessagingException, UnsupportedEncodingException {
        String email = request.getParameter("email");
        String token = UUID.randomUUID().toString();
        updateResetPasswordToken(token, email);
        String resetPasswordTokenLink = Utility.getSiteUrl(request) + "/auth/reset_password?token=" + token;
        emailService.sendEmail(email, resetPasswordTokenLink);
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