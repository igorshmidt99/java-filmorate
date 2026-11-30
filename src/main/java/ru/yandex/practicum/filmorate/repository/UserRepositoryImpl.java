package ru.yandex.practicum.filmorate.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import ru.yandex.practicum.filmorate.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final Map<Long, User> userRepository;
    private final AtomicLong userCounter;

    @Override
    public User createUser(User user) {
        user.setId(userCounter.incrementAndGet());
        userRepository.put(user.getId(), user);
        return user;
    }

    @Override
    public User getUser(Long id) {
        return userRepository.get(id);
    }

    @Override
    public User updateUser(User user) {
        return userRepository.putIfAbsent(user.getId(), user);
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(userRepository.values());
    }
}
