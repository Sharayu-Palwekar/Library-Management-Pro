package com.library.librarymanager.repository;

import com.library.librarymanager.model.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BooksRepository extends JpaRepository<Books,Integer> {

    Books save(Books book);

    Optional<Books> findById(Integer bookId);

    List<Books> findAll();

    Books findByTitleIgnoreCase(String title);

    Books findByBookId(Integer bookId);

    List<Books> findByIsAvailableTrue();

    List<Books> findByIsAvailableFalse();

    // Just to check show that you can use @Query to write custom queries if needed, but in this case, the method names are sufficient for Spring Data JPA to generate the queries.
    @Query("SELECT b FROM Books b WHERE LOWER(b.title) = LOWER(:title) AND b.bookId = :bookId")
    Books findByTitleIgnoreCaseAndBookId(String title, Integer bookId);

    @Query("SELECT b FROM Books b WHERE LOWER(b.title) = LOWER(?1) AND b.isAvailable = true")
    Books findByTitleIgnoreCaseAndIsAvailableTrue(@Param("title") String title);

    @Query("SELECT b.author, COUNT(b) FROM Books b GROUP BY b.author")
    List<Object[]>countEachAuthorBooks();
}
