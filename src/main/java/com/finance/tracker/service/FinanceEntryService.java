package com.finance.tracker.service;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.dto.SummaryResponseDTO;

import java.util.List;
import java.time.LocalDate;


// Using an interface helps in separating what an application does from how it does
public interface FinanceEntryService {

    // Method to add a new finance entry
    FinanceEntry addEntry(FinanceEntry entry);

    // Method to update an entry
    FinanceEntry updateEntry(Long id, FinanceEntry updatedEntry);

    // Method to get all finance entries
    List<FinanceEntry> getAllEntries();

    //Method to get finance entry by id
    FinanceEntry getEntryById(Long id);

    // Method to delete finance entry by id
    boolean deleteEntry(Long id);

    // Method to get summary
    SummaryResponseDTO getSummary();

    // Method to get filtered data
    List<FinanceEntry> filterEntries(
            String type,
            String category,
            LocalDate startDate,
            LocalDate endDate
    );

    // Method to export data
    List<FinanceEntry> getAllEntriesForExport();

    // Method to get yearly or monthly summary
    SummaryResponseDTO getPeriodSummary(Integer year, Integer month);
}
