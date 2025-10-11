package com.inventory.BookInventoryManagement.service;

import java.util.List;

import com.inventory.BookInventoryManagement.entity.Publisher;

public interface PublisherService {
    boolean savePublisher(Publisher publisher); // ✅ updated method
    Publisher getById(Long publisherId);
    List<Publisher> getAll();
    List<Publisher> getByName(String name);
    List<Publisher> getByCity(String city);
    List<Publisher> getByState(String stateCode);
    Publisher updateName(Long publisherId, String name);
    Publisher updateCity(Long publisherId, String city);
    Publisher updateState(Long publisherId, String stateCode);
	Publisher addPublisher(Publisher publisher);
	Publisher getPublisherById(int i);
	Publisher updateCityById(int i, String string);
}