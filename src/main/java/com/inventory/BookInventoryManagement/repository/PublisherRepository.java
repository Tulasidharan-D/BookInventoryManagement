package com.inventory.BookInventoryManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventory.BookInventoryManagement.entity.Publisher;

@Repository
public interface PublisherRepository extends JpaRepository<Publisher, Long> {

    List<Publisher> findByNameIgnoreCase(String name);

    List<Publisher> findByCityIgnoreCase(String city);

    List<Publisher> findByStateCodeIgnoreCase(String stateCode);

	boolean existsByNameAndCityAndStateCode(String name, String city, String stateCode);
}