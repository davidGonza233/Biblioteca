package com.Serbatic.Biblioteca.controllers;

import com.Serbatic.Biblioteca.models.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;

@RestController
public class AddController {

    // Añadir libros con todos parametros
    @PostMapping("/add")
    public ResponseBookAdd AddController(@RequestParam String title, @RequestParam String author, @RequestParam String isbn, @RequestParam int amount, @RequestParam LocalDate date) {

        Library myLibrary = new Library(new HashSet<>());

        myLibrary = myLibrary.readBooksJson();

        ResponseBookAdd responseBookAdd = new ResponseBookAdd();


        // Formatear a dd/MM/yyyy
        String finalDate = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        // Verificar si el ISBN ya existe
        boolean exist = !myLibrary.searchIsbn(isbn).isEmpty();

        if (exist) {
            // No agregar, marcar que ya existe
            responseBookAdd.setBook(new Book(title, author, isbn, date, amount));
            responseBookAdd.setResult(ResponseBookAdd.EXIST);
            return responseBookAdd;
        } else {
            // Agregar libro
            boolean added = myLibrary.addBookBegin(title, author, isbn, finalDate, amount);
            responseBookAdd.setBook(new Book(title, author, isbn, date, amount));
            if (added) {
                myLibrary.saveLibraryToJson();
                return responseBookAdd;
            } else {
                responseBookAdd.setResult(ResponseBookAdd.FAIL);
                return responseBookAdd;
            }
        }


    }
}
