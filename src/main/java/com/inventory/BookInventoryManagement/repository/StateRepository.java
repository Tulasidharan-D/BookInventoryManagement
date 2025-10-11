package com.inventory.BookInventoryManagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventory.BookInventoryManagement.entity.State;

public interface StateRepository extends JpaRepository<State, Long> {
    Optional<State> findByStateCode(String stateCode);
    Optional<State> findByStateName(String stateName);
}