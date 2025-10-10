package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.PermRole;

public interface PermRoleService {
	PermRole addPermRole(PermRole permRole);
	PermRole getPermRoleById(Integer roleNumber);
	PermRole updatePermRoleById(Integer roleNumber, String permRole);
}