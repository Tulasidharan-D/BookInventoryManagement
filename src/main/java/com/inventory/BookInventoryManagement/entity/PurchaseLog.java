package com.inventory.BookInventoryManagement.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "purchaselog")
public class PurchaseLog {

    @Id
    @Column(name = "ID")
    private Long id;

    @Column(name = "UserID", nullable = false)
    private Long userId;

    @Column(name = "ISBN", nullable = false, length = 13)
    private String isbn;

    @Column(name = "Quantity", nullable = false)
    private Integer quantity;

    @Column(name = "PurchaseDate", nullable = false)
    private LocalDateTime purchaseDate;

    @Column(name = "InventoryID")
    private Long inventoryId;

    public PurchaseLog() {}

    public PurchaseLog(Long id, Long userId, String isbn, Integer quantity, LocalDateTime purchaseDate, Long inventoryId) {
        this.id = id;
        this.userId = userId;
        this.isbn = isbn;
        this.quantity = quantity;
        this.purchaseDate = purchaseDate;
        this.inventoryId = inventoryId;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDateTime getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }

    public Long getInventoryId() { return inventoryId; }
    public void setInventoryId(Long inventoryId) { this.inventoryId = inventoryId; }
}