package ir.maktabsharif;

import ir.maktabsharif.model.Book;
import ir.maktabsharif.model.Category;
import ir.maktabsharif.repository.RepositoryFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

public class TestRepository {
    @Test
    public void shouldBePersistCategoryAndBookTogether(){
        Category category = new Category("IT");
        Book book1 = new Book.BookBuilder()
            .category(category)
            .title("cleanCode")
            .price(550.0)
            .build();
        category.setBooks(List.of(book1));
        category.getBooks().add(book1);

        var categoryRepo = RepositoryFactory.getRepository(Category.class);

        categoryRepo.save(category);

        Assertions.assertNotNull(category.getId(), "Category should have an ID after save");
        Assertions.assertNotNull(book1.getId(), "Book should be saved automatically due to CascadeType.PERSIST");

    }
}
