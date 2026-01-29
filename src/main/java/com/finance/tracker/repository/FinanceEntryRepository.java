package com.finance.tracker.repository;

import com.finance.tracker.entity.FinanceEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.time.LocalDate;


// This contains ntg as it has built -in functions that can be used in the services layer to interact with the database
@Repository
public interface FinanceEntryRepository extends JpaRepository<FinanceEntry, Long> {
    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinanceEntry f WHERE f.type = 'INCOME'")
    Double getTotalIncome();

    @Query("SELECT COALESCE(SUM(f.amount), 0) FROM FinanceEntry f WHERE f.type = 'EXPENSE'")
    Double getTotalExpense();

    @Query("""
                SELECT COALESCE(SUM(f.amount), 0)
                FROM FinanceEntry f
                WHERE f.type = 'INCOME'
                AND f.date BETWEEN :startDate AND :endDate
            """)
    Double getIncomeForPeriod(LocalDate startDate, LocalDate endDate);

    @Query("""
                SELECT COALESCE(SUM(f.amount), 0)
                FROM FinanceEntry f
                WHERE f.type = 'EXPENSE'
                AND f.date BETWEEN :startDate AND :endDate
            """)
    Double getExpenseForPeriod(LocalDate startDate, LocalDate endDate);

    List<FinanceEntry> findByType(String type);

    List<FinanceEntry> findByCategory(String category);

    List<FinanceEntry> findByTypeAndCategory(String type, String category);

    List<FinanceEntry> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<FinanceEntry> findByTypeAndDateBetween(
            String type,
            LocalDate startDate,
            LocalDate endDate
    );
}
