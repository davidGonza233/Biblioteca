package com.Serbatic.Biblioteca.models;

import com.Serbatic.Biblioteca.utils.utils;
import com.google.gson.*;

import java.io.*;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

import static com.Serbatic.Biblioteca.utils.utils.*;


public class Library {
    public Set<Book> catalog;

    public Library(Set<Book> catalog) {
        this.catalog = catalog;
    }

    // Añade libro recibiendo y validando los datos tambien si el libro esta repetido por el isbn te permite añadir cantidad
    public boolean addBook(String title, String author, String isbn, int amount, LocalDate date) {

        // Añadir título
        if (title.isBlank()) {
            System.out.println("Error: El título está vacío.");
            return false;
        }

// Añadir autor
        if (author.isBlank()) {
            System.out.println("Error: El autor está vacío.");
            return false;
        }

// Añadir ISBN
        if (isbn.isBlank() || !checkIsbn(isbn)) {
            System.out.println("Error: ISBN vacío o inválido.");
            return false;
        }

// Cantidad
        if (amount <= 0) {
            System.out.println("Error: La cantidad debe ser mayor que 0.");
            return false;
        }

// Añadir fecha
        if (!checkDate(date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))) {
            System.out.println("Error: Fecha inválida.");
            return false;
        }


        Book book = new Book(title, author, isbn, date, amount);
        catalog.add(book);
        System.out.println("Libro añadido correctamente");

        return true;

    }

    // Añade libro recibiendo y validando los datos para añadir los datos del archivo csv
    public boolean addBookBegin(String title, String author, String isbn, String publicationDate, int amount) {
        boolean bookComplete = true;

        if (title == null || title.trim().isEmpty()) {

            bookComplete = false;
            System.out.println("titulo mal");
        }
        if (author == null || author.trim().isEmpty()) {

            bookComplete = false;
            System.out.println("autor mal");

        }
        if (isbn == null || isbn.trim().isEmpty()) {


            bookComplete = false;
            System.out.println("isbn mal");

        } else {


            //libro ya añadido
            if (catalog.contains(new Book("default", "defautl", isbn.replaceAll("-", ""), null, null))) {
                bookComplete = false;
                System.out.println("libro ya existente ");


            }
            if (!checkIsbn(isbn)) {
                bookComplete = false;
                System.out.println("isbn  mal");
            }

        }

        if (publicationDate == null || publicationDate.trim().isEmpty() || !checkDateBegin(publicationDate)) {
            bookComplete = false;
            System.out.println("fecha mal");
        }


        if (amount < 0) {
            bookComplete = false;
            System.out.println("cantidad mal");
        }

        if (bookComplete) {
            Book book = new Book(title, author, isbn, LocalDate.parse(publicationDate, DateTimeFormatter.ofPattern("dd/MM/yyyy")), amount);

            catalog.add(book);

        } else {
            System.out.println(bookComplete);
            System.out.println(
                    "   -Libro no añadido:\n" +
                            "Título: " + title + "\n" +
                            "Autor: " + author + "\n" +
                            "ISBN: " + isbn + "\n" +
                            "Fecha de publicación: " + publicationDate + "\n" +
                            "Cantidad: " + amount
            );
        }

        return bookComplete;
    }

    // Borra libro segun el isbn
    public boolean deleteBook(String isbnFound) {

        Book bookDelete = new Book();
        for (Book book : catalog) {
            if (book.getIsbn().equals(isbnFound.trim())) {
                bookDelete = book;
            }
        }
        if (bookDelete.getIsbn().isEmpty()) {
            return false;
        } else {
            catalog.remove(bookDelete);
            saveLibraryToJson();
            return true;
        }

    }

    // Muestra todos los libros con toString
    public ArrayList<Book> listBooks() {

        ArrayList<Book> list = new ArrayList<>();
        for (Book book : catalog) {

            list.add(book);


        }
        return list;
    }

    // Busqueda por titulo
    public ArrayList<Book> searchTitle(String titleFound) {


        ArrayList<Book> list = new ArrayList<>();

        for (Book book : catalog) {


            if (Normalizer.normalize(book.getTitle().toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                    .contains(Normalizer.normalize(titleFound.toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").trim())) {
                list.add(book);
            }

        }
        return list;
    }

    // Busqueda por Autor
    public ArrayList<Book> searchAuthor(String authorFound) {


        ArrayList<Book> list = new ArrayList<>();

        for (Book book : catalog) {


            if (Normalizer.normalize(book.getAuthor().toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                    .contains(Normalizer.normalize(authorFound.toLowerCase(), Normalizer.Form.NFD).replaceAll("\\p{InCombiningDiacriticalMarks}+", "").trim())) {

                list.add(book);
            }

        }
        return list;


    }

    // Busqueda por isbn
    public ArrayList<Book> searchIsbn(String isbnFound) {


        ArrayList<Book> list = new ArrayList<>();

        for (Book book : catalog) {


            if (Normalizer.normalize(book.getIsbn().toLowerCase(), Normalizer.Form.NFD).replaceAll("-", "").equals(Normalizer.normalize(isbnFound.toLowerCase(), Normalizer.Form.NFD).replaceAll("-", "").trim())) {

                list.add(book);
            }

        }
        return list;


    }

    //metodo para comprobar si el isbn es correcto
    public boolean checkIsbn(String isbnChek) {

        String isbnSinGuiones = isbnChek.replaceAll("-", "").trim();
        if (isbnSinGuiones.matches("^97[89]\\d{10}$")) {
            if (!isbnSinGuiones.equals(isbnChek)) {

                String regex = "^97[89]-\\d{1,5}-\\d{1,7}-\\d{1,7}-\\d$";

                if (!isbnChek.matches(regex)) {
                    System.out.println("    -Introdujiste un ISBN no valido, revisa los numeros");
                    return false;
                }
                return true;
            }
        } else {
            //en este apartado si quitas el valir= false te dice si lo has metido bien pero luego te lo busca igual independientemente
            //del resultado podria servir para gestio de erres de isbn en la bd
            System.out.println("    -Introdujiste un ISBN no valido no tiene 13 digitos, revisa los numero (Debe comenzar por 978 o 979)");
            return false;


        }
        return true;
    }

    // Metodo para comprobar si la fecha es correcta
    private boolean checkDateBegin(String publicationDate) {
        try {
            LocalDate date = LocalDate.parse(publicationDate.trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));


            LocalDate earliest = LocalDate.of(1950, 1, 1); // Fecha mínima permitida
            LocalDate today = LocalDate.now();             // Fecha máxima permitida

            if (date.isBefore(earliest)) {
                return false;
            }

            if (date.isAfter(today)) {
                return false;
            }

            return true; // La fecha es válida

        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Metodo para comprobar si la fecha es correcta con feedback
    private boolean checkDate(String publicationDate) {
        try {
            LocalDate date = LocalDate.parse(publicationDate.trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));


            LocalDate earliest = LocalDate.of(1950, 1, 1); // Fecha mínima permitida
            LocalDate today = LocalDate.now();             // Fecha máxima permitida

            if (date.isBefore(earliest)) {
                System.out.println("    -Fecha inválida: no puede ser anterior a 01/01/1950");
                return false;
            }

            if (date.isAfter(today)) {
                System.out.println("    -Fecha inválida: no puede ser posterior a hoy");
                return false;
            }

            return true; // La fecha es válida

        } catch (DateTimeParseException e) {
            System.out.println("    -Fecha inválida, por favor ingresala de nuevo (dd/MM/yyyy)");
            return false;
        }
    }


    public boolean modifyBook(String title, String author, String isbn, int amount, String publicationDate) {
        boolean modificado = false;

        for (Book book : catalog) {


            if (Normalizer.normalize(book.getIsbn().toLowerCase(), Normalizer.Form.NFD)
                    .replaceAll("-", "")
                    .trim()
                    .equals(Normalizer.normalize(isbn.toLowerCase(), Normalizer.Form.NFD)
                            .replaceAll("-", "")
                            .trim())) {

                if (title != null && !title.isBlank()) {
                    book.setTitle(title);
                    modificado = true;
                }
                if (author != null && !author.isBlank()) {
                    book.setAuthor(author);
                    modificado = true;
                }
                if (amount > 0) {
                    book.setAmount(amount);
                    modificado = true;
                }
                if (publicationDate != null && !publicationDate.trim().isEmpty() && checkDateBegin(publicationDate)) {

                    book.setPublicationDate(LocalDate.parse(publicationDate, DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                    modificado = true;
                }
                saveLibraryToJson();
                return modificado;
            }

        }


        return modificado;
    }

    public String lendBook(String isbn) {
        return lendBook(isbn, -1); // valor por defecto
    }

    //Prestar libros elemina de cantidad
    public String lendBook(String isbn,int amount) {


        for (Book book : catalog) {
            if (book.getIsbn().replaceAll("-", "").trim().equals(isbn.replaceAll("-", ""))) {
                System.out.println("Libro seleccionado: " + book.toString());

                if((book.getAmount() - amount)>=0 && amount>0) {
                    book.setAmount(book.getAmount() - amount);
                    saveLibraryToJson();
                    return "Prestados " + amount + " libros, quedan " + book.getAmount() + "\n";

                }else{
                    return "Cantidad invalida";

                }


            }
        }


        return "Libro no econtrado";
    }

    public String returnBook(String isbn) {
        return returnBook(isbn, -1); // valor por defecto
    }
    // Devuelve libros añade a cantidad
    public String returnBook( String isbn,int amount) {


        for (Book book : catalog) {
            if (book.getIsbn().replaceAll("-", "").trim().equals(isbn.replaceAll("-", ""))) {
                System.out.println("Libro seleccionado: " + book.toString());

                if ((Double.parseDouble(String.valueOf(book.getAmount())) + Double.parseDouble(String.valueOf(amount))) < 2147483647 && amount>0) {
                    book.setAmount(book.getAmount() + amount);
                    saveLibraryToJson();
                    return "Devueltos " + amount + " libros, quedan " + book.getAmount() + "\n";
                } else {
                    return "numero demasiado largo";

                }



            }
        }
        return "Libro no econtrado";
    }

    public void saveLibraryToJson() {


        try (Writer writer = new BufferedWriter(new FileWriter(persistencePath))) {
            JsonArray booksArray = new JsonArray();

            //crea el objeto y los añade a la lista para luego añadirlos al json

            for (Book book : catalog) {

                JsonObject obj = new JsonObject();
                obj.addProperty("title", book.getTitle());
                obj.addProperty("author", book.getAuthor());
                obj.addProperty("isbn", book.getIsbn());
                obj.addProperty("publicationDate", book.getPublicationDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                obj.addProperty("amount", book.getAmount());

                booksArray.add(obj);
            }

            // Para que quede bonito con indentación
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(booksArray, writer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Library readBooksJson() {
        Library myLibrary = new Library(new HashSet<>());

        // Leer archivo JSON y cargar libros
        try (Reader reader = new FileReader(utils.persistencePath)) {
            JsonArray booksArray = JsonParser.parseReader(reader).getAsJsonArray();
            for (JsonElement element : booksArray) {
                JsonObject b = element.getAsJsonObject();
                myLibrary.addBookBegin(
                        b.get("title").getAsString(),
                        b.get("author").getAsString(),
                        b.get("isbn").getAsString(),
                        b.get("publicationDate").getAsString(),
                        b.get("amount").getAsInt()
                );
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo JSON no encontrado.");
        } catch (IOException e) {
            e.printStackTrace();
        }
        return myLibrary;
    }
}
