package library.repositories;

import library.database.InMemoryDatabase;
import library.models.Genre;

import java.util.List;

public class InMemoryGenreRepository implements GenreRepositoryInterface {

    private final InMemoryDatabase database;

    public InMemoryGenreRepository(InMemoryDatabase database) {
        this.database = database;
    }

    @Override
    public Genre findById(int id) {
        for (Genre genre : database.getGenres()) {
            if (genre.getId() == id) {
                return genre;
            }
        }

        return null;
    }

    @Override
    public List<Genre> findAll() {
        return database.getGenres();
    }

    @Override
    public boolean update(Genre updatedGenre) {
        Genre genre = findById(updatedGenre.getId());
        if (genre == null) {
            return false;
        }
        genre.setName(updatedGenre.getName());
        genre.setDescription(updatedGenre.getDescription());
        return true;
    }

    @Override
    public boolean deleteById(int id) {
        Genre genre = findById(id);
        if (genre == null) {
            return false;
        }
        database.getGenres().remove(genre);
        return true;
    }

    @Override
    public Genre create(String name, String description) {
        Genre genre = new Genre(database.generateGenreId(), name, description);
        database.getGenres().add(genre);
        return genre;
    }
}