package com.finance.tracker.controller;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.service.FinanceEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.finance.tracker.dto.ApiResponse;

@RestController
@RequestMapping("/api/v1/entries")
@RequiredArgsConstructor
public class FinanceEntryController {

    private final FinanceEntryService financeEntryService;

    // Create a new financial entry
    @PostMapping
    public ResponseEntity<ApiResponse<FinanceEntry>> addEntry(@RequestBody FinanceEntry entry) {

        FinanceEntry savedEntry = financeEntryService.addEntry(entry);

        ApiResponse<FinanceEntry> response = new ApiResponse<>(
                "Entry created successfully",
                HttpStatus.CREATED.value(),
                savedEntry
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }


    // Retrieve all entries from the database
    @GetMapping
    public ResponseEntity<ApiResponse<List<FinanceEntry>>> getAllEntries() {

        List<FinanceEntry> entries = financeEntryService.getAllEntries();

        ApiResponse<List<FinanceEntry>> response = new ApiResponse<>(
                "Entries fetched successfully",
                HttpStatus.OK.value(),
                entries
        );

        return ResponseEntity.ok(response);
    }

    // Get data row by id
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FinanceEntry>> getEntryById(@PathVariable Long id) {

        FinanceEntry entry = financeEntryService.getEntryById(id);

        ApiResponse<FinanceEntry> response = new ApiResponse<>(
                "Entry fetched successfully",
                HttpStatus.OK.value(),
                entry
        );

        return ResponseEntity.ok(response);
    }

    // Delete a particular financial entry by ids
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEntry(@PathVariable Long id) {

        financeEntryService.deleteEntry(id);

        ApiResponse<Void> response = new ApiResponse<>(
                "Entry deleted successfully",
                HttpStatus.NO_CONTENT.value(),
                null
        );

        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }
}
