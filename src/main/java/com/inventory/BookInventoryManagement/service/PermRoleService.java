package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.Permrole;

import java.util.List;

public interface PermroleService {
    List<Permrole> getAllPermroles();
    Permrole getPermroleById(Long id);
    String addPermrole(Permrole permrole);
    Permrole updatePermrole(Long id, Permrole updatedPermrole);
}