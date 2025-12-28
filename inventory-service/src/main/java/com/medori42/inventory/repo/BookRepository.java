package com.medori42.inventory.repo;

import com.medori42.inventory.domain.Book;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

/**
 * Repository interface for Book entities.
 * 
 * @author Medori42
 */
public interface BookRepository extends JpaRepository<Book, Long> {

    /**
     * Finds a book by its title.
     * 
     * @param title the title of the book to search for
     * @return an Optional containing the book if found, or empty otherwise
     */
    Optional<Book> findByTitle(String title);

    /**
     * Finds a book by its ID and locks it for writing (PESSIMISTIC_WRITE).
     * 
     * @param bookId the ID of the book to lock
     * @return an Optional containing the locked book if found, or empty otherwise
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select b from Book b where b.id = :bookId")
    Optional<Book> findByIdForUpdate(@Param("bookId") Long bookId);
}
