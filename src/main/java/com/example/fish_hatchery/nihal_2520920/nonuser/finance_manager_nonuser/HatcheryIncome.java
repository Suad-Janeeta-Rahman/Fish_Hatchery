
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import java.time.LocalDate;

public class HatcheryIncome extends FinancialTransaction {

    public HatcheryIncome(String incomeId, String incomeSource,
                          double amount, LocalDate date, String description) {

        super(incomeId, incomeSource, amount, date, description);
    }

    public String getIncomeId() {
        return getTransactionId();
    }

    public String getIncomeSource() {
        return getTransactionType();
    }

    public void setIncomeSource(String incomeSource) {
        setTransactionType(incomeSource);
    }

    @Override
    public String toString() {
        return "HatcheryIncome{" +
                "incomeId=" + getIncomeId() +
                ", incomeSource=" + getIncomeSource() +
                ", amount=" + getAmount() +
                ", date=" + getDate() +
                ", description=" + getDescription() +
                "}";
    }
}
