package library.models;

public class Book {
    private int id;
    private String title;
    private Author author;
    private Genre genre;
    private int year;
    private int pages;

    public Book(int id, String title, Author author, int year, Genre genre, int pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.genre = genre;
        this.pages = pages;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public Genre getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setPages(int pages) {
        this.pages = pages;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Книга:" +
                "\n  ID: " + id +
                "\n  Название: " + title +
                "\n  Год: " + year +
                "\n  Количество страниц: " + pages +
                "\n  Автор: " + author.getFirstName() + " " + author.getLastName() +
                "\n  Жанр: " + genre.getName();
    }

}
