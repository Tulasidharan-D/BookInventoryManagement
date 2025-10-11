package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.Permrole;

public interface PermroleService {
    List<Permrole> getAllPermroles();
    Permrole getPermroleById(Long id);
    Permrole addPermrole(Permrole permrole);
    Permrole updatePermrole(Long id, Permrole updatedPermrole);
    Permrole getPermroleByRoleName(String roleName);
}