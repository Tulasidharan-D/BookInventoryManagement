package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.PurchaseLog;

public interface PurchaseLogRepository extends JpaRepository<PurchaseLog, Integer>{

	PurchaseLog getByUserId(Integer userId);

}