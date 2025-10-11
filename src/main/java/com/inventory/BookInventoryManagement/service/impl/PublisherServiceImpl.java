package com.inventory.BookInventoryManagement.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventory.BookInventoryManagement.entity.Publisher;
import com.inventory.BookInventoryManagement.repository.PublisherRepository;
import com.inventory.BookInventoryManagement.service.PublisherService;

@Service
public class PublisherServiceImpl implements PublisherService {

    @Autowired
    private PublisherRepository publisherRepository;

    @Override
    public boolean savePublisher(Publisher publisher) {
        boolean exists = publisherRepository.existsByNameAndCityAndStateCode(
            publisher.getName(), publisher.getCity(), publisher.getStateCode()
        );

        if (exists) {
            return false;
        }

        publisherRepository.save(publisher);
        return true;
    }

    @Override
    public Publisher getById(Long publisherId) {
        return publisherRepository.findById(publisherId)
                .orElseThrow(() -> new RuntimeException("Publisher not found with ID: " + publisherId));
    }

    @Override
    public List<Publisher> getAll() {
        return publisherRepository.findAll();
    }

    @Override
    public List<Publisher> getByName(String name) {
        return publisherRepository.findByNameIgnoreCase(name);
    }

    @Override
    public List<Publisher> getByCity(String city) {
        return publisherRepository.findByCityIgnoreCase(city);
    }

    @Override
    public List<Publisher> getByState(String stateCode) {
        return publisherRepository.findByStateCodeIgnoreCase(stateCode);
    }

    @Override
    public Publisher updateName(Long publisherId, String name) {
        Publisher publisher = getById(publisherId);
        publisher.setName(name);
        return publisherRepository.save(publisher);
    }

    @Override
    public Publisher updateCity(Long publisherId, String city) {
        Publisher publisher = getById(publisherId);
        publisher.setCity(city);
        return publisherRepository.save(publisher);
    }

    @Override
    public Publisher updateState(Long publisherId, String stateCode) {
        Publisher publisher = getById(publisherId);
        publisher.setStateCode(stateCode);
        return publisherRepository.save(publisher);
    }

	@Override
	public Publisher addPublisher(Publisher publisher) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Publisher getPublisherById(int i) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Publisher updateCityById(int i, String string) {
		// TODO Auto-generated method stub
		return null;
	}
}