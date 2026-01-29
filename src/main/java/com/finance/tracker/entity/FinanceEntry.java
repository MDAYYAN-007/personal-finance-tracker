package com.finance.tracker.entity;
// This is like a basic structure of the table

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "finance_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FinanceEntry {

    // Unique Id set by default generation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Column to store finance amount
    @Column(nullable = false)
    private Double amount;

    // Column to store the expense category
    @Column(nullable = false)
    private String category;

    // Colum to store the finance type (expense or income)
    @Column(nullable = false)
    private String type;

    // Column to store the timestamp
    @Column(nullable = false)
    private LocalDate date;

    // Optional description storage
    private String description;
}
