package com.finance.tracker.controller;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.service.FinanceEntryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

import com.finance.tracker.dto.ApiResponse;
import com.finance.tracker.dto.SummaryResponseDTO;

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

    // Updating an entry which is already present
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<FinanceEntry>> updateEntry(
            @PathVariable Long id,
            @RequestBody FinanceEntry entry) {

        FinanceEntry updated = financeEntryService.updateEntry(id, entry);

        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("Entry not found with id: " + id, 404, null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>("Entry updated successfully", 200, updated)
        );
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

        if (entry == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("Entry not found with id: " + id, 404, null));
        }

        return ResponseEntity.ok(
                new ApiResponse<>("Entry fetched successfully", 200, entry)
        );
    }

    // Delete a particular financial entry by ids
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEntry(@PathVariable Long id) {

        boolean deleted = financeEntryService.deleteEntry(id);

        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>("Entry not found with id: " + id, 404, null));
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>("Entry deleted successfully", 204, null));
    }

    // Get basic summary of the expenses
    @GetMapping("/summary")
    public ResponseEntity<ApiResponse<SummaryResponseDTO>> getSummary() {

        SummaryResponseDTO summary = financeEntryService.getSummary();

        ApiResponse<SummaryResponseDTO> response =
                new ApiResponse<>(
                        "Summary fetched successfully",
                        200,
                        summary
                );

        return ResponseEntity.ok(response);
    }

    // Get filtered data from database
    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<FinanceEntry>>> filterEntries(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {

        List<FinanceEntry> entries =
                financeEntryService.filterEntries(type, category, startDate, endDate);

        if (entries.isEmpty()) {
            return ResponseEntity.ok(
                    new ApiResponse<>(
                            "No data found for the applied filter",
                            200,
                            entries
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Filtered entries fetched successfully",
                        200,
                        entries
                )
        );
    }
}
