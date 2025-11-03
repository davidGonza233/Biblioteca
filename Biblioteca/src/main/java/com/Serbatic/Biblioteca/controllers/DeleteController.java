package com.Serbatic.Biblioteca.controllers;

import com.Serbatic.Biblioteca.models.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;


@RestController
public class DeleteController {

    //Eliminar libros segun el isbn
    @DeleteMapping("/delete/{isbn}")
    public ResponseBookDelete DeleteController(@PathVariable String isbn) {

        Library myLibrary = new Library(new HashSet<>());

        myLibrary = myLibrary.readBooksJson();

        ResponseBookDelete responseBookDelete = new ResponseBookDelete();


        // Verificar si el ISBN ya existe
        boolean exist = !myLibrary.searchIsbn(isbn).isEmpty();

        if (!exist) {
            // No existe, no se puede eliminar
            responseBookDelete.setResult(ResponseBookDelete.FAIL);
            return responseBookDelete;
        } else {
            // Si existe elimina el libro
            responseBookDelete.setBook(myLibrary.searchIsbn(isbn).get(0));
            boolean deleted = myLibrary.deleteBook(isbn);

            if (!deleted) {

                responseBookDelete.setResult(ResponseBookDelete.FAIL);
            }

            return responseBookDelete;

        }


    }
}
