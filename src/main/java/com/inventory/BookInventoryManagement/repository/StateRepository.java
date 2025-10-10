package com.inventory.BookInventoryManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.State;

public interface StateRepository extends JpaRepository<State, String> {

	State getByStateCode(String code);

}