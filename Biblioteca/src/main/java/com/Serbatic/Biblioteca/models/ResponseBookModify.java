package com.Serbatic.Biblioteca.models;

public class ResponseBookModify {

    public static final String RESULT = "SUCCEED";
    public static final String FAIL = "FAIL";
    public static Book bookBefore;
    public static Book book;
    private String result = RESULT;

    public ResponseBookModify() {
    }

    public ResponseBookModify(Book bookBefore, Book book, String result) {
        this.bookBefore = bookBefore;
        this.book = book;
        this.result = result;
    }

    public Book getBookBefore() {
        return bookBefore;
    }

    public void setBookBefore(Book bookBefore) {
        this.bookBefore = bookBefore;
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

    public void setResult(String result) {
        this.result = result;
    }
}
