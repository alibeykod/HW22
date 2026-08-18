package ir.maktabsharif.repository;

import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;


public abstract class BaseRepositoryImpl<T , Long> implements BaseRepository<T , Long>{

    private final Class<T> entityClass;

    public BaseRepositoryImpl(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    @Override
    public T save(T t) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.persist(t);
            return t;
        });
    }

    @Override
    public T findById(Long id) {
        EntityManager em = HibernateConnection.getEm();
        return em.find(entityClass , id);
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateConnection.getEm();
        em.remove(id);
    }

    @Override
    public T update(T t) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.merge(t);
            return t;
        });
    }
}
