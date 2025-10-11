package com.inventory.BookInventoryManagement.repository;
 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.ShoppingCart;
 
@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
 
    List<ShoppingCart> findByUserId(Integer userId);
 
    List<ShoppingCart> findByIsbn(String isbn);
}