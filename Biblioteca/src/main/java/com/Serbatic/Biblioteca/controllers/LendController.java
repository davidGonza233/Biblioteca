package com.Serbatic.Biblioteca.controllers;

import com.Serbatic.Biblioteca.models.*;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import java.util.HashSet;

@RestController
public class LendController {

    // Modificar un libro con todos los parametros
    @PutMapping("/lend/{isbn}")
    public String LendController(@PathVariable String isbn, @RequestParam int amount) {

        Library myLibrary = new Library(new HashSet<>());

        myLibrary = myLibrary.readBooksJson();



        // Verificar si el ISBN ya existe
        boolean exist = !myLibrary.searchIsbn(isbn).isEmpty();

        if (!exist) {
            // Si no existe FAIL, no se puede modificar


            return myLibrary.lendBook(isbn);
        } else {
          return myLibrary.lendBook(isbn,amount);

        }


    }
}
