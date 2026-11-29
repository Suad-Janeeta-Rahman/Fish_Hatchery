
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FinancialTransactionController {

    @FXML
    private TextField transactionIdTextField;

    @FXML
    private ComboBox<String> transactionTypeComboBox;

    @FXML
    private TextField amountTextField;

    @FXML
    private DatePicker transactionDatePicker;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private TableView<FinancialTransaction> transactionTableView;

    @FXML
    private TableColumn<FinancialTransaction, String> transactionIdColumn;

    @FXML
    private TableColumn<FinancialTransaction, String> transactionTypeColumn;

    @FXML
    private TableColumn<FinancialTransaction, Double> amountColumn;

    @FXML
    private TableColumn<FinancialTransaction, LocalDate> dateColumn;

    @FXML
    private TableColumn<FinancialTransaction, String> descriptionColumn;

    private ObservableList<FinancialTransaction> transactionList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        transactionTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Income",
                        "Expense"
                )
        );

        transactionIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionId"));

        transactionTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("transactionType"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        transactionTableView.setItems(transactionList);
    }

    @FXML
    private void handleAddTransaction(ActionEvent event) {

        String transactionId = transactionIdTextField.getText();
        String transactionType = transactionTypeComboBox.getValue();
        String amountText = amountTextField.getText();
        LocalDate date = transactionDatePicker.getValue();
        String description = descriptionTextArea.getText();

        if (transactionId.isEmpty() || transactionType == null
                || amountText.isEmpty() || date == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        try {

            double amount = Double.parseDouble(amountText);

            if (amount <= 0) {
                showAlert("Invalid Amount",
                        "Amount must be greater than zero.");
                return;
            }

            FinancialTransaction transaction =
                    new FinancialTransaction( transactionId, transactionType,
                            amount, date, description );

            transactionList.add(transaction);

            transactionTableView.refresh();

            showAlert("Success",
                    "Financial transaction recorded successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter a valid numeric amount.");
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {

        transactionIdTextField.clear();
        transactionTypeComboBox.setValue(null);
        amountTextField.clear();
        transactionDatePicker.setValue(null);
        descriptionTextArea.clear();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
