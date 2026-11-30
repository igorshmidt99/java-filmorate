package ru.yandex.practicum.filmorate.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.filmorate.dto.user.*;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.service.user.FriendsService;
import ru.yandex.practicum.filmorate.service.user.UserService;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final FriendsService friendsService;

    @PostMapping
    public CreateUserRespDto createUser(@Valid @RequestBody CreateUserReqDto dto) {
        return userService.createUser(dto);
    }

    @PutMapping
    public UpdateUserRespDto createUser(@Valid @RequestBody UpdateUserReqDto dto) {
        return userService.updateUser(dto);
    }

    @GetMapping
    public List<GetUserRespDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @PutMapping("/{id}/friends/{friendId}")
    public User addNewFriend(@PathVariable Long id, @PathVariable Long friendId) {
        return friendsService.addNewFriend(id, friendId);
    }

    @DeleteMapping("/{id}/friends/{friendId}")
    public User deleteFriend(@PathVariable Long id, @PathVariable Long friendId) {
        return friendsService.deleteFriend(id, friendId);
    }

    @GetMapping("/{id}/friends")
    public List<User> getFriends(@PathVariable Long id) {
        return friendsService.getAllFriends(id);
    }

    @GetMapping("{id}/friends/common/{otherId}")
    public List<User> getCommonFriends(@PathVariable Long id, @PathVariable Long otherId) {
        return friendsService.getCommonFriends(id, otherId);
    }
}