
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FinancialStatusController {

    @FXML
    private TextField statusIdTextField;

    @FXML
    private ComboBox<String> financialPeriodComboBox;

    @FXML
    private TextField totalIncomeTextField;

    @FXML
    private TextField totalExpensesTextField;

    @FXML
    private TextField totalSalaryTextField;

    @FXML
    private TextField netBalanceTextField;

    @FXML
    private DatePicker reportDatePicker;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<FinancialStatus> financialStatusTableView;

    @FXML
    private TableColumn<FinancialStatus, String> statusIdColumn;

    @FXML
    private TableColumn<FinancialStatus, String> financialPeriodColumn;

    @FXML
    private TableColumn<FinancialStatus, Double> totalIncomeColumn;

    @FXML
    private TableColumn<FinancialStatus, Double> totalExpensesColumn;

    @FXML
    private TableColumn<FinancialStatus, Double> totalSalaryColumn;

    @FXML
    private TableColumn<FinancialStatus, Double> netBalanceColumn;

    @FXML
    private TableColumn<FinancialStatus, LocalDate> reportDateColumn;

    private ObservableList<FinancialStatus> statusList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        financialPeriodComboBox.setItems(
                FXCollections.observableArrayList(
                        "Daily", "Weekly", "Monthly", "Yearly"
                )
        );

        statusIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("statusId"));

        financialPeriodColumn.setCellValueFactory(
                new PropertyValueFactory<>("financialPeriod"));

        totalIncomeColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalIncome"));

        totalExpensesColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalExpenses"));

        totalSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalSalary"));

        netBalanceColumn.setCellValueFactory(
                new PropertyValueFactory<>("netBalance"));

        reportDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportDate"));

        financialStatusTableView.setItems(statusList);
    }

    @FXML
    private void handleCalculateStatus(ActionEvent event) {

        try {

            double income = Double.parseDouble(
                    totalIncomeTextField.getText());

            double expenses = Double.parseDouble(
                    totalExpensesTextField.getText());

            double salary = Double.parseDouble(
                    totalSalaryTextField.getText());

            double balance = income - (expenses + salary);

            netBalanceTextField.setText(String.valueOf(balance));

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Enter valid numbers for income, expenses and salary.");
        }
    }

    @FXML
    private void handleAddStatus(ActionEvent event) {

        String statusId = statusIdTextField.getText();
        String period = financialPeriodComboBox.getValue();
        LocalDate reportDate = reportDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        if (statusId.isEmpty() || period == null
                || reportDate == null
                || totalIncomeTextField.getText().isEmpty()
                || totalExpensesTextField.getText().isEmpty()
                || totalSalaryTextField.getText().isEmpty()) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        try {

            double income = Double.parseDouble(
                    totalIncomeTextField.getText());

            double expenses = Double.parseDouble(
                    totalExpensesTextField.getText());

            double salary = Double.parseDouble(
                    totalSalaryTextField.getText());

            if (income < 0 || expenses < 0 || salary < 0) {
                showAlert("Invalid Amount",
                        "Financial amounts cannot be negative.");
                return;
            }

            FinancialStatus status = new FinancialStatus(
                    statusId,
                    period,
                    income,
                    expenses,
                    salary,
                    reportDate,
                    remarks
            );

            statusList.add(status);
            financialStatusTableView.refresh();

            showAlert("Success",
                    "Financial status added successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter valid financial amounts.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String search = searchTextField.getText().toLowerCase();

        ObservableList<FinancialStatus> resultList =
                FXCollections.observableArrayList();

        for (FinancialStatus status : statusList) {

            if (status.getStatusId().toLowerCase().contains(search)
                    || status.getFinancialPeriod().toLowerCase()
                    .contains(search)) {

                resultList.add(status);
            }
        }

        financialStatusTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        financialStatusTableView.setItems(statusList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        statusIdTextField.clear();
        financialPeriodComboBox.setValue(null);
        totalIncomeTextField.clear();
        totalExpensesTextField.clear();
        totalSalaryTextField.clear();
        netBalanceTextField.clear();
        reportDatePicker.setValue(null);
        remarksTextArea.clear();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
