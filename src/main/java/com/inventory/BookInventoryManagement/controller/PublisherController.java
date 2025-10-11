package com.inventory.BookInventoryManagement.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.inventory.BookInventoryManagement.entity.Publisher;
import com.inventory.BookInventoryManagement.service.PublisherService;

@RestController
@RequestMapping("/api/publisher")
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @PostMapping("/post")
    public ResponseEntity<Map<String, String>> addPublisher(@RequestBody Publisher publisher) {
        boolean isAdded = publisherService.savePublisher(publisher); // must return true/false

        Map<String, String> response = new HashMap<>();
        if (isAdded) 
        {
            response.put("code", "POSTSUCCESS");
            response.put("message", "Publisher added successfully");
            return ResponseEntity.ok(response);
        } else 
        {
            response.put("code", "ADDFAILS");
            response.put("message", "Publisher already exist");
            return ResponseEntity.status(409).body(response);
        }
    }
        // ... other methods remain unchanged

    @GetMapping("/{publisherId}")
    public ResponseEntity<Publisher> getPublisherById(@PathVariable Long publisherId) {
        Publisher publisher = publisherService.getById(publisherId);
        return ResponseEntity.ok(publisher);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<List<Publisher>> getPublisherByName(@PathVariable String name) {
        return ResponseEntity.ok(publisherService.getByName(name));
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<Publisher>> getPublishersByCity(@PathVariable String city) {
        return ResponseEntity.ok(publisherService.getByCity(city));
    }

    @GetMapping("/state/{stateCode}")
    public ResponseEntity<List<Publisher>> getPublishersByState(@PathVariable String stateCode) {
        return ResponseEntity.ok(publisherService.getByState(stateCode));
    }

    @PutMapping("/update/name/{publisherId}")
    public ResponseEntity<Publisher> updatePublisherName(@PathVariable Long publisherId, @RequestBody String name) {
        return ResponseEntity.ok(publisherService.updateName(publisherId, name));
    }

    @PutMapping("/update/city/{publisherId}")
    public ResponseEntity<Publisher> updatePublisherCity(@PathVariable Long publisherId, @RequestBody String city) {
        return ResponseEntity.ok(publisherService.updateCity(publisherId, city));
    }

    @PutMapping("/update/state/{publisherId}")
    public ResponseEntity<Publisher> updatePublisherState(@PathVariable Long publisherId, @RequestBody String stateCode) {
        return ResponseEntity.ok(publisherService.updateState(publisherId, stateCode));
    }

    @GetMapping()
    public ResponseEntity<List<Publisher>> getAllPublishers() {
        return ResponseEntity.ok(publisherService.getAll());
    }
}