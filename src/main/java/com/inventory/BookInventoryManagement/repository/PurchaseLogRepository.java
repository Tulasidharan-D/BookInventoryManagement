package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PurchaseLogRepository extends JpaRepository<PurchaseLog, Long> {
    List<PurchaseLog> findByUserId(Long userId);
    List<PurchaseLog> findByIsbn(String isbn);
}