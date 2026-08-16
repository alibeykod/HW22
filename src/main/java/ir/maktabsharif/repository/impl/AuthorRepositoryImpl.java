package ir.maktabsharif.repository.impl;

import ir.maktabsharif.model.Author;
import ir.maktabsharif.repository.AuthorRepository;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.List;

public class AuthorRepositoryImpl implements AuthorRepository {
    @Override
    public Author save(Author author) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.persist(author);
            return author;
        });
    }

    @Override
    public Author update(Author author) {
        return HibernateConnection.inTxReturn(entityManager -> {
            Author oldAuthor = entityManager.find(Author.class , author.getId());

            oldAuthor.setName(oldAuthor.getName());
            oldAuthor.setBirthDate(oldAuthor.getBirthDate());
            oldAuthor.setProfile(oldAuthor.getProfile());
            oldAuthor.setBooks(oldAuthor.getBooks());

            return oldAuthor;
        });
    }

    @Override
    public Author findById(Long id) {
        EntityManager em = HibernateConnection.getEm();
        return em.find(Author.class , id);
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateConnection.getEm();
        em.remove(id);
    }

    @Override
    public List<Author> findAll() {
        EntityManager em = HibernateConnection.getEm();
        return em.createQuery("from Author " ,Author.class ).getResultList();
    }
}
