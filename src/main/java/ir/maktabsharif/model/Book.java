package ir.maktabsharif.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private final String title;

    @Column(nullable = false)
    private final Integer publicationYear;

    @Column(nullable = false)
    private final Double price;

    @Enumerated(EnumType.STRING)
    private final StockStatus stockStatus;

    @Embedded
    private final PublisherAddress publisherAddress;

    @ManyToMany
    @JoinTable(name = "author_book")
    private final List<Author> authors;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private final Category category;

    private Book(BookBuilder builder) {
        this.id = null;
        this.title = builder.title;
        this.publicationYear = builder.publicationYear;
        this.price = builder.price;
        this.stockStatus = builder.stockStatus;
        this.publisherAddress = builder.publisherAddress;
        this.authors = builder.authors;
        this.category = builder.category;
    }

    protected Book() {
        this.title = null;
        this.publicationYear = null;
        this.price = null;
        this.stockStatus = null;
        this.publisherAddress = null;
        this.authors = null;
        this.category = null;
    }

    public static class BookBuilder {
        private final String title;
        private final Integer publicationYear;
        private final Double price;
        private final StockStatus stockStatus;
        private final PublisherAddress publisherAddress;
        private final List<Author> authors;
        private final Category category;

        public BookBuilder(String title, Integer publicationYear, Double price,
                           StockStatus stockStatus, PublisherAddress publisherAddress , List<Author> authors ,Category category ) {
            this.title = title;
            this.publicationYear = publicationYear;
            this.price = price;
            this.stockStatus = stockStatus;
            this.publisherAddress = publisherAddress;
            this.authors = authors;
            this.category = category;
        }


        public Book build() {
            return new Book(this);
        }
    }

    // ---------- متدهای موجود ----------
    public void addAuthor(Author author) {
        authors.add(author);
        author.setBooks(List.of(this));
    }

    // getter ها و toString همینطور باقی میمونن
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public Integer getPublicationYear() { return publicationYear; }
    public Double getPrice() { return price; }
    public StockStatus getStockStatus() { return stockStatus; }
    public PublisherAddress getPublisherAddress() { return publisherAddress; }
    public List<Author> getAuthors() { return authors; }
    public Category getCategory() { return category; }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", price=" + price +
                ", stockStatus=" + stockStatus +
                ", publisherAddress=" + publisherAddress +
                ", authors=" + authors +
                ", category=" + category +
                '}';
    }
}
