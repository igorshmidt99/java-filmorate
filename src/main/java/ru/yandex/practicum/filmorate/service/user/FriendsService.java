package ru.yandex.practicum.filmorate.service.user;

import ru.yandex.practicum.filmorate.model.User;

import java.util.List;

public interface FriendsService {

    User addNewFriend(Long userId, Long newFriendId);

    User deleteFriend(Long userId, Long friendId);

    List<User> getAllFriends(Long userId);

    List<User> getCommonFriends(Long firstUser, Long secondUser);
}