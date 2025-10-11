package com.inventory.BookInventoryManagement.service.impl;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.BookCondition;
import com.inventory.BookInventoryManagement.repository.BookConditionRepository;
import com.inventory.BookInventoryManagement.service.BookConditionService;

@Service
public class BookConditionServiceImpl implements BookConditionService {

    @Autowired
    private BookConditionRepository bookConditionRepository;
    
    @Override
    public boolean existsByRanks(Integer ranks) {
        return bookConditionRepository.existsByRanks(ranks);
    }

    @Override
    public BookCondition getByRanks(Integer ranks) {
        return bookConditionRepository.findByRanks(ranks)
            .orElseThrow(() -> new RuntimeException("Book condition not found for ranks: " + ranks));
    }

    @Override
    public BookCondition save(BookCondition bookCondition) {
        return bookConditionRepository.save(bookCondition);
    }

    @Override
    public List<BookCondition> getAll() {
        return bookConditionRepository.findAll();
    }

    @Override
    public BookCondition updatePrice(Integer ranks, Double price) {
        BookCondition condition = getByRanks(ranks);
        condition.setPrice(price);
        return bookConditionRepository.save(condition);
    }

    @Override
    public BookCondition updateDescription(Integer ranks, String description) {
        BookCondition condition = getByRanks(ranks);
        condition.setDescription(description);
        return bookConditionRepository.save(condition);
    }

    @Override
    public BookCondition updateFullDescription(Integer ranks, String fullDescription) {
        BookCondition condition = getByRanks(ranks);
        condition.setDescription(fullDescription);
        return bookConditionRepository.save(condition);
    }

	@Override
	public BookCondition updateDescByRank(int i, String string) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BookCondition addBookCondition(BookCondition bookCondition) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BookCondition getBookByRank(int i) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BookCondition updatePrice(Integer ranks, BigDecimal price) {
		// TODO Auto-generated method stub
		return null;
	}


}