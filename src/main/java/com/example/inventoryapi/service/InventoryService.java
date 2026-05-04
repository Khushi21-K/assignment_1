package com.example.inventoryapi.service;

import com.example.inventoryapi.entity.Inventory;
import com.example.inventoryapi.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    public List<Inventory> getInventoryDetails(LocalDate startDate, LocalDate endDate) {

        // Basic validation — startDate should not be after endDate
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("startDate cannot be after endDate");
        }

        List<Inventory> result = inventoryRepository.findByDateRange(startDate, endDate);

        if (result.isEmpty()) {
            throw new RuntimeException("No inventory records found between " + startDate + " and " + endDate);
        }

        return result;
    }
}
