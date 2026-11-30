package ru.yandex.practicum.filmorate.service.user;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FriendsServiceImpl implements FriendsService {

    private final UserRepository userRepository;

    @Override
    public User addNewFriend(Long userId, Long newFriendId) {
        User user = userRepository.getUser(userId);
        User friend = userRepository.getUser(newFriendId);
        if (user == null || friend == null) {
            throw new NotFoundException("Не найден пользователь");
        }
        user.getFriends().add(newFriendId);
        friend.getFriends().add(userId);
        return user;
    }

    @Override
    public User deleteFriend(Long userId, Long friendId) {
        User user = userRepository.getUser(userId);
        User friend = userRepository.getUser(friendId);
        if (user == null || friend == null) {
            throw new NotFoundException("Не найден пользователь");
        }
        user.getFriends().remove(friend.getId());
        friend.getFriends().remove(user.getId());
        return user;
    }

    @Override
    public List<User> getAllFriends(Long userId) {
        User user = userRepository.getUser(userId);
        if (user == null) {
            throw new NotFoundException("Пользователь с таким ID не найден");
        }
        return user
                .getFriends()
                .stream()
                .map(userRepository::getUser)
                .toList();
    }

    @Override
    public List<User> getCommonFriends(Long firstUser, Long secondUser) {
        List<User> first = this.getAllFriends(firstUser);
        List<User> second = this.getAllFriends(secondUser);
        return first.stream().filter(second::contains).toList();
    }
}