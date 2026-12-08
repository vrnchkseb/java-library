
package library.servlets;

import library.jdbc.JdbcAuthorRepository;
import library.jdbc.JdbcBookRepository;
import library.models.Author;
import library.repositories.AuthorRepositoryInterface;
import library.repositories.BookRepositoryInterface;
import library.services.AuthorService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static library.servlets.ServletUtils.*;

@WebServlet("/authors")
public class AuthorServlet extends HttpServlet {

    private AuthorService authorService;

    @Override
    public void init() {
        AuthorRepositoryInterface authorRepository = new JdbcAuthorRepository();
        BookRepositoryInterface bookRepository = new JdbcBookRepository();
        authorService = new AuthorService(authorRepository, bookRepository);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        setupResponse(response);
        try {
            String idParam = request.getParameter("id");
            if (idParam != null) {
                int id = Integer.parseInt(idParam);
                Author author = authorService.getById(id);
                if (author == null) {
                    sendError(response, 404, "Автор не найден");
                    return;
                }
                response.getWriter().print(authorToJson(author));
            } else {
                List<Author> authors = authorService.getAll();
                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < authors.size(); i++) {
                    if (i > 0) {
                        json.append(",");
                    }
                    json.append(authorToJson(authors.get(i)));
                }
                json.append("]");
                response.getWriter().print(json);
            }
        } catch (NumberFormatException e) {
            sendError(response, 400, "Некорректный ID");
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка получения авторов");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        request.setCharacterEncoding("UTF-8");
        setupResponse(response);
        try {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String country = request.getParameter("country");
            Author author = authorService.create(firstName, lastName, country);
            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().print(authorToJson(author));
        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка создания автора");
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
            String firstName = getBodyParameter(body, "firstName");
            String lastName = getBodyParameter(body, "lastName");
            String country = getBodyParameter(body, "country");
            if (authorService.getById(id) == null) {
                sendError(response, 404, "Автор не найден");
                return;
            }
            boolean updated = authorService.update(
                    id, firstName, lastName, country
            );
            if (!updated) {
                sendError(response, 404, "Автор не найден");
                return;
            }
            response.getWriter().print(
                    authorToJson(authorService.getById(id))
            );
        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка изменения автора");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        setupResponse(response);
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            boolean deleted = authorService.delete(id);
            if (!deleted) {
                sendError(response, 404, "Автор не найден");
                return;
            }
            response.getWriter().print("{\"message\":\"Автор удалён\"}");
        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (IllegalStateException e) {
            sendError(response, 409, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка удаления автора");
        }
    }

    private String authorToJson(Author author) {
        return "{"
                + "\"id\":" + author.getId() + ","
                + "\"firstName\":\"" + escapeJson(author.getFirstName()) + "\","
                + "\"lastName\":\"" + escapeJson(author.getLastName()) + "\","
                + "\"country\":\"" + escapeJson(author.getCountry()) + "\""
                + "}";
    }
}
