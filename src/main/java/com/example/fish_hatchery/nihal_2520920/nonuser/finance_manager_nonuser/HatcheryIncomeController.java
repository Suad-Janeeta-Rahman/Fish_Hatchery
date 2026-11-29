
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class HatcheryIncomeController {

    @FXML
    private TextField incomeIdTextField;

    @FXML
    private TextField incomeSourceTextField;

    @FXML
    private TextField amountTextField;

    @FXML
    private DatePicker incomeDatePicker;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private TableView<HatcheryIncome> incomeTableView;

    @FXML
    private TableColumn<HatcheryIncome, String> incomeIdColumn;

    @FXML
    private TableColumn<HatcheryIncome, String> incomeSourceColumn;

    @FXML
    private TableColumn<HatcheryIncome, Double> amountColumn;

    @FXML
    private TableColumn<HatcheryIncome, LocalDate> dateColumn;

    @FXML
    private TableColumn<HatcheryIncome, String> descriptionColumn;

    private ObservableList<HatcheryIncome> incomeList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        incomeIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("incomeId"));

        incomeSourceColumn.setCellValueFactory(
                new PropertyValueFactory<>("incomeSource"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        dateColumn.setCellValueFactory(
                new PropertyValueFactory<>("date"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        incomeTableView.setItems(incomeList);
    }

    @FXML
    private void handleAddIncome(ActionEvent event) {

        String incomeId = incomeIdTextField.getText();
        String incomeSource = incomeSourceTextField.getText();
        String amountText = amountTextField.getText();
        LocalDate date = incomeDatePicker.getValue();
        String description = descriptionTextArea.getText();

        if (incomeId.isEmpty() || incomeSource.isEmpty()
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

            HatcheryIncome income = new HatcheryIncome(
                    incomeId,
                    incomeSource,
                    amount,
                    date,
                    description
            );

            incomeList.add(income);

            incomeTableView.refresh();

            showAlert("Success",
                    "Hatchery income recorded successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter a valid numeric amount.");
        }
    }

    @FXML
    private void handleClear(ActionEvent event) {

        incomeIdTextField.clear();
        incomeSourceTextField.clear();
        amountTextField.clear();
        incomeDatePicker.setValue(null);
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
