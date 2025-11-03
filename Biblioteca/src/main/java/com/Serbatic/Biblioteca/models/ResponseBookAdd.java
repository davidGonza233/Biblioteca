package com.Serbatic.Biblioteca.models;

public class ResponseBookAdd {
    public static final String TYPE = "SUCCEED";
    public static final String FAIL = "FAIL";
    public static final String EXIST = "EXIST";
    private Book book;
    private String result = TYPE;


    public ResponseBookAdd() {

    }

    public ResponseBookAdd(Book book, String result) {
        this.book = book;
        this.result = result;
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
