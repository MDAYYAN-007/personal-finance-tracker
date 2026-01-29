package com.finance.tracker.entity;
// This is like a basic structure of the table

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;

import java.time.LocalDate;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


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
    @Positive(message = "Amount must be greater than zero")
    @Column(nullable = false)
    private Double amount;

    // Column to store the expense category
    @NotBlank(message = "Category cannot be empty")
    @Column(nullable = false)
    private String category;

    // Colum to store the finance type (expense or income)
    @NotBlank(message = "Type cannot be empty")
    @Column(nullable = false)
    private String type;

    // Column to store the timestamp
    @NotNull(message = "Date is required")
    @Column(nullable = false)
    private LocalDate date;

    // Column to store description
    private String description;
}
