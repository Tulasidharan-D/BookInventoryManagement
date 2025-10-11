package com.inventory.BookInventoryManagement.test_service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import com.inventory.BookInventoryManagement.entity.UserDet;
import com.inventory.BookInventoryManagement.service.UserDetService;

public class UserDetServiceTest {

    UserDetService userDetService = mock(UserDetService.class);

    @Test
    void testAddUser() {
        UserDet user = new UserDet(1, "Doe", "John", "1234567890", "johndoe", "password123", 2);
        when(userDetService.addUser(user)).thenReturn(user);

        UserDet result = userDetService.addUser(user);
        assertEquals("johndoe", result.getUserName());
        assertEquals("John", result.getFirstName());
    }

    @Test
    void testGetUserById() {
        UserDet user = new UserDet(1, "Doe", "John", "1234567890", "johndoe", "password123", 2);
        when(userDetService.getUserById(1)).thenReturn(user);

        UserDet result = userDetService.getUserById(1);
        assertEquals("Doe", result.getLastName());
        assertEquals(2, result.getRoleNumber());
    }
}