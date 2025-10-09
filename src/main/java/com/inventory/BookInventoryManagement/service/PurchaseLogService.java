package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;

import java.util.List;

public interface PurchaseLogService {
    PurchaseLog addPurchase(PurchaseLog log);
    List<PurchaseLog> getAllPurchases();
    List<PurchaseLog> getPurchasesByUserId(Long userId);
    List<PurchaseLog> getPurchasesByIsbn(String isbn);
    void deletePurchase(Long id);
    PurchaseLog updateInventoryIdByUserId(Long userId, Long newInventoryId);
}