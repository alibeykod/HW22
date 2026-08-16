package ir.maktabsharif.repository.impl;

import ir.maktabsharif.model.Book;
import ir.maktabsharif.repository.BookRepository;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.List;

public class BookRepositoryImpl implements BookRepository {
    @Override
    public Book save(Book book) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.persist(book);
            return book;
        });
    }

    @Override
    public Book update(Book book) {
        return HibernateConnection.inTxReturn(entityManager -> {
            Book foundBoob = entityManager.find(Book.class , book.getId());

            foundBoob.setTitle(foundBoob.getTitle());
            foundBoob.setPrice(foundBoob.getPrice());
            foundBoob.setAuthors(foundBoob.getAuthors());
            foundBoob.setStockStatus(foundBoob.getStockStatus());
            foundBoob.setCategory(foundBoob.getCategory());
            foundBoob.setPublicationYear(foundBoob.getPublicationYear());
            foundBoob.setPublisherAddress(foundBoob.getPublisherAddress());
            return foundBoob;
        });
    }

    @Override
    public Book findById(Long id) {
        EntityManager em = HibernateConnection.getEm();
        return em.find(Book.class , id);
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateConnection.getEm();
        em.remove(id);
    }

    @Override
    public List<Book> findAll() {
        EntityManager em = HibernateConnection.getEm();
        return em.createQuery("from Book " , Book.class).getResultList();
    }
}
