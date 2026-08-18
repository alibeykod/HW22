package ir.maktabsharif.repository;

import ir.maktabsharif.model.Author;
import ir.maktabsharif.model.AuthorProfile;
import ir.maktabsharif.model.Book;
import ir.maktabsharif.model.Category;

public class RepositoryFactory {
        public static <T> BaseRepositoryImpl<T , Long> getRepository(Class<T> entityClass) {
            if (entityClass.equals(Book.class)) {
                return (BaseRepositoryImpl<T, Long>) new BookRepositoryImpl(Book.class );
            } else if (entityClass.equals(Author.class)) {
                return (BaseRepositoryImpl<T , Long>) new AuthorRepositoryImpl(Author.class);
            } else if (entityClass.equals(Category.class)) {
                return (BaseRepositoryImpl<T , Long>) new CategoryRepositoryImpl(Category.class);
            }
            else if (entityClass.equals(AuthorProfile.class)){
                return (BaseRepositoryImpl<T, Long>) new AuthorProfileRepositoryImpl(AuthorProfile.class);
            }
            throw new RuntimeException("Repository not implemented for " + entityClass.getSimpleName());
        }
    }


