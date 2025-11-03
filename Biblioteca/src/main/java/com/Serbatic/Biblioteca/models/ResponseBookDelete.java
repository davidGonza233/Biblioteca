package com.Serbatic.Biblioteca.models;

public class ResponseBookDelete {
    public static final String RESULT = "SUCCEED";
    public static final String FAIL = "FAIL";
    private Book book;
    private String result = RESULT;

    public ResponseBookDelete() {

    }

    public ResponseBookDelete(Book book, String searchType) {
        this.book = book;
        this.result = searchType;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String searchType) {
        this.result = searchType;
    }
}
