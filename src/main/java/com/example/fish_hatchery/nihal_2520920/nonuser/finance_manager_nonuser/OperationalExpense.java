
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import java.time.LocalDate;

public class OperationalExpense extends FinancialTransaction {

    public OperationalExpense(String expenseId, String expenseCategory,
                              double amount, LocalDate date, String description) {

        super(expenseId, expenseCategory, amount, date, description);
    }

    public String getExpenseId() {
        return getTransactionId();
    }

    public String getExpenseCategory() {
        return getTransactionType();
    }

    public void setExpenseCategory(String expenseCategory) {
        setTransactionType(expenseCategory);
    }

    @Override
    public String toString() {
        return "OperationalExpense{" +
                "expenseId=" + getExpenseId() +
                ", expenseCategory=" + getExpenseCategory() +
                ", amount=" + getAmount() +
                ", date=" + getDate() +
                ", description=" + getDescription() +
                "}";
    }
}
