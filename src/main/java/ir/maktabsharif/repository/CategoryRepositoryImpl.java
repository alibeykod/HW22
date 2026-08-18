package ir.maktabsharif.repository;

import ir.maktabsharif.model.Category;

public class CategoryRepositoryImpl extends BaseRepositoryImpl<Category ,Long>{
    public CategoryRepositoryImpl(Class<Category> entityClass) {
        super(entityClass);
    }
}
