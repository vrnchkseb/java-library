
package library.servlets;

import library.jdbc.JdbcBookRepository;
import library.jdbc.JdbcGenreRepository;
import library.models.Genre;
import library.repositories.BookRepositoryInterface;
import library.repositories.GenreRepositoryInterface;
import library.services.GenreService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static library.servlets.ServletUtils.*;

@WebServlet("/genres")
public class GenreServlet extends HttpServlet {

    private GenreService genreService;

    @Override
    public void init() {
        GenreRepositoryInterface genreRepository = new JdbcGenreRepository();
        BookRepositoryInterface bookRepository = new JdbcBookRepository();

        genreService = new GenreService(genreRepository, bookRepository);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupResponse(response);

        try {
            String idParam = request.getParameter("id");

            if (idParam != null) {
                int id = Integer.parseInt(idParam);
                Genre genre = genreService.getById(id);

                if (genre == null) {
                    sendError(response, 404, "Жанр не найден");
                    return;
                }

                response.getWriter().print(genreToJson(genre));
            } else {
                List<Genre> genres = genreService.getAll();

                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < genres.size(); i++) {
                    if (i > 0) {
                        json.append(",");
                    }
                    json.append(genreToJson(genres.get(i)));
                }
                json.append("]");

                response.getWriter().print(json);
            }

        } catch (NumberFormatException e) {
            sendError(response, 400, "Некорректный ID");
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка получения жанров");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        request.setCharacterEncoding("UTF-8");
        setupResponse(response);

        try {
            String name = request.getParameter("name");
            String description = request.getParameter("description");

            Genre genre = genreService.create(name, description);

            response.setStatus(HttpServletResponse.SC_CREATED);
            response.getWriter().print(genreToJson(genre));

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка создания жанра");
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

            String name = getBodyParameter(body, "name");
            String description = getBodyParameter(body, "description");

            if (genreService.getById(id) == null) {
                sendError(response, 404, "Жанр не найден");
                return;
            }

            boolean updated = genreService.update(id, name, description);

            if (!updated) {
                sendError(response, 404, "Жанр не найден");
                return;
            }

            response.getWriter().print(
                    genreToJson(genreService.getById(id))
            );

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка изменения жанра");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        setupResponse(response);

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            boolean deleted = genreService.delete(id);

            if (!deleted) {
                sendError(response, 404, "Жанр не найден");
                return;
            }

            response.getWriter().print("{\"message\":\"Жанр удалён\"}");

        } catch (IllegalArgumentException e) {
            sendError(response, 400, e.getMessage());
        } catch (IllegalStateException e) {
            sendError(response, 409, e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            sendError(response, 500, "Ошибка удаления жанра");
        }
    }

    private String genreToJson(Genre genre) {
        return "{"
                + "\"id\":" + genre.getId() + ","
                + "\"name\":\"" + escapeJson(genre.getName()) + "\","
                + "\"description\":\"" + escapeJson(genre.getDescription()) + "\""
                + "}";
    }
}
