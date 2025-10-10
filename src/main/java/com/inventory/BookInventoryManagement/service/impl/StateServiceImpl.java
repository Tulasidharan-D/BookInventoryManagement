package com.inventory.BookInventoryManagement.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.State;
import com.inventory.BookInventoryManagement.repository.StateRepository;
import com.inventory.BookInventoryManagement.service.StateService;

@Service
public class StateServiceImpl implements StateService {

	@Autowired
	private StateRepository stateRepository;
	
	@Override
	public State addState(State state) {
		// TODO Auto-generated method stub
		if(stateRepository.existsById(state.getStateCode())) {
			throw new RuntimeException("State Already Exists");
		}
		return stateRepository.save(state);
	}

	@Override
	public List<State> getAllState() {
		// TODO Auto-generated method stub
		return stateRepository.findAll();
	}

	@Override
	public State getStateByCode(String code) {
		// TODO Auto-generated method stub
		return stateRepository.getByStateCode(code);
	}

	@Override
	public State updateStateName(String code, String name) {
		// TODO Auto-generated method stub
		State state = getStateByCode(code);
		state.setStateName(name);
		return stateRepository.save(state);
	}

}