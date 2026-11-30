package ru.yandex.practicum.filmorate.service.user;

import ru.yandex.practicum.filmorate.dto.user.*;

import java.util.List;

public interface UserService {
    CreateUserRespDto createUser(CreateUserReqDto dto);

    UpdateUserRespDto updateUser(UpdateUserReqDto dto);

    List<GetUserRespDto> getAllUsers();
}
