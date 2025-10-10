package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.PermRole;

public interface PermRoleRepository extends JpaRepository<PermRole, Integer>{

	PermRole getByRoleNumber(Integer roleNumber);

}