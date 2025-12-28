package com.medori42.inventory.web;

import com.medori42.inventory.domain.Book;
import com.medori42.inventory.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing book inventory resources.
 * Provides endpoints for retrieving, creating, and borrowing books.
 * 
 * @author Medori42
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService inventoryService;

    /**
     * Constructs a new BookController.
     * 
     * @param inventoryService the service handling book operations
     */
    public BookController(BookService inventoryService) {
        this.inventoryService = inventoryService;
    }

    /**
     * Endpoint to retrieve all books in the inventory.
     * 
     * @return a list of all book entities
     */
    @GetMapping
    public List<Book> getAllInventoryBooks() {
        return inventoryService.getAllBooks();
    }

    /**
     * Endpoint to add a new book to the inventory.
     * 
     * @param bookEntity the book data to be created
     * @return the created book entity
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book createInventoryBook(@RequestBody Book bookEntity) {
        return inventoryService.createBook(bookEntity);
    }

    /**
     * Endpoint to borrow a book from the inventory.
     * 
     * @param bookId the ID of the book to borrow
     * @return the result of the borrowing operation
     */
    @PostMapping("/{bookId}/borrow")
    public BookService.BorrowResult borrowBookFromInventory(@PathVariable long bookId) {
        return inventoryService.borrowBook(bookId);
    }
}
