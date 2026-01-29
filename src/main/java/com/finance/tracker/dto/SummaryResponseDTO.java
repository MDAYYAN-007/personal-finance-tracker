package com.finance.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SummaryResponseDTO {

    private Double totalIncome;
    private Double totalExpense;
    private Double balance;
}
