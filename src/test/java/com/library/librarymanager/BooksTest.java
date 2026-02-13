package com.library.librarymanager;

import com.library.librarymanager.model.Books;
import com.library.librarymanager.repository.BooksRepository;
import com.library.librarymanager.repository.StudentRepository;
import com.library.librarymanager.service.LibraryService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BooksTest {

    @Test
    public void testBooks() {
        // Create a new Books object
        Books book = new Books();

        // Set the properties of the book
        book.setBookId(1);
        book.setTitle("The Great Gatsby");
        book.setAuthor("F. Scott Fitzgerald");


        // Assert that the properties are set correctly
        assert(book.getBookId() == 1);
        assert(book.getTitle().equals("The Great Gatsby"));
        assert(book.getAuthor().equals("F. Scott Fitzgerald"));

    }

    @Test
    public void testGroupByAuthor() {
        // Create multiple Books objects
        Books book1 = new Books(1, "The Great Gatsby", "F. Scott Fitzgerald", true);
        Books book2 = new Books(2, "Tender Is the Night", "F. Scott Fitzgerald", true);
        Books book3 = new Books(3, "To Kill a Mockingbird", "Harper Lee", true);

        // Group books by author

//        BooksRepository booksRepository;
//        StudentRepository studentRepository ;
//
//        LibraryService libraryService = new LibraryService(booksRepository, studentRepository);
//        libraryService.groupByAuthor();

        // Assert that the grouping is correct
//        assert(libraryService.groupByAuthor().get("F. Scott Fitzgerald").size() == 2);
//        assert(libraryService.groupByAuthor().get("Harper Lee").size() == 1);
    }
}
