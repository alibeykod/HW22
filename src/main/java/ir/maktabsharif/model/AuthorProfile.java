package ir.maktabsharif.model;

import jakarta.persistence.*;


@Entity
public class AuthorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String bio;
    @Column(nullable = false)
    private String website;
    @OneToOne(mappedBy = "profile")
    private Author author;

    public AuthorProfile(Long id, String bio, String website, Author author) {
        this.id = id;
        this.bio = bio;
        this.website = website;
        this.author = author;
    }

    public AuthorProfile(String bio, String website, Author author) {
        this.bio = bio;
        this.website = website;
        this.author = author;
    }

    public AuthorProfile(String bio, String website) {
        this.bio = bio;
        this.website = website;
    }

    public AuthorProfile() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Profile{" +
                "id=" + id +
                ", bio='" + bio + '\'' +
                ", website='" + website + '\'' +
                ", author=" + author +
                '}';
    }
}

