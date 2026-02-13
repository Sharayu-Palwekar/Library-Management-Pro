package com.library.librarymanager.controller;

import com.library.librarymanager.service.LibraryService;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/library")
public class LibraryController {

    private LibraryService libraryService;

    @PatchMapping("/borrow/{bookName}/{studentName}")
    public String borrowBook(@RequestParam String bookName, @RequestParam String studentName) {
        try {
            libraryService.borrowBook(bookName, studentName);
            return "Book borrowed successfully";
        } catch (Exception e) {
            return "Failed to borrow book: " + e.getMessage();
        }
    }

    @PatchMapping("/return/{bookName}/{studentName}")
    public String returnBook(@RequestParam String bookName, @RequestParam String studentName) {
        try {
            libraryService.returnBook(bookName, studentName);
            return "Book borrowed successfully";
        } catch (Exception e) {
            return "Failed to borrow book: " + e.getMessage();
        }
    }
//    TODO: 1. Borrow a book
//      2. Return a book
//      3. Get all borrowed books

}
