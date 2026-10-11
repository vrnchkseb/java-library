package library.jdbc;

import library.models.Genre;
import library.repositories.GenreRepositoryInterface;

public class JdbcAuthorTest {

    public static void main(String[] args) {
        GenreRepositoryInterface repository = new JdbcGenreRepository();

        Genre genre = repository.create("Фантастика", "Книги о вымышленных мирах");
        System.out.println("Создан жанр с ID: " + genre.getId());

        Genre foundGenre = repository.findById(genre.getId());
        System.out.println("Найден жанр: " + foundGenre.getName());

        System.out.println("Все жанры:");
        for (Genre currentGenre : repository.findAll()) {
            System.out.println(currentGenre.getId() + ": " + currentGenre.getName());
        }

        Genre updatedGenre = new Genre(genre.getId(), "Научная фантастика", "Фантастика о науке и технологиях");
        boolean updated = repository.update(updatedGenre);
        System.out.println("Жанр обновлён: " + updated);

        boolean deleted = repository.deleteById(genre.getId());
        System.out.println("Жанр удалён: " + deleted);
    }
}