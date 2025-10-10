package com.inventory.BookInventoryManagement.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.ShoppingCart;
import com.inventory.BookInventoryManagement.repository.ShoppingCartRepository;
import com.inventory.BookInventoryManagement.service.ShoppingCartService;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService{
	
	@Autowired
	private ShoppingCartRepository shoppingCartRepository;
	
	@Override
	public ShoppingCart addCart(ShoppingCart shoppingCart) {
	return shoppingCartRepository.save(shoppingCart);
	}
	
	@Override
	public ShoppingCart getCartByUserId(Integer userId) {
		// TODO Auto-generated method stub
		return shoppingCartRepository.getByUserId(userId);
	}

	@Override
	public ShoppingCart updateIsbnByUserId(Integer userId, String isbn) {
		// TODO Auto-generated method stub
		ShoppingCart shoppingCart = getCartByUserId(userId);
		shoppingCart.setIsbn(isbn);
		return shoppingCartRepository.save(shoppingCart);
	}

}