package com.inventory.BookInventoryManagement.repository;

import com.inventory.BookInventoryManagement.entity.Permrole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermroleRepository extends JpaRepository<Permrole, Long> {
    Optional<Permrole> findByRoleName(String roleName);
    Optional<Permrole> findById(Long id);
}
