package ru.yandex.practicum.filmorate.service.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.dto.user.*;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public CreateUserRespDto createUser(CreateUserReqDto dto) {
        User user = User.builder().login(dto.getLogin()).name(dto.getName())
                .email(dto.getEmail()).birthday(dto.getBirthday()).friends(new ArrayList<>()).build();
        user.normalizeName();
        user = userRepository.createUser(user);
        return CreateUserRespDto.builder().id(user.getId()).login(user.getLogin()).name(user.getName())
                .email(user.getEmail()).birthday(user.getBirthday()).build();
    }

    @Override
    public UpdateUserRespDto updateUser(UpdateUserReqDto dto) {
        if (dto.getId() == null) {
            throw new ValidationException("Id пользователя должен быть указан");
        }
        User user = userRepository.getUser(dto.getId());
        if (user == null) {
            throw new NotFoundException("Нет пользователя с таким ID");
        }
        user.setBirthday(dto.getBirthday());
        user.setName(dto.getName());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        user = userRepository.updateUser(user);
        return UpdateUserRespDto.builder().id(user.getId()).login(user.getLogin()).name(user.getName())
                .email(user.getEmail()).birthday(user.getBirthday()).build();
    }

    @Override
    public List<GetUserRespDto> getAllUsers() {
        List<User> users = userRepository.getAllUsers();
        return users.stream()
                .map(user -> GetUserRespDto.builder().id(user.getId()).login(user.getLogin()).name(user.getName())
                        .email(user.getEmail()).birthday(user.getBirthday()).build())
                .toList();
    }
}