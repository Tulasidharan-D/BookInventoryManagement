package com.inventory.BookInventoryManagement.controller;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.BookInventoryManagement.entity.ShoppingCart;
import com.inventory.BookInventoryManagement.service.ShoppingCartService;
 
@RestController
@RequestMapping("/api/shoppingcart")
public class ShoppingCartController {
 
    @Autowired
    private ShoppingCartService shoppingCartService;
 
    // POST: Add new shopping cart object
    @PostMapping("/post")
    public ResponseEntity<String> addToCart(@RequestBody ShoppingCart cartItem) {
        shoppingCartService.addToCart(cartItem);
        return ResponseEntity.ok("Shopping cart added successfully");
    }
 
    // GET: Get cart items by userId
    @GetMapping("/{userId}")
    public ResponseEntity<List<ShoppingCart>> getCartByUserId(@PathVariable Integer userId) {
        return ResponseEntity.ok(shoppingCartService.getCartByUserId(userId));
    }
    
 
    // PUT: Update ISBN for a given userId
    @PutMapping("/update/isbn/{userId}")
    public ResponseEntity<ShoppingCart> updateIsbnByUserId(@PathVariable Integer userId, @RequestBody String newIsbn) {
        return ResponseEntity.ok(shoppingCartService.updateIsbnByUserId(userId, newIsbn));
    }
}