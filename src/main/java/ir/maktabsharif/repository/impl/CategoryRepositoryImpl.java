package ir.maktabsharif.repository.impl;

import ir.maktabsharif.model.Category;
import ir.maktabsharif.repository.CategoryRepository;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.List;

public class CategoryRepositoryImpl implements CategoryRepository {
    @Override
    public Category save(Category category) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.persist(category);
            return category;
        });
    }

    @Override
    public Category update(Category category) {
        return HibernateConnection.inTxReturn(entityManager -> {
            Category foundCategory = entityManager.find(Category.class , category.getId());

            foundCategory.setName(foundCategory.getName());
            foundCategory.setBooks(foundCategory.getBooks());

            return foundCategory;
        });
    }

    @Override
    public Category findById(Long id) {
        EntityManager em = HibernateConnection.getEm();
        return em.find(Category.class , id);
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateConnection.getEm();
        em.remove(id);
    }

    @Override
    public List<Category> findAll() {
        EntityManager em = HibernateConnection.getEm();
        return em.createQuery("from Category " , Category.class).getResultList();
    }
}
