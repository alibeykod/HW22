package ir.maktabsharif.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private Integer publicationYear;

    @Column(nullable = false)
    private Double price;

    @Enumerated(EnumType.STRING)
    private StockStatus stockStatus;

    @Embedded
    private PublisherAddress publisherAddress;

    @ManyToMany
    @JoinTable(name = "author_book")
    private List<Author> authors;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Book(String title, Integer publicationYear, Double price, StockStatus stockStatus, PublisherAddress publisherAddress, List<Author> authors, Category category) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.price = price;
        this.stockStatus = stockStatus;
        this.publisherAddress = publisherAddress;
        this.authors = authors;
        this.category = category;
    }

    public Book(String title, Integer publicationYear, Double price, StockStatus stockStatus, PublisherAddress publisherAddress) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.price = price;
        this.stockStatus = stockStatus;
        this.publisherAddress = publisherAddress;
    }

    public Book() {
    }

    public void addAuthor(Author author){
        authors.add(author);
        author.setBooks(List.of(this));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(Integer publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public StockStatus getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(StockStatus stockStatus) {
        this.stockStatus = stockStatus;
    }

    public PublisherAddress getPublisherAddress() {
        return publisherAddress;
    }

    public void setPublisherAddress(PublisherAddress publisherAddress) {
        this.publisherAddress = publisherAddress;
    }

    public List<Author> getAuthors() {
        return authors;
    }

    public void setAuthors(List<Author> authors) {
        this.authors = authors;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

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
