package com.sqlchallenges.sqljpachallenges.model.miniProjet;

import jakarta.persistence.*;

import javax.xml.crypto.Data;
import java.util.Date;

@Entity
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
     private Long id;
    private String title;
    private  String isbn;
    private String description;
    private Date datePublication;

    @Enumerated
    private GenreBook genre;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;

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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDatePublication() {
        return datePublication;
    }

    public void setDatePublication(Date datePublication) {
        this.datePublication = datePublication;
    }

    public GenreBook getGenre() {
        return genre;
    }

    public void setGenre(GenreBook genre) {
        this.genre = genre;
    }
}
