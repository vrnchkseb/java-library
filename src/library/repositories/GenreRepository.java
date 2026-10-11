package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Genre;

import java.util.List;

public class GenreRepository {

    private final InMemoryDatabase database;

    public GenreRepository(InMemoryDatabase database) {
        this.database = database;
    }

    public void save(Genre genre) {
        database.getGenres().add(genre);
    }

    public Genre findById(int id) {
        for (Genre genre : database.getGenres()) {
            if (genre.getId() == id) {
                return genre;
            }
        }

        return null;
    }

    public List<Genre> findAll() {
        return database.getGenres();
    }

    public boolean update(Genre updatedGenre) {
        Genre genre = findById(updatedGenre.getId());
        if (genre == null) {
            return false;
        }
        genre.setName(updatedGenre.getName());
        genre.setDescription(updatedGenre.getDescription());
        return true;
    }

    public boolean deleteById(int id) {
        Genre genre = findById(id);
        if (genre == null) {
            return false;
        }
        database.getGenres().remove(genre);
        return true;
    }

    public int getNextId() {
        return database.generateGenreId();
    }
}