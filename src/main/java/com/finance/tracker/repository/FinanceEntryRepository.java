package com.finance.tracker.repository;

import com.finance.tracker.entity.FinanceEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// This contains ntg as it has built -in functions that can be used in the services layer to interact with the database
@Repository
public interface FinanceEntryRepository extends JpaRepository<FinanceEntry, Long> {
}
