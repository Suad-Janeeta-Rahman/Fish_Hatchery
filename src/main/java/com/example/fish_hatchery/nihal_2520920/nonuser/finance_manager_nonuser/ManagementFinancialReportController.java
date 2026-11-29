
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ManagementFinancialReportController {

    @FXML
    private TextField reportIdTextField;

    @FXML
    private ComboBox<String> reportTypeComboBox;

    @FXML
    private TextField reportingPeriodTextField;

    @FXML
    private TextField totalIncomeTextField;

    @FXML
    private TextField totalExpensesTextField;

    @FXML
    private TextField totalSalaryTextField;

    @FXML
    private DatePicker reportDatePicker;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<ManagementFinancialReport> reportTableView;

    @FXML
    private TableColumn<ManagementFinancialReport, String> reportIdColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, String> reportTypeColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, String> reportingPeriodColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, Double> totalIncomeColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, Double> totalExpensesColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, Double> totalSalaryColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, LocalDate> reportDateColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, Double> netBalanceColumn;

    @FXML
    private TableColumn<ManagementFinancialReport, String> remarksColumn;

    private ObservableList<ManagementFinancialReport> reportList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        reportTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Daily",
                        "Weekly",
                        "Monthly",
                        "Yearly"
                )
        );

        reportIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportId"));

        reportTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportType"));

        reportingPeriodColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportingPeriod"));

        totalIncomeColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalIncome"));

        totalExpensesColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalExpenses"));

        totalSalaryColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalSalary"));

        reportDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportDate"));

        netBalanceColumn.setCellValueFactory(
                new PropertyValueFactory<>("netBalance"));

        remarksColumn.setCellValueFactory(
                new PropertyValueFactory<>("remarks"));

        reportTableView.setItems(reportList);
    }

    @FXML
    private void handleAddReport(ActionEvent event) {

        String reportId = reportIdTextField.getText();
        String reportType = reportTypeComboBox.getValue();
        String reportingPeriod = reportingPeriodTextField.getText();
        String incomeText = totalIncomeTextField.getText();
        String expensesText = totalExpensesTextField.getText();
        String salaryText = totalSalaryTextField.getText();
        LocalDate reportDate = reportDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        if (reportId.isEmpty() || reportType == null
                || reportingPeriod.isEmpty()
                || incomeText.isEmpty() || expensesText.isEmpty()
                || salaryText.isEmpty() || reportDate == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        try {

            double totalIncome = Double.parseDouble(incomeText);
            double totalExpenses = Double.parseDouble(expensesText);
            double totalSalary = Double.parseDouble(salaryText);

            if (totalIncome < 0 || totalExpenses < 0
                    || totalSalary < 0) {

                showAlert("Invalid Amount",
                        "Financial amounts cannot be negative.");
                return;
            }

            ManagementFinancialReport report =
                    new ManagementFinancialReport(
                            reportId,
                            reportType,
                            reportingPeriod,
                            totalIncome,
                            totalExpenses,
                            totalSalary,
                            reportDate,
                            remarks
                    );

            reportList.add(report);

            reportTableView.refresh();

            showAlert("Success",
                    "Financial report created successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter valid financial amounts.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String search = searchTextField.getText().toLowerCase();

        ObservableList<ManagementFinancialReport> resultList =
                FXCollections.observableArrayList();

        for (ManagementFinancialReport report : reportList) {

            if (report.getReportId().toLowerCase().contains(search)
                    || report.getReportType().toLowerCase()
                    .contains(search)
                    || report.getReportingPeriod().toLowerCase()
                    .contains(search)) {

                resultList.add(report);
            }
        }

        reportTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        reportTableView.setItems(reportList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        reportIdTextField.clear();
        reportTypeComboBox.setValue(null);
        reportingPeriodTextField.clear();
        totalIncomeTextField.clear();
        totalExpensesTextField.clear();
        totalSalaryTextField.clear();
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
