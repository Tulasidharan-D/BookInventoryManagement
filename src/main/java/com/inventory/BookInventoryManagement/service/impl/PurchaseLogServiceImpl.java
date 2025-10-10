package com.inventory.BookInventoryManagement.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;
import com.inventory.BookInventoryManagement.repository.PurchaseLogRepository;
import com.inventory.BookInventoryManagement.service.PurchaseLogService;

@Service
public class PurchaseLogServiceImpl implements PurchaseLogService{
	
	@Autowired
	private PurchaseLogRepository purchaseLogRepository;

	@Override
	public PurchaseLog addLog(PurchaseLog purchaseLog) {
		// TODO Auto-generated method stub
		return purchaseLogRepository.save(purchaseLog);
	}

	@Override
	public PurchaseLog getLogByUserId(Integer userId) {
		// TODO Auto-generated method stub
		return purchaseLogRepository.getByUserId(userId);
	}

	@Override
	public PurchaseLog updateInventoryIdByUserId(Integer userId, Integer inventoryId) {
		// TODO Auto-generated method stub
		PurchaseLog purchaseLog = getLogByUserId(userId);
		purchaseLog.setInventoryId(inventoryId);
		return purchaseLogRepository.save(purchaseLog);
	}

}