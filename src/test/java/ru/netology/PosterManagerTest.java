package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PosterManagerTest {


    @Test
    public void shouldAddFilm() {
        PosterManager manager = new PosterManager();
        manager.addFilms("Звонок");

        String[] expected = {"Звонок"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void findAllFilms() {
        PosterManager manager = new PosterManager();
        manager.addFilms("Бладшот");
        manager.addFilms("Вперед");
        manager.addFilms("Отель");
        manager.addFilms("Джентельмены");
        manager.addFilms("Человек-невидимка");
        manager.addFilms("Тролли");

        String[] expected = {"Бладшот", "Вперед", "Отель", "Джентельмены", "Человек-невидимка", "Тролли"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void findLastFilms() {
        PosterManager manager = new PosterManager();
        manager.addFilms("Бладшот");
        manager.addFilms("Вперед");
        manager.addFilms("Отель");
        manager.addFilms("Джентельмены");
        manager.addFilms("Человек-невидимка");
        manager.addFilms("Тролли2");
        manager.addFilms("Тролли3");
        manager.addFilms("Тролли4");

        String[] expected = {"Тролли4", "Тролли3", "Тролли2", "Человек-невидимка", "Джентельмены"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnAllFilmsWhenLimitLargerLimit() {
        PosterManager manager = new PosterManager(6);
        manager.addFilms("Бладшот");
        manager.addFilms("Вперед");
        manager.addFilms("Отель");
        manager.addFilms("Джентельмены");
        manager.addFilms("Человек-невидимка");
        manager.addFilms("Тролли");
        manager.addFilms("Тролли2");

        String[] actual = manager.findLast();

        String[] expected = {"Тролли2", "Тролли", "Человек-невидимка", "Джентельмены", "Отель", "Вперед"};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldDeriveAllFilmsLimit() {
        PosterManager manager = new PosterManager(5);
        manager.addFilms("Бладшот");
        manager.addFilms("Вперед");
        manager.addFilms("Отель");
        manager.addFilms("Джентельмены");
        manager.addFilms("Человек-невидимка");
        manager.addFilms("Тролли");
        manager.addFilms("Тролли2");

        String[] actual = manager.findLast();

        String[] expected = {"Тролли2", "Тролли", "Человек-невидимка", "Джентельмены", "Отель"};

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldReturnAllFilmsWhenLessLimit() {
        PosterManager manager = new PosterManager(5);

        manager.addFilms("Человек-невидимка");
        manager.addFilms("Тролли");
        manager.addFilms("Тролли2");

        String[] actual = manager.findLast();

        String[] expected = {"Тролли2", "Тролли", "Человек-невидимка"};

        Assertions.assertArrayEquals(expected, actual);
    }
}
