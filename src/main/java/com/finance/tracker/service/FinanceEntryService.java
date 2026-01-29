package com.finance.tracker.service;

import com.finance.tracker.entity.FinanceEntry;

import java.util.List;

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

    // Method to delete finance entty by id
    boolean deleteEntry(Long id);
}
