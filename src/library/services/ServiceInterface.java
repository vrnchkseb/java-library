package library.services;

import java.util.List;

public interface ServiceInterface<T> {

    T getById(int id);

    List<T> getAll();

    boolean delete(int id);
}
