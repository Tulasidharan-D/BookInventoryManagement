package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;

public interface PurchaseLogService {
	PurchaseLog addLog(PurchaseLog purchaseLog);
	PurchaseLog getLogByUserId(Integer userId);
	PurchaseLog updateInventoryIdByUserId(Integer userId, Integer inventoryId);
}