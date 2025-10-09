package com.inventory.BookInventoryManagement.controller;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;
import com.inventory.BookInventoryManagement.service.PurchaseLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchaselog")
public class PurchaseLogController {

    @Autowired
    private PurchaseLogService purchaseLogService;

    @PostMapping("/add")
    public PurchaseLog addPurchase(@RequestBody PurchaseLog log) {
        return purchaseLogService.addPurchase(log);
    }

    @GetMapping("/all")
    public List<PurchaseLog> getAllPurchases() {
        return purchaseLogService.getAllPurchases();
    }

    @GetMapping("/user/{userId}")
    public List<PurchaseLog> getPurchasesByUserId(@PathVariable Long userId) {
        return purchaseLogService.getPurchasesByUserId(userId);
    }

    @GetMapping("/isbn/{isbn}")
    public List<PurchaseLog> getPurchasesByIsbn(@PathVariable String isbn) {
        return purchaseLogService.getPurchasesByIsbn(isbn);
    }

    @DeleteMapping("/delete/{id}")
    public String deletePurchase(@PathVariable Long id) {
        purchaseLogService.deletePurchase(id);
        return "Purchase with ID " + id + " deleted.";
    }

    @PutMapping("/update/inventoryid/{userId}")
    public PurchaseLog updateInventoryId(@PathVariable Long userId, @RequestBody Long newInventoryId) {
        return purchaseLogService.updateInventoryIdByUserId(userId, newInventoryId);
    }
}