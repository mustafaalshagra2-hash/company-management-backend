package com.companymanager.backend.controllers;

import com.companymanager.backend.models.InventoryItem;
import com.companymanager.backend.repositories.InventoryItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/inventory")


public class InventoryItemController {

    @Autowired
    private InventoryItemRepository inventoryItemRepository;


    @GetMapping
    public List<InventoryItem> getAllInventoryItems() {
        return inventoryItemRepository.findAll();
    }

    
    @PostMapping
    public InventoryItem createInventoryItem(@RequestBody InventoryItem item) {
        item.setLastUpdated(Instant.now());
        return inventoryItemRepository.save(item);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryItem> getInventoryItemById(@PathVariable Integer id) {
        Optional<InventoryItem> item = inventoryItemRepository.findById(id);

        if (item.isPresent()) {
            return ResponseEntity.ok(item.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @PutMapping("/{id}")
    public ResponseEntity<InventoryItem> updateInventoryItem(@PathVariable Integer id, @RequestBody InventoryItem itemDetails) {
        Optional<InventoryItem> optionalItem = inventoryItemRepository.findById(id);

        if (optionalItem.isPresent()) {
            InventoryItem existingItem = optionalItem.get();
            
            existingItem.setName(itemDetails.getName());
            existingItem.setDescription(itemDetails.getDescription());
            existingItem.setQuantity(itemDetails.getQuantity());
            existingItem.setUnitPrice(itemDetails.getUnitPrice());
            existingItem.setLastUpdated(Instant.now()); 
            
            InventoryItem updatedItem = inventoryItemRepository.save(existingItem);
            return ResponseEntity.ok(updatedItem);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventoryItem(@PathVariable Integer id) {
        if (inventoryItemRepository.existsById(id)) {
            inventoryItemRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
