package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.UserDet;

public interface UserDetRepository extends JpaRepository<UserDet, Integer> {
    // Optional: find by username if needed for login or uniqueness check
    UserDet findByUserName(String userName);
}