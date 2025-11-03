package com.Serbatic.Biblioteca.controllers;

import com.Serbatic.Biblioteca.models.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;

@RestController
public class ModifyController {

    // Modificar un libro con todos los parametros
    @PutMapping("/modify/{isbn}")
    public ResponseBookModify ModifyController(@RequestParam String title, @RequestParam String author, @PathVariable String isbn, @RequestParam int amount, @RequestParam LocalDate date) {

        Library myLibrary = new Library(new HashSet<>());

        myLibrary = myLibrary.readBooksJson();

        ResponseBookModify responseBookModify = new ResponseBookModify();


        // Formatear a dd/MM/yyyy
        String finalDate = date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        // Verificar si el ISBN ya existe
        boolean exist = !myLibrary.searchIsbn(isbn).isEmpty();

        if (!exist) {
            // Si no existe FAIL, no se puede modificar

            responseBookModify.setResult(ResponseBookModify.FAIL);
            return responseBookModify;
        } else {
            // Hay que hacer esto porque si pasas el original te pasa el mismo libro del catalogo y te lo muestra los dos iguales
            Book original = myLibrary.searchIsbn(isbn).get(0);
            Book before = new Book(original.getTitle(), original.getAuthor(), original.getIsbn(),
                    original.getPublicationDate(), original.getAmount());

            responseBookModify.setBookBefore(before);
            // Modificar libro
            boolean modified = myLibrary.modifyBook(title, author, isbn, amount, finalDate);
            responseBookModify.setBook(myLibrary.searchIsbn(isbn).get(0));
            if (!modified) {
                responseBookModify.setResult(ResponseBookModify.FAIL);
            }
            return responseBookModify;

        }


    }
}
