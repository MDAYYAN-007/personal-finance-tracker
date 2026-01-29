package com.finance.tracker.controller;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.service.FinanceEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/entries")
@RequiredArgsConstructor
public class FinanceEntryController {

    private final FinanceEntryService financeEntryService;

    // Create a new financial entry
    @PostMapping
    public ResponseEntity<FinanceEntry> addEntry(@RequestBody FinanceEntry entry) {
        FinanceEntry savedEntry = financeEntryService.addEntry(entry);
        return new ResponseEntity<>(savedEntry, HttpStatus.CREATED);
    }

    // Retrieve all entries from the database
    @GetMapping
    public ResponseEntity<List<FinanceEntry>> getAllEntries() {
        return ResponseEntity.ok(financeEntryService.getAllEntries());
    }

    // Get data row by id
    @GetMapping("/{id}")
    public ResponseEntity<FinanceEntry> getEntryById(@PathVariable Long id) {
        return ResponseEntity.ok(financeEntryService.getEntryById(id));
    }

    // Delete a particular financial entry by ids
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long id) {
        financeEntryService.deleteEntry(id);
        return ResponseEntity.noContent().build();
    }
}
