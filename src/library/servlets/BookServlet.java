
package library.servlets;

import library.jdbc.JdbcAuthorRepository;
import library.jdbc.JdbcBookRepository;
import library.jdbc.JdbcGenreRepository;
import library.models.Author;
import library.models.Book;
import library.models.Genre;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface;
import library.repositories.GenreRepositoryInterface;
import library.services.BookService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static library.servlets.ServletUtils.*;

@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private BookService bookService;
    private AuthorRepositoryInterface authorRepository;
    private GenreRepositoryInterface genreRepository;

    @Override
    public void init() {
        BookRepositoryInterface bookRepository = new JdbcBookRepository();
        authorRepository = new JdbcAuthorRepository();
        genreRepository = new JdbcGenreRepository();

        bookService = new BookService(
                bookRepository,
                authorRepository,
                genreRepository
        );
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupResponse(response);

        try {
            String idParam = request.getParameter("id");

            if (idParam != null) {
                int id = Integer.parseInt(idParam);
                Book book = bookService.getById(id);

                if (book == null) {
                    sendError(response, 404, "Книга не найдена");
                    return;
                }

                response.getWriter().print(bookToJson(book));
            } else {
                List<Book> books = bookService.getAll();

                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < books.size(); i++) {
                    if (i > 0) {
                        json.append(",");
                    }
                    json.append(bookToJson(books.get(i)));
                }
                json.append("]");

                response.getWriter().print(json);
            }

        } catch (NumberFormatException e) {
            sendError(response, 400, "Некорректный ID");
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка получения книг");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        request.setCharacterEncoding("UTF-8");
        setupResponse(response);

        try {
            String title = request.getParameter("title");
            int authorId = Integer.parseInt(request.getParameter("authorId"));
            int genreId = Integer.parseInt(request.getParameter("genreId"));
            int year = Integer.parseInt(request.getParameter("year"));
            int pages = Integer.parseInt(request.getParameter("pages"));

            Author author = authorRepository.findById(authorId);
            Genre genre = genreRepository.findById(genreId);

            Book book = bookService.create(title, author, genre, year, pages);

            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().print(bookToJson(book));

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка создания книги");
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        request.setCharacterEncoding("UTF-8");
        setupResponse(response);

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            String body = new String(
                    request.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            String title = getBodyParameter(body, "title");
            int authorId = Integer.parseInt(getBodyParameter(body, "authorId"));
            int genreId = Integer.parseInt(getBodyParameter(body, "genreId"));
            int year = Integer.parseInt(getBodyParameter(body, "year"));
            int pages = Integer.parseInt(getBodyParameter(body, "pages"));

            if (bookService.getById(id) == null) {
                sendError(response, 404, "Книга не найдена");
                return;
            }

            Author author = authorRepository.findById(authorId);
            Genre genre = genreRepository.findById(genreId);

            boolean updated = bookService.update(
                    id, title, author, genre, year, pages
            );

            if (!updated) {
                sendError(response, 404, "Книга не найдена");
                return;
            }

            response.getWriter().print(bookToJson(bookService.getById(id)));

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка изменения книги");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupResponse(response);

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            boolean deleted = bookService.delete(id);

            if (!deleted) {
                sendError(response, 404, "Книга не найдена");
                return;
            }

            response.getWriter().print("{\"message\":\"Книга удалена\"}");

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка удаления книги");
        }
    }

    private String bookToJson(Book book) {
        return "{"
                + "\"id\":" + book.getId() + ","
                + "\"title\":\"" + escapeJson(book.getTitle()) + "\","
                + "\"authorId\":" + book.getAuthor().getId() + ","
                + "\"genreId\":" + book.getGenre().getId() + ","
                + "\"year\":" + book.getYear() + ","
                + "\"pages\":" + book.getPages()
                + "}";
    }
}
