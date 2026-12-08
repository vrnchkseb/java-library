package library.console;

import library.controllers.AuthorController;
import library.controllers.BookController;
import library.controllers.GenreController;
import library.models.Author;
import library.models.Book;
import library.models.Genre;

import java.util.List;
import java.util.Scanner;

public class ConsoleMain {
    private final BookController bookController;
    private final AuthorController authorController;
    private final GenreController genreController;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleMain(BookController bookController, AuthorController authorController, GenreController genreController) {
        this.bookController = bookController;
        this.authorController = authorController;
        this.genreController = genreController;
    }

    public void start() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1:
                    showBookMenu();
                    break;
                case 2:
                    showAuthorMenu();
                    break;
                case 3:
                    showGenreMenu();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Такого пункта нет.");
            }
        }
        System.out.println("Программа завершена.");
    }

    private void printMainMenu() {
        System.out.println("\n=== БИБЛИОТЕКА ===");
        System.out.println("1. Книги");
        System.out.println("2. Авторы");
        System.out.println("3. Жанры");
        System.out.println("0. Выход");
    }

    private void showBookMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== КНИГИ ===");
            System.out.println("1. Показать все книги");
            System.out.println("2. Найти книгу по ID");
            System.out.println("3. Добавить книгу");
            System.out.println("4. Изменить книгу");
            System.out.println("5. Удалить книгу");
            System.out.println("0. Назад");
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1:
                    showAllBooks();
                    break;
                case 2:
                    showBookById();
                    break;
                case 3:
                    createBook();
                    break;
                case 4:
                    updateBook();
                    break;
                case 5:
                    deleteBook();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Такого пункта нет.");
            }
        }
    }

    private void showAllBooks() {
        List<Book> books = bookController.getAll();
        if (books.isEmpty()) {
            System.out.println("Список книг пуст.");
            return;
        }
        System.out.println("\n=== СПИСОК КНИГ ===");
        for (Book book : books) {
            System.out.println(book);
            System.out.println();
        }
    }

    private void showBookById() {
        int id = readInt("Введите ID книги: ");
        Book book = bookController.getById(id);
        if (book == null) {
            System.out.println("Книга с таким ID не найдена.");
            return;
        }
        System.out.println(book);
    }

    private void createBook() {
        System.out.println("\n=== ДОБАВЛЕНИЕ КНИГИ ===");
        String title = readString("Название: ");
        Author author = selectAuthor();
        Genre genre = selectGenre();
        int year = readBookYear("Год издания: ");
        int pages = readBookPages("Количество страниц: ");
        try {
            Book book = bookController.create(title, author, genre, year, pages);
            System.out.println("\nКнига успешно добавлена:");
            System.out.println(book);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void updateBook() {
        System.out.println("\n=== ИЗМЕНЕНИЕ КНИГИ ===");
        int id = readInt("Введите ID книги: ");
        Book existingBook = bookController.getById(id);
        if (existingBook == null) {
            System.out.println("Книга с таким ID не найдена.");
            return;
        }
        System.out.println("Текущие данные:");
        System.out.println(existingBook);
        String title = readString("Новое название: ");
        Author author = selectAuthor();
        Genre genre = selectGenre();
        int year = readBookYear("Новый год издания: ");
        int pages = readBookPages("Новое количество страниц: ");
        try {
            boolean updated = bookController.update(id, title, author, genre, year, pages);
            if (updated) {
                System.out.println("Книга успешно изменена.");
                System.out.println(bookController.getById(id));
            } else {
                System.out.println("Не удалось изменить книгу.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void deleteBook() {
        int id = readInt("Введите ID книги: ");
        boolean deleted = bookController.delete(id);
        if (deleted) {
            System.out.println("Книга успешно удалена.");
        } else {
            System.out.println("Книга с таким ID не найдена.");
        }
    }

    private void showAuthorMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== АВТОРЫ ===");
            System.out.println("1. Показать всех авторов");
            System.out.println("2. Найти автора по ID");
            System.out.println("3. Добавить автора");
            System.out.println("4. Изменить автора");
            System.out.println("5. Удалить автора");
            System.out.println("0. Назад");
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1:
                    showAllAuthors();
                    break;
                case 2:
                    showAuthorById();
                    break;
                case 3:
                    createAuthor();
                    break;
                case 4:
                    updateAuthor();
                    break;
                case 5:
                    deleteAuthor();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Такого пункта нет.");
            }
        }
    }

    private void showAllAuthors() {
        List<Author> authors = authorController.getAll();
        if (authors.isEmpty()) {
            System.out.println("Список авторов пуст.");
            return;
        }
        System.out.println("\n=== СПИСОК АВТОРОВ ===");
        for (Author author : authors) {
            System.out.println(author);
            System.out.println();
        }
    }

    private void showAuthorById() {
        int id = readInt("Введите ID автора: ");
        Author author = authorController.getById(id);
        if (author == null) {
            System.out.println("Автор с таким ID не найден.");
            return;
        }
        System.out.println(author);
    }

    private Author createAuthor() {
        System.out.println("\n=== ДОБАВЛЕНИЕ АВТОРА ===");
        String firstName = readString("Имя: ");
        String lastName = readString("Фамилия: ");
        String country = readString("Страна: ");
        try {
            Author author = authorController.create(firstName, lastName, country);
            System.out.println("\nАвтор успешно добавлен:");
            System.out.println(author);
            return author;
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return null;
        }
    }

    private void updateAuthor() {
        System.out.println("\n=== ИЗМЕНЕНИЕ АВТОРА ===");
        int id = readInt("Введите ID автора: ");
        Author existingAuthor = authorController.getById(id);
        if (existingAuthor == null) {
            System.out.println("Автор с таким ID не найден.");
            return;
        }
        System.out.println("Текущие данные:");
        System.out.println(existingAuthor);
        String firstName = readString("Новое имя: ");
        String lastName = readString("Новая фамилия: ");
        String country = readString("Новая страна: ");
        try {
            boolean updated = authorController.update(id, firstName, lastName, country);
            if (updated) {
                System.out.println("Автор успешно изменён.");
                System.out.println(authorController.getById(id));
            } else {
                System.out.println("Не удалось изменить автора.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void deleteAuthor() {
        int id = readInt("Введите ID автора: ");
        try {
            boolean deleted = authorController.delete(id);
            if (deleted) {
                System.out.println("Автор успешно удалён.");
            } else {
                System.out.println("Автор с таким ID не найден.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showGenreMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== ЖАНРЫ ===");
            System.out.println("1. Показать все жанры");
            System.out.println("2. Найти жанр по ID");
            System.out.println("3. Добавить жанр");
            System.out.println("4. Изменить жанр");
            System.out.println("5. Удалить жанр");
            System.out.println("0. Назад");
            int choice = readInt("Выберите пункт: ");
            switch (choice) {
                case 1:
                    showAllGenres();
                    break;
                case 2:
                    showGenreById();
                    break;
                case 3:
                    createGenre();
                    break;
                case 4:
                    updateGenre();
                    break;
                case 5:
                    deleteGenre();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Такого пункта нет.");
            }
        }
    }

    private void showAllGenres() {
        List<Genre> genres = genreController.getAll();
        if (genres.isEmpty()) {
            System.out.println("Список жанров пуст.");
            return;
        }
        System.out.println("\n=== СПИСОК ЖАНРОВ ===");
        for (Genre genre : genres) {
            System.out.println(genre);
            System.out.println();
        }
    }

    private void showGenreById() {
        int id = readInt("Введите ID жанра: ");
        Genre genre = genreController.getById(id);
        if (genre == null) {
            System.out.println("Жанр с таким ID не найден.");
            return;
        }
        System.out.println(genre);
    }

    private Genre createGenre() {
        System.out.println("\n=== ДОБАВЛЕНИЕ ЖАНРА ===");
        String name = readString("Название: ");
        String description = readString("Описание: ");
        try {
            Genre genre = genreController.create(name, description);
            System.out.println("\nЖанр успешно добавлен:");
            System.out.println(genre);
            return genre;
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return null;
        }
    }

    private void updateGenre() {
        System.out.println("\n=== ИЗМЕНЕНИЕ ЖАНРА ===");
        int id = readInt("Введите ID жанра: ");
        Genre existingGenre = genreController.getById(id);
        if (existingGenre == null) {
            System.out.println("Жанр с таким ID не найден.");
            return;
        }
        System.out.println("Текущие данные:");
        System.out.println(existingGenre);
        String name = readString("Новое название: ");
        String description = readString("Новое описание: ");
        try {
            boolean updated = genreController.update(id, name, description);
            if (updated) {
                System.out.println("Жанр успешно изменён.");
                System.out.println(genreController.getById(id));
            } else {
                System.out.println("Не удалось изменить жанр.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void deleteGenre() {
        int id = readInt("Введите ID жанра: ");
        try {
            boolean deleted = genreController.delete(id);
            if (deleted) {
                System.out.println("Жанр успешно удалён.");
            } else {
                System.out.println("Жанр с таким ID не найден.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private Author selectAuthor() {
        while (true) {
            System.out.println("\n=== ВЫБЕРИТЕ АВТОРА ===");
            List<Author> authors = authorController.getAll();
            for (Author author : authors) {
                System.out.println(author.getId() + ". " + author.getFirstName() + " " + author.getLastName());
            }
            System.out.println("0. Добавить нового автора");
            int id = readInt("Введите ID автора: ");
            if (id == 0) {
                Author newAuthor = createAuthor();
                if (newAuthor != null) {
                    return newAuthor;
                }
                continue;
            }
            Author author = authorController.getById(id);
            if (author != null) {
                return author;
            }
            System.out.println("Автор с таким ID не найден.");
        }
    }

    private Genre selectGenre() {
        while (true) {
            System.out.println("\n=== ВЫБЕРИТЕ ЖАНР ===");
            List<Genre> genres = genreController.getAll();
            for (Genre genre : genres) {
                System.out.println(genre.getId() + ". " + genre.getName());
            }
            System.out.println("0. Добавить новый жанр");
            int id = readInt("Введите ID жанра: ");
            if (id == 0) {
                Genre newGenre = createGenre();
                if (newGenre != null) {
                    return newGenre;
                }
                continue;
            }
            Genre genre = genreController.getById(id);
            if (genre != null) {
                return genre;
            }
            System.out.println("Жанр с таким ID не найден.");
        }
    }

    private int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число.");
            }
        }
    }

    private int readBookYear(String message) {
        while (true) {
            int year = readInt(message);
            try {
                bookController.validateYear(year);
                return year;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private int readBookPages(String message) {
        while (true) {
            int pages = readInt(message);
            try {
                bookController.validatePages(pages);
                return pages;
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private int readPositiveInt(String message) {
        while (true) {
            int value = readInt(message);
            if (value > 0) {
                return value;
            }
            System.out.println("Введите число больше нуля.");
        }
    }

    private String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }
}