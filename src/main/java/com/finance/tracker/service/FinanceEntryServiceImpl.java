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

    @Override
    public FinanceEntry addEntry(FinanceEntry entry) {
        return repository.save(entry);
    }

    @Override
    public List<FinanceEntry> getAllEntries() {
        return repository.findAll();
    }

    @Override
    public FinanceEntry getEntryById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entry not found with id: " + id));
    }

    @Override
    public void deleteEntry(Long id) {
        repository.deleteById(id);
    }
}
