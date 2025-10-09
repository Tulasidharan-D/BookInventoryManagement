package com.inventory.BookInventoryManagement.service;

import com.inventory.BookInventoryManagement.entity.State;

import java.util.List;

public interface StateService {
    String addState(State state);
    List<State> getAllStates();
    State getStateById(Long id);
    State updateStateName(Long id, String newName);
}