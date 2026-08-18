package ir.maktabsharif.model;

import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private Date birthDate;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "profile_id" )
    private AuthorProfile profile;

    @ManyToMany(mappedBy = "authors")
    private List<Book> books;

    public Author(String name, Date birthDate, AuthorProfile profile, List<Book> books) {
        this.name = name;
        this.birthDate = birthDate;
        this.profile = profile;
        this.books = books;
    }

    public Author(String name, Date birthDate, AuthorProfile profile) {
        this.name = name;
        this.birthDate = birthDate;
        this.profile = profile;
    }

    public Author() {
    }

    public void addBook(Book book){
        books.add(book);
        book.setAuthors(List.of(this));
    }

    private void setBook(List<Book> authors){
        this.books = books;
    }
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public AuthorProfile getProfile() {
        return profile;
    }

    public void setProfile(AuthorProfile authorProfile) {
        this.profile = profile;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", profile=" + profile +
                ", books=" + books +
                '}';
    }
}

