package com.finance.tracker.service;

import com.finance.tracker.entity.FinanceEntry;

import java.util.List;

public interface FinanceEntryService {

    FinanceEntry addEntry(FinanceEntry entry);

    List<FinanceEntry> getAllEntries();

    FinanceEntry getEntryById(Long id);

    void deleteEntry(Long id);
}
