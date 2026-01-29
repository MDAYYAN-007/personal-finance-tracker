package com.finance.tracker.service;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.repository.FinanceEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FinanceEntryServiceImpl implements FinanceEntryService {

    private final FinanceEntryRepository repository;

    // Save entry into database
    @Override
    public FinanceEntry addEntry(FinanceEntry entry) {
        return repository.save(entry);
    }

    // Get all entries from database
    @Override
    public List<FinanceEntry> getAllEntries() {
        return repository.findAll();
    }

    // Get entry by id in database
    @Override
    public FinanceEntry getEntryById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found with id: " + id));
    }

    // Function to delete finance entry by id
    @Override
    public void deleteEntry(Long id) {
        repository.deleteById(id);
    }
}
