package ir.maktabsharif.repository;

public interface BaseRepository<T, Long> {
    T save(T t);

    T findById(Long id);

    void delete(Long id);

    T update(T t);
}
