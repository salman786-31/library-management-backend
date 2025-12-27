package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import com.examly.springapp.model.StockEntry;
import com.examly.springapp.service.StockEntryService;
import java.util.List;

@RestController
@RequestMapping("/api/stockentries")
public class StockEntryController {
    
    @Autowired
    private StockEntryService stockEntryService;

    @PostMapping
    public ResponseEntity<StockEntry> createStockEntry(@RequestBody StockEntry stockEntry) {
        StockEntry savedStockEntry = stockEntryService.saveStockEntry(stockEntry);
        return new ResponseEntity<>(savedStockEntry, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<StockEntry>> getAllStockEntries() {
        List<StockEntry> stockEntries = stockEntryService.getAllStockEntries();
        return new ResponseEntity<>(stockEntries, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<StockEntry> getStockEntryById(@PathVariable Long id) {
        StockEntry stockEntry = stockEntryService.getStockEntryById(id);
        if (stockEntry == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(stockEntry, HttpStatus.OK);
    }
}
