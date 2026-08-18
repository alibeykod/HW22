package ir.maktabsharif.repository;

import ir.maktabsharif.model.AuthorProfile;

public class AuthorProfileRepositoryImpl extends BaseRepositoryImpl<AuthorProfile , Long>{
    public AuthorProfileRepositoryImpl(Class<AuthorProfile> entityClass) {
        super(entityClass);
    }
}
