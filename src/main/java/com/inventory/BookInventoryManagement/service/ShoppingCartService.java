package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.ShoppingCart;

public interface ShoppingCartService {
	ShoppingCart getCartByUserId(Integer userId);
	ShoppingCart updateIsbnByUserId(Integer userId, String isbn);
	ShoppingCart addCart(ShoppingCart shoppingCart);
}