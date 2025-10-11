package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.UserDet;

public interface UserDetService {
    List<UserDet> getAllUsers();
    UserDet getUserById(Integer userId);
    UserDet addUser(UserDet userDet);
    UserDet updatePhoneNumber(Integer userId, String phoneNumber);
    UserDet updateFirstName(Integer userId, String firstName);
    UserDet updateLastName(Integer userId, String lastName);
}