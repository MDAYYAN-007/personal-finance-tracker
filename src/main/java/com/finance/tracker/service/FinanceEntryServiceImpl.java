package com.finance.tracker.service;

import com.finance.tracker.entity.FinanceEntry;
import com.finance.tracker.repository.FinanceEntryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.time.LocalDate;
import java.time.YearMonth;
import com.finance.tracker.dto.SummaryResponseDTO;

@Service
@RequiredArgsConstructor
public class FinanceEntryServiceImpl implements FinanceEntryService {

    private final FinanceEntryRepository repository;

    // Save entry into database
    @Override
    public FinanceEntry addEntry(FinanceEntry entry) {
        return repository.save(entry);
    }

    @Override
    public FinanceEntry updateEntry(Long id, FinanceEntry updatedEntry) {

        FinanceEntry existingEntry = repository.findById(id).orElse(null);

        if (existingEntry == null) {
            return null;
        }

        existingEntry.setAmount(updatedEntry.getAmount());
        existingEntry.setCategory(updatedEntry.getCategory());
        existingEntry.setType(updatedEntry.getType());
        existingEntry.setDate(updatedEntry.getDate());
        existingEntry.setDescription(updatedEntry.getDescription());

        return repository.save(existingEntry);
    }

    // Get all entries from database
    @Override
    public List<FinanceEntry> getAllEntries() {
        return repository.findAll();
    }

    // Get entry by id in database
    @Override
    public FinanceEntry getEntryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Function to delete finance entry by id
    @Override
    public boolean deleteEntry(Long id) {

        if (!repository.existsById(id)) {
            return false;
        }

        repository.deleteById(id);
        return true;
    }

    // Function to get finance summary
    @Override
    public SummaryResponseDTO getSummary() {

        Double totalIncome = repository.getTotalIncome();
        Double totalExpense = repository.getTotalExpense();

        Double balance = totalIncome - totalExpense;

        return new SummaryResponseDTO(
                totalIncome,
                totalExpense,
                balance
        );
    }

    // function to get entries by applying filter
    @Override
    public List<FinanceEntry> filterEntries(
            String type,
            String category,
            LocalDate startDate,
            LocalDate endDate
    ) {

        if (type != null && category != null) {
            return repository.findByTypeAndCategory(type, category);
        }

        if (type != null && startDate != null && endDate != null) {
            return repository.findByTypeAndDateBetween(type, startDate, endDate);
        }

        if (startDate != null && endDate != null) {
            return repository.findByDateBetween(startDate, endDate);
        }

        if (type != null) {
            return repository.findByType(type);
        }

        if (category != null) {
            return repository.findByCategory(category);
        }

        return repository.findAll();
    }

    // Function to export data in form of csv
    @Override
    public List<FinanceEntry> getAllEntriesForExport() {
        return repository.findAll();
    }

    // Function to get summary by year and month
    @Override
    public SummaryResponseDTO getPeriodSummary(Integer year, Integer month) {

        // Validation
        if (year == null) {
            return null;
        }

        LocalDate startDate;
        LocalDate endDate;

        // Monthly summary
        if (month != null) {

            if (month < 1 || month > 12) {
                return null;
            }

            YearMonth yearMonth = YearMonth.of(year, month);
            startDate = yearMonth.atDay(1);
            endDate = yearMonth.atEndOfMonth();

        } else {
            // Yearly summary
            startDate = LocalDate.of(year, 1, 1);
            endDate = LocalDate.of(year, 12, 31);
        }

        Double totalIncome = repository.getIncomeForPeriod(startDate, endDate);
        Double totalExpense = repository.getExpenseForPeriod(startDate, endDate);

        Double balance = totalIncome - totalExpense;

        return new SummaryResponseDTO(
                totalIncome,
                totalExpense,
                balance
        );
    }
}
