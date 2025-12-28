package com.medori42.inventory.service;

import com.medori42.inventory.domain.Book;
import com.medori42.inventory.repo.BookRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing book business logic.
 * 
 * @author Medori42
 */
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final PricingClient pricingClient;

    /**
     * Constructs a new BookService.
     * 
     * @param bookRepository the repository for book data
     * @param pricingClient  the client for pricing service
     */
    public BookService(BookRepository bookRepository, PricingClient pricingClient) {
        this.bookRepository = bookRepository;
        this.pricingClient = pricingClient;
    }

    /**
     * Retrieves all books from the inventory.
     * 
     * @return a list of all books
     */
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    /**
     * Creates a new book in the inventory.
     * 
     * @param bookToCreate the book details to save
     * @return the saved book entity
     * @throws IllegalArgumentException if the title already exists
     */
    public Book createBook(Book bookToCreate) {
        bookRepository.findByTitle(bookToCreate.getTitle()).ifPresent(existingBook -> {
            throw new IllegalArgumentException("Book title already exists: " + bookToCreate.getTitle());
        });
        return bookRepository.save(bookToCreate);
    }

    /**
     * Processes a book borrowing request.
     * Decrements stock and retrieves current pricing.
     * 
     * @param bookId the ID of the book to borrow
     * @return a result object containing borrowing details
     * @throws IllegalArgumentException if the book is not found
     */
    @Transactional
    public BorrowResult borrowBook(long bookId) {
        // DB lock for transactional consistency
        Book bookEntity = bookRepository.findByIdForUpdate(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Requested book not found with ID: " + bookId));

        bookEntity.decrementStock(); // May throw IllegalStateException if out of stock
        double currentPrice = pricingClient.getPrice(bookId);

        return new BorrowResult(
                bookEntity.getId(),
                bookEntity.getTitle(),
                bookEntity.getAvailableQuantity(),
                currentPrice);
    }

    /**
     * Data Transfer Object for borrowing operation results.
     */
    public record BorrowResult(Long id, String title, int remainingQuantity, double price) {
    }
}
