package com.finance.tracker.controller;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.service.FinanceEntryService;
import com.finance.tracker.dto.ApiResponse;
import com.finance.tracker.dto.SummaryResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDate;
import java.util.List;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/v1/entries")
@RequiredArgsConstructor
public class FinanceEntryController {

    private final FinanceEntryService financeEntryService;

    // Create a new financial entry
    @PostMapping
    public ResponseEntity<ApiResponse<FinanceEntry>> addEntry(@Valid @RequestBody FinanceEntry entry) {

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
            @Valid @RequestBody FinanceEntry entry) {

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

    // Get API which downloads csv
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportEntriesToCsv() {

        List<FinanceEntry> entries =
                financeEntryService.getAllEntriesForExport();

        StringBuilder csvData = new StringBuilder();

        // CSV Header
        csvData.append("Id,Amount,Category,Type,Date,Description\n");

        // CSV Rows
        for (FinanceEntry entry : entries) {
            csvData.append(entry.getId()).append(",")
                    .append(entry.getAmount()).append(",")
                    .append(entry.getCategory()).append(",")
                    .append(entry.getType()).append(",")
                    .append(entry.getDate()).append(",")
                    .append(entry.getDescription() == null ? "" : entry.getDescription())
                    .append("\n");
        }

        byte[] csvBytes = csvData.toString()
                .getBytes(StandardCharsets.UTF_8);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.set(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=finance_entries.csv");

        return ResponseEntity.ok()
                .headers(headers)
                .body(csvBytes);
    }

    // Get summary for the given period of time
    @GetMapping("/summary/period")
    public ResponseEntity<ApiResponse<SummaryResponseDTO>> getPeriodSummary(
            @RequestParam Integer year,
            @RequestParam(required = false) Integer month
    ) {

        SummaryResponseDTO summary =
                financeEntryService.getPeriodSummary(year, month);

        if (summary == null) {
            return ResponseEntity.badRequest().body(
                    new ApiResponse<>(
                            "Invalid year or month provided",
                            400,
                            null
                    )
            );
        }

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Period summary fetched successfully",
                        200,
                        summary
                )
        );
    }

    // An exception handler that handles exceptions sent from entity
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        String errorMessage = ex.getBindingResult()
                .getFieldErrors()
                .get(0)
                .getDefaultMessage();

        return ResponseEntity.badRequest().body(
                new ApiResponse<>(
                        errorMessage,
                        400,
                        null
                )
        );
    }

    // Exception handler that handles any exception mismatch
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<String>> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        return ResponseEntity.badRequest().body(
                new ApiResponse<>(
                        "Invalid parameter type. Please provide numeric values",
                        400,
                        null
                )
        );
    }

    // Exception to handle invalid date
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<String>> handleInvalidJson(
            HttpMessageNotReadableException ex) {

        return ResponseEntity.badRequest().body(
                new ApiResponse<>(
                        "Invalid request body or date format. Expected yyyy-MM-dd",
                        400,
                        null
                )
        );
    }

}
