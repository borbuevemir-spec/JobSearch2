package kg.borbuev.jobsearch2.service.impl;

import kg.borbuev.jobsearch2.dao.UserDao;
import kg.borbuev.jobsearch2.dto.UserDto;
import kg.borbuev.jobsearch2.exception.UserNotFoundException;
import kg.borbuev.jobsearch2.model.User;
import kg.borbuev.jobsearch2.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserDao userDao;

    @Override
    public List<UserDto> getUsersList() {
        return userDao.findAll().stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public UserDto register(UserDto userDto) {
        User user = new User();

        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setPassword(userDto.getPassword());
        user.setEmail(userDto.getEmail());
        user.setPhoneNumber(userDto.getPhone());
        user.setAccountType(userDto.getAccountType());
        user.setAvatar(userDto.getAvatarUrl());

        userDao.save(user);
        return mapToDto(user);
    }

    @Override
    public UserDto editUser(Long id, UserDto userDto) {
        userDao.findById(id).orElseThrow(UserNotFoundException::new);

        User user = new User();
        user.setId(id);
        user.setName(userDto.getName());
        user.setSurname(userDto.getSurname());
        user.setEmail(userDto.getEmail());
        user.setPassword(userDto.getPassword());
        user.setPhoneNumber(userDto.getPhone());
        user.setAccountType(userDto.getAccountType());
        user.setAvatar(userDto.getAvatarUrl());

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
                .build();
    }
}