package com.library.librarymanager.service;

import com.library.librarymanager.model.Books;
import com.library.librarymanager.model.Student;
import com.library.librarymanager.repository.BooksRepository;
import com.library.librarymanager.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class LibraryService {

    @Autowired
    private final BooksRepository bookRepository;
    @Autowired
    private final StudentRepository studentRepository;

    public LibraryService(BooksRepository bookRepository, StudentRepository studentRepository) {
        this.bookRepository = bookRepository;
        this.studentRepository = studentRepository;
    }


    public List<Object[]> groupByAuthor() {
        for (Object[] result : bookRepository.countEachAuthorBooks()) {
            String author = (String) result[0];
            Long count = (Long) result[1];
            System.out.println("Author: " + author + ", Count: " + count);
        }
        return bookRepository.countEachAuthorBooks();
    }

    public List<Books> viewAllBooks() {
         return bookRepository.findAll();
    }

    public Books searchBookById(Integer id) {
        return bookRepository.findByBookId(id);
    }

    public Books searchBookByTitle(String title) {
        return bookRepository.findByTitleIgnoreCase(title);

    }

    public List<Books> getAvailableBooks() {
        return bookRepository.findByIsAvailableTrue();
    }

    public List<Books> getUnavailableBooks() {
        return bookRepository.findByIsAvailableFalse();
    }

    public Books addBook(Books book) {
        return bookRepository.save(book);
    }

    public Books updateBookDetails(int id, Map<String,Object> updated) {
        Optional<Books> optionalBook= bookRepository.findById(id);
        if(optionalBook.isPresent()){
            Books book1 = optionalBook.get();
            if (updated.containsKey("title")){
                book1.setTitle(updated.get("title").toString());
            }
            if (updated.containsKey("author")){
                book1.setAuthor(updated.get("author").toString());
            }
            if (updated.containsKey("isAvailable")){
                book1.setAvailable((Boolean)updated.get("isAvailable"));
            }
            return bookRepository.save(book1);
            }
        return null;
        }


    public void deleteBook(Integer id) {
        Books book = bookRepository.findByBookId(id);
        if (book != null) {
            bookRepository.deleteById(id);
        }
    }

    public List<Student> getAllStudents() {
            return studentRepository.findAll();
        }


    public Student getStudentById(int id) {
        return studentRepository.findByStudentId(id);
    }

    public Student getStudentByName(String name) {
        return studentRepository.findByNameIgnoreCase(name);
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudentDetails(int id, Map<String,Object> updated) {
        Student student = studentRepository.findByStudentId(id);
        if(student != null){
            if (updated.containsKey("name")){
                student.setName(updated.get("name").toString());
            }
            return studentRepository.save(student);
        }
        return null;
    }

    public void deleteStudent(int id) {
        studentRepository.deleteById(id);
    }

    public void borrowBook(String bookName, String studentName) {
    // TODO: Implement borrowing logic - check if book is available, update book status, and add book to student's borrowed list
    }

    public void returnBook(String bookName, String studentName) {
        // TODO: Implement return logic - check if student has borrowed the book, update book status, and remove book from student's borrowed list
    }
}
