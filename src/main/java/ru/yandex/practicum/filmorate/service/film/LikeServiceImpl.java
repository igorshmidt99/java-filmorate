package ru.yandex.practicum.filmorate.service.film;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.exception.ValidationException;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.User;
import ru.yandex.practicum.filmorate.repository.FilmRepository;
import ru.yandex.practicum.filmorate.repository.UserRepository;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService {

    private final FilmRepository filmRepository;
    private final UserRepository userRepository;

    @Override
    public void addLike(Long filmId, Long userId) {
        Film film = filmRepository.getFilm(filmId);
        if (film == null) {
            throw new NotFoundException("Фильм с таким ID не найден");
        }
        User user = userRepository.getUser(userId);
        if (user == null) {
            throw new NotFoundException("Пользователь с таким ID не найден");
        }
        film.getLikes().add(userId);
    }

    @Override
    public void removeLike(Long filmId, Long userId) {
        Film film = filmRepository.getFilm(filmId);
        if (film == null) {
            throw new NotFoundException("Фильм с таким ID не найден");
        }
        User user = userRepository.getUser(userId);
        if (user == null) {
            throw new NotFoundException("Пользователь с таким ID не найден");
        }
        film.getLikes().remove(userId);
    }

    @Override
    public List<Film> getPopular(int count) {
        if (count <= 0) {
            throw new ValidationException("Параметр count должен быть положительным");
        }
        return filmRepository.getAllFilms()
                .stream()
                .sorted(Comparator.comparingInt((Film f) -> f.getLikes().size()).reversed())
                .limit(count)
                .toList();
    }
}