package ir.maktabsharif.repository;

import java.util.List;

public interface BaseRepository <T, Long> {
    T save(T t);

    T update(T t);

    T findById(Long id);

    void delete(Long id);

    List<T> findAll();
}
