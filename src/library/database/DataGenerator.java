package library.database;

import library.models.Author;
import library.models.Book;
import library.models.Genre;

import java.util.List;
import java.util.Random;

public class DataGenerator {

    private final InMemoryDatabase database;
    private final Random random = new Random();

    public DataGenerator(InMemoryDatabase database) {
        this.database = database;
    }

    public void generateDatabase() {
        generateGenres();
        generateAuthors();
        generateBooks();
    }

    private void generateGenres() {

        database.getGenres().add(
                new Genre(
                        database.generateGenreId(),
                        "Фэнтези",
                        "Жанр с элементами магии и вымышленных миров"
                )
        );

        database.getGenres().add(
                new Genre(
                        database.generateGenreId(),
                        "Детектив",
                        "Жанр, основанный на расследовании преступлений и загадок"
                )
        );

        database.getGenres().add(
                new Genre(
                        database.generateGenreId(),
                        "Ужасы",
                        "Жанр, основанный на создании атмосферы страха и напряжения"
                )
        );

        database.getGenres().add(
                new Genre(
                        database.generateGenreId(),
                        "Научная фантастика",
                        "Жанр, основанный на научных и технологических идеях"
                )
        );

        database.getGenres().add(
                new Genre(
                        database.generateGenreId(),
                        "Роман",
                        "Художественное произведение с развёрнутым сюжетом"
                )
        );
    }

    private void generateAuthors() {

        database.getAuthors().add(
                new Author(
                        database.generateAuthorId(),
                        "Стивен",
                        "Кинг",
                        "США"
                )
        );

        database.getAuthors().add(
                new Author(
                        database.generateAuthorId(),
                        "Агата",
                        "Кристи",
                        "Великобритания"
                )
        );

        database.getAuthors().add(
                new Author(
                        database.generateAuthorId(),
                        "Томас",
                        "Харрис",
                        "США"
                )
        );

        database.getAuthors().add(
                new Author(
                        database.generateAuthorId(),
                        "Джейн",
                        "Остин",
                        "Великобритания"
                )
        );

        database.getAuthors().add(
                new Author(
                        database.generateAuthorId(),
                        "Эмили",
                        "Бронте",
                        "Великоритания"
                )
        );
    }

    private void generateBooks() {

        List<String> titles = List.of(
                "Последняя башня",
                "Тайна старого дома",
                "Город без солнца",
                "Исчезнувшая рукопись",
                "За гранью времени",
                "Последний свидетель",
                "Лабиринт теней",
                "Холодные звёзды",
                "Дом на краю леса",
                "Весенний перевал"
        );

        for (String title : titles) {

            Author randomAuthor = database.getAuthors().get(
                    random.nextInt(database.getAuthors().size())
            );

            Genre randomGenre = database.getGenres().get(
                    random.nextInt(database.getGenres().size())
            );

            int randomYear = random.nextInt(75) + 1950;
            int randomPages = random.nextInt(701) + 100;

            Book book = new Book(
                    database.generateBookId(),
                    title,
                    randomAuthor,
                    randomYear,
                    randomGenre,
                    randomPages
            );

            database.getBooks().add(book);
        }
    }
}