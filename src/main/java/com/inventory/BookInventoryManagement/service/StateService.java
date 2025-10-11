package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.State;

public interface StateService {
    String addState(State state);
    List<State> getAllStates();
    State getStateById(Long id);
    State updateStateName(Long id, String newName);
}