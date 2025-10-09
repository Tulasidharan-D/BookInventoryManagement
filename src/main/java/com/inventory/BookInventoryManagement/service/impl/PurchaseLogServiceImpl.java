package com.inventory.BookInventoryManagement.service.impl;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;
import com.inventory.BookInventoryManagement.repository.PurchaseLogRepository;
import com.inventory.BookInventoryManagement.service.PurchaseLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseLogServiceImpl implements PurchaseLogService {

    @Autowired
    private PurchaseLogRepository purchaseLogRepository;

    @Override
    public PurchaseLog addPurchase(PurchaseLog log) {
        return purchaseLogRepository.save(log);
    }

    @Override
    public List<PurchaseLog> getAllPurchases() {
        return purchaseLogRepository.findAll();
    }

    @Override
    public List<PurchaseLog> getPurchasesByUserId(Long userId) {
        return purchaseLogRepository.findByUserId(userId);
    }

    @Override
    public List<PurchaseLog> getPurchasesByIsbn(String isbn) {
        return purchaseLogRepository.findByIsbn(isbn);
    }

    @Override
    public void deletePurchase(Long id) {
        purchaseLogRepository.deleteById(id);
    }

    @Override
    public PurchaseLog updateInventoryIdByUserId(Long userId, Long newInventoryId) {
        PurchaseLog log = purchaseLogRepository.findByUserId(userId)
            .stream()
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Purchase log not found for userId: " + userId));

        log.setInventoryId(newInventoryId);
        return purchaseLogRepository.save(log);
    }
}