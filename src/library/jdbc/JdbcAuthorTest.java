package library.jdbc;

import library.models.Author;
import library.models.Book;
import library.models.Genre;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface;
import library.repositories.GenreRepositoryInterface;

public class JdbcAuthorTest {

    public static void main(String[] args) {
        AuthorRepositoryInterface authorRepository = new JdbcAuthorRepository();
        GenreRepositoryInterface genreRepository = new JdbcGenreRepository();
        BookRepositoryInterface bookRepository = new JdbcBookRepository();

        Author author = authorRepository.create("Лев", "Толстой", "Россия");
        Genre genre = genreRepository.create("Роман", "Художественная литература");

        Book book = bookRepository.create("Война и мир", author, 1869, genre, 1225);
        System.out.println("Создана книга с ID: " + book.getId());

        Book foundBook = bookRepository.findById(book.getId());
        System.out.println("Найдена книга: " + foundBook.getTitle());
        System.out.println("Автор: " + foundBook.getAuthor().getFirstName() + " " + foundBook.getAuthor().getLastName());
        System.out.println("Жанр: " + foundBook.getGenre().getName());

        System.out.println("Все книги:");
        for (Book currentBook : bookRepository.findAll()) {
            System.out.println(currentBook.getId() + ": " + currentBook.getTitle());
        }

        Book updatedBook = new Book(book.getId(), "Война и мир. Том 1", author, 1869, genre, 500);
        boolean updated = bookRepository.update(updatedBook);
        System.out.println("Книга обновлена: " + updated);

        boolean deleted = bookRepository.deleteById(book.getId());
        System.out.println("Книга удалена: " + deleted);

        authorRepository.deleteById(author.getId());
        genreRepository.deleteById(genre.getId());
    }
}