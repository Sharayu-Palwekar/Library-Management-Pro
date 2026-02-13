package com.library.librarymanager.controller;

import com.library.librarymanager.model.Books;
import com.library.librarymanager.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/books")
public class BooksController {

    @Autowired
    private LibraryService libraryService;

    /**
     * Add a new book to the library
     * POST /api/books/add
     */
    @RequestMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllBooks() {
        try{
            List<Books> listOfBooks = libraryService.viewAllBooks();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "All library books");
            response.put("books", listOfBooks);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to view all books: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        }
    }

    @RequestMapping("/search/{id}")
    public ResponseEntity<Map<String, Object>> getBookById(@RequestParam Integer id) {
        try{
           Books book = libraryService.searchBookById(id);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Book found");
            response.put("book", book);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to view search book: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        }
    }

    @RequestMapping("/search/{title}")
    public ResponseEntity<Map<String, Object>> getBookByTitle(@RequestParam String title) {
        try{
            Books book = libraryService.searchBookByTitle(title);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Book found");
            response.put("book", book);
            return ResponseEntity.ok(response);
        } catch (Exception e){
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to view search book: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);

        }
    }

    @RequestMapping("/available")
    public ResponseEntity<Map<String, Object>> getAvailableBooks() {
        try {
            List<Books> listOfBooks = libraryService.getAvailableBooks();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Available books in library");
            response.put("books", listOfBooks);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to view available books: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @RequestMapping("/unavailable")
    public ResponseEntity<Map<String, Object>> getUnavailableBooks() {
        try {
            List<Books> listOfBooks = libraryService.getUnavailableBooks();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Unavailable/Occupied books in library");
            response.put("books", listOfBooks);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to view unavailable books: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    // How to convert Map<String, Object> bookData to Books object?
    @PostMapping("/add")
    public ResponseEntity<Map<String,Object>> addBook(@RequestBody Books bookData) {
        try {
            Books book = libraryService.addBook(bookData);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Book added successfully");
            response.put("book", book);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to add book: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<Map<String,Object>> updateBook(@RequestParam int id,@RequestBody Map<String, Object> bookData) {
        try {
            Books book = libraryService.updateBookDetails(id, bookData);
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Book updated successfully");
            response.put("book", book);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to update book: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String,Object>> deleteBook(@RequestParam Integer id) {
        try {
            libraryService.deleteBook(id);
            Map<String,Object> response = new HashMap<>();
            response.put("message", "Book deleted successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            Map<String, Object> response = new HashMap<>();
            response.put("error", "Failed to delete book: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
    }


    /*  TODO:
            1. Get all books
            2. Get book by id
            3. Get book by title
            4. Get available books
            5. Get unavailable books
            6. Add a new book
            7. Update book details
            8. Delete a book
     */
}
