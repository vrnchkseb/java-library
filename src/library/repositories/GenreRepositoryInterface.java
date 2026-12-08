package library.repositories;

import library.models.Genre;

import java.util.List;

public interface GenreRepositoryInterface {
    Genre create(String name, String description);
    Genre findById(int id);
    List<Genre> findAll();
    boolean update(Genre updatedGenre);
    boolean deleteById(int id);
}