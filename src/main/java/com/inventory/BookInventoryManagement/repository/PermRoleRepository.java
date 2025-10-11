package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.Permrole;

public interface PermroleRepository extends JpaRepository<Permrole, Long> {
    Permrole findByRoleName(String roleName);
}