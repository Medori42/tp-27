package com.medori42.inventory.domain;

import jakarta.persistence.*;

/**
 * Entity representing a book in the inventory.
 * 
 * @author Medori42
 */
@Entity
@Table(name = "book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 120)
    private String title;

    @Column(nullable = false, length = 80)
    private String author;

    @Column(nullable = false)
    private int availableQuantity;

    /**
     * Default constructor for JPA.
     */
    public Book() {
    }

    /**
     * Constructs a new Book with the specified details.
     * 
     * @param bookTitle    the title of the book
     * @param bookAuthor   the author of the book
     * @param initialStock the initial quantity available
     */
    public Book(String bookTitle, String bookAuthor, int initialStock) {
        this.title = bookTitle;
        this.author = bookAuthor;
        this.availableQuantity = initialStock;
    }

    // --- Getters & Setters ---

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(int availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    // --- Business Methods ---

    /**
     * Decrements the available stock by one.
     * 
     * @throws IllegalStateException if there are no copies left
     */
    public void decrementStock() {
        if (availableQuantity <= 0) {
            throw new IllegalStateException("No more copies available in inventory");
        }
        availableQuantity--;
    }
}
