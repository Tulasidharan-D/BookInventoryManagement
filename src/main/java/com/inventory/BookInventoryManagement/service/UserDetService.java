package com.inventory.BookInventoryManagement.service;
import com.inventory.BookInventoryManagement.entity.UserDet;

public interface UserDetService {
	UserDet addUser(UserDet userDet);
	UserDet getUserById(Integer userId);
	UserDet updatePhoneNumber(Integer userId, String phoneNumber );
	UserDet updateFirstName(Integer userId, String firstName);
	UserDet updateLastName(Integer userId, String lastName);
}
