package com.Serbatic.Biblioteca.controllers;

import com.Serbatic.Biblioteca.models.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Objects;


@RestController
public class FoundController {

    //Buscar libros segun los parametros de titulo o autor, o los dos
    @GetMapping("/found")
    public ResponseBookSearch FoundController(@RequestParam(required = false) String title, @RequestParam(required = false) String author) {

        Library myLibrary = new Library(new HashSet<>());

        myLibrary = myLibrary.readBooksJson();

        // Inicializa todos los arrays
        ArrayList<Book> foundAuthorList = new ArrayList<>();
        ArrayList<Book> foundTitleList = new ArrayList<>();
        ArrayList<Book> foundList = new ArrayList<>();
        ArrayList<Book> coincidenciasList = new ArrayList<>();
        ResponseBookSearch responseBookSearch = new ResponseBookSearch();


        // Cuando el autor no esta
        if (author == null) {

            if (title != null && !title.isBlank()) {
                foundTitleList = myLibrary.searchTitle(title);
                foundList.addAll(foundTitleList);
                if (!foundTitleList.isEmpty()) {
                    responseBookSearch.setNumberTitle(foundTitleList.size());
                }
            }

            responseBookSearch.setBookList(foundList);
            responseBookSearch.setNumberBooks(foundTitleList.size());
            return responseBookSearch;

            // Cuando el tiutlo no esta
        } else if (title == null) {

            if (author != null && !author.isBlank()) {
                foundAuthorList = myLibrary.searchAuthor(author);
                foundList.addAll(foundAuthorList);
                if (!foundAuthorList.isEmpty()) {
                    responseBookSearch.setNumberAuthor(foundAuthorList.size());
                }
            }

            responseBookSearch.setBookList(foundAuthorList);
            responseBookSearch.setNumberBooks(foundList.size());
            return responseBookSearch;

            // Cuando estan los dos campos
        } else {
            // Si estan blancos
            if (title.isBlank() && author.isBlank()) {
                responseBookSearch.setBookList(myLibrary.listBooks());
                responseBookSearch.setNumberBooks(myLibrary.listBooks().size());
                return responseBookSearch;
            } else {
                // Si el titulo esta blanco
                if (!title.isBlank()) {
                    foundTitleList = myLibrary.searchTitle(title);
                }
                //Si el autor esta blanco
                if (!author.isBlank()) {
                    foundAuthorList = myLibrary.searchAuthor(author);
                }

                // Comparación de los dos arraylist
                for (Book t : foundTitleList) {
                    for (Book a : foundAuthorList) {
                        if (Objects.equals(t, a)) {
                            coincidenciasList.add(t);
                        }
                    }
                }

                if (!coincidenciasList.isEmpty()) {
                    // Si hay coincidencias de busqueda
                    responseBookSearch.setBookList(coincidenciasList);
                    responseBookSearch.setNumberBooks(coincidenciasList.size());

                    return responseBookSearch;
                } else {
                    // Si no hay coincidencias de busqueda
                    // Te devuelve las busquedas individuales del titulo y autor en un mismo array

                    if (!title.isBlank() && !foundTitleList.isEmpty()) {
                        foundList.addAll(foundTitleList);

                        responseBookSearch.setNumberTitle(foundTitleList.size());
                    }

                    if (!author.isBlank() && !foundAuthorList.isEmpty()) {
                        foundList.addAll(foundAuthorList);

                        responseBookSearch.setNumberAuthor(foundAuthorList.size());

                    }
                    responseBookSearch.setBookList(foundList);
                    responseBookSearch.setSearchType(ResponseBookSearch.PARTIAL);
                    responseBookSearch.setNumberBooks(foundAuthorList.size() + foundTitleList.size());

                    return responseBookSearch;
                }
            }
        }


    }

}


