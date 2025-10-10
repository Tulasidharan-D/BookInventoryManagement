package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.State;

public interface StateService {
	State addState(State state);
	List<State> getAllState();
	State getStateByCode(String code);
	State updateStateName(String code, String name);
}