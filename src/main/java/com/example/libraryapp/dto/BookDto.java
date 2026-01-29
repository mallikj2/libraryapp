package com.example.libraryapp.dto;

public class BookDto {

    private Long bookId;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private String publisher;
    private Long categoryId;

    public BookDto() {

    }

    public BookDto(Long bookId) {
        this.bookId = bookId;
    }

    public BookDto(String title, String author, String isbn, int publicationYear, String publisher, Long categoryId) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.publisher = publisher;
        this.categoryId = categoryId;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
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

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public Long getCategoryId() {
        return categoryId;
    }
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public Long getBookId() {
        return  bookId;
    }

    public void setBookId(Long bookId) {
        this.bookId = bookId;
    }
}
