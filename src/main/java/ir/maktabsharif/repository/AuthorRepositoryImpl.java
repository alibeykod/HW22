package ir.maktabsharif.repository;

import ir.maktabsharif.model.Author;

public class AuthorRepositoryImpl extends BaseRepositoryImpl<Author ,Long>{
    public AuthorRepositoryImpl(Class<Author> entityClass) {
        super(entityClass);
    }
}
