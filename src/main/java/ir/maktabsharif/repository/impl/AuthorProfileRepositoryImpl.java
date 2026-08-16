package ir.maktabsharif.repository.impl;

import ir.maktabsharif.model.AuthorProfile;
import ir.maktabsharif.repository.AuthorProfileRepository;
import ir.maktabsharif.util.HibernateConnection;
import jakarta.persistence.EntityManager;

import java.util.List;

public class AuthorProfileRepositoryImpl implements AuthorProfileRepository {
    @Override
    public AuthorProfile save(AuthorProfile authorProfile) {
        return HibernateConnection.inTxReturn(entityManager -> {
            entityManager.persist(authorProfile);
            return authorProfile;
        });
    }

    @Override
    public AuthorProfile update(AuthorProfile authorProfile) {
        return HibernateConnection.inTxReturn(entityManager -> {
            AuthorProfile foundAuthorProfile = entityManager.find(AuthorProfile.class , authorProfile.getId());
                foundAuthorProfile.setBio(foundAuthorProfile.getBio());
                foundAuthorProfile.setWebsite(foundAuthorProfile.getWebsite());
                foundAuthorProfile.setAuthor(foundAuthorProfile.getAuthor());
                return foundAuthorProfile;
        });
    }

    @Override
    public AuthorProfile findById(Long id) {
        EntityManager em = HibernateConnection.getEm();
        return em.find(AuthorProfile.class , id);
    }

    @Override
    public void delete(Long id) {
        EntityManager em = HibernateConnection.getEm();
        em.remove(id);
    }

    @Override
    public List<AuthorProfile> findAll() {
        EntityManager em = HibernateConnection.getEm();
        return em.createQuery("from AuthorProfile " , AuthorProfile.class).getResultList();
    }
}
