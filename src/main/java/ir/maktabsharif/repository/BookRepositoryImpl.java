package ir.maktabsharif.repository;

import ir.maktabsharif.model.Book;

public class BookRepositoryImpl extends BaseRepositoryImpl<Book , Long>{
    public BookRepositoryImpl(Class<Book> entityClass) {
        super(entityClass);
    }
}
