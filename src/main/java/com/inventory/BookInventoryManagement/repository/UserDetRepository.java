package com.inventory.BookInventoryManagement.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.UserDet;

public interface UserDetRepository extends JpaRepository<UserDet, Integer>{

	boolean existsByUserId(Integer userId);

	UserDet findByUserId(Integer userId);

}