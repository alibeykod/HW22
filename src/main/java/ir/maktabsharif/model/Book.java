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
    private List<Author> authors;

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
        private  String title;
        private  Integer publicationYear;
        private  Double price;
        private  StockStatus stockStatus;
        private  PublisherAddress publisherAddress;
        private  List<Author> authors;
        private  Category category;

        public BookBuilder title(String title){
            this.title = title;
            return this;
        }
        public BookBuilder publicationYear(Integer publicationYear){
            this.publicationYear = publicationYear;
            return this;
        }
        public BookBuilder price(Double price){
            this.price = price;
            return this;
        }
        public BookBuilder stockStatus(StockStatus stockStatus){
            this.stockStatus = stockStatus;
            return this;
        }
        public BookBuilder publisherAddress(PublisherAddress publisherAddress){
            this.publisherAddress  = publisherAddress;
            return this;
        }
        public BookBuilder category(Category category){
            this.category = category;
            return this;
        }

        public Book build() {
            return new Book(this);
        }
    }

    public void addAuthor(Author author) {
        authors.add(author);
        author.setBooks(List.of(this));
    }
    public void setAuthors(List<Author> authors){
        this.authors = authors;
    }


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
