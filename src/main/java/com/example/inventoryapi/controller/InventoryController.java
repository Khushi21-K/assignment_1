package com.example.inventoryapi.controller;

import com.example.inventoryapi.entity.Inventory;
import com.example.inventoryapi.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    // GET /api/inventory/getInventoryDetails?startDate=2024-01-01&endDate=2024-12-31
    @GetMapping("/getInventoryDetails")
    public ResponseEntity<?> getInventoryDetails(
            @RequestParam("startDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam("endDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ) {
        try {
            List<Inventory> inventoryList = inventoryService.getInventoryDetails(startDate, endDate);
            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("startDate", startDate);
            response.put("endDate", endDate);
            response.put("totalRecords", inventoryList.size());
            response.put("data", inventoryList);
            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {
            Map<String, String> error = new HashMap<>();
            error.put("status", "error");
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("status", "not_found");
            error.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
}
