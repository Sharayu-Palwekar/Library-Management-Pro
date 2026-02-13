package com.library.librarymanager.model;

import jakarta.persistence.*;


@Entity
@Table(name = "books", uniqueConstraints = {@UniqueConstraint(name = "unique_books_constraint", columnNames = {"title", "author"})})
public class Books {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookId;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "author", nullable = false)
    private String author;

//    @Column(name = "availability")
    private Boolean isAvailable;

    @Column(name = "borrowed_by", nullable = true)
    private Integer borrowedByStudentId;

    @ManyToOne // because a book can only be borrowed by one student at a time but a student can borrow multiple books
    @JoinColumn(name = "borrowed_by", referencedColumnName = "studentId", insertable = false, updatable = false) // this is the foreign key column that references the studentId in the Student table
    private Student student;

    public Books() {
    }

    public Books(Integer bookId, String title, String author, Boolean isAvailable) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isAvailable = isAvailable;
    }

    public Integer getBookId() {
        return bookId;
    }

    public void setBookId(Integer bookId) {
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    @Override
    public String toString() {
        return "Books{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isAvailable=" + isAvailable +
                '}';
    }
}

