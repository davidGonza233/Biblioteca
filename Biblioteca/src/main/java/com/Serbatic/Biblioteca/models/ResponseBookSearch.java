package com.Serbatic.Biblioteca.models;


import com.fasterxml.jackson.annotation.JsonInclude;


import java.util.ArrayList;

// Para que no incluya en el json los valores que son nulos
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ResponseBookSearch {
    public static final String TYPE = "COMPLETE";
    public static final String PARTIAL = "PARTIAL";
    private ArrayList<Book> bookList;
    private String searchType = TYPE;

    // El integer es porque int no deja meter null pero integer si
    private Integer NumberTitle;
    private Integer NumberAuthor;
    private int NumberBooks = 0;

    public ResponseBookSearch() {
    }

    public ResponseBookSearch(ArrayList<Book> bookList, String searchType, Integer numberTitle, Integer numberBooks, int numberAuthor) {
        this.bookList = bookList;
        this.searchType = searchType;
        NumberTitle = numberTitle;
        NumberBooks = numberBooks;
        NumberAuthor = numberAuthor;
    }

    public String getSearchType() {
        return searchType;
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }

    public ArrayList<Book> getBookList() {
        return bookList;
    }

    public void setBookList(ArrayList<Book> bookList) {
        this.bookList = bookList;
    }

    public Integer getNumberTitle() {
        return NumberTitle;
    }

    public void setNumberTitle(Integer numberTitle) {
        NumberTitle = numberTitle;
    }

    public Integer getNumberAuthor() {
        return NumberAuthor;
    }

    public void setNumberAuthor(Integer numberAuthor) {
        NumberAuthor = numberAuthor;
    }

    public int getNumberBooks() {
        return NumberBooks;
    }

    public void setNumberBooks(int numberBooks) {
        NumberBooks = numberBooks;
    }
}
