
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class SalaryPaymentController {

    @FXML
    private TextField paymentIdTextField;

    @FXML
    private TextField employeeNameTextField;

    @FXML
    private TextField salaryAmountTextField;

    @FXML
    private DatePicker paymentDatePicker;

    @FXML
    private ComboBox<String> paymentStatusComboBox;

    @FXML
    private TextArea descriptionTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<SalaryPayment> paymentTableView;

    @FXML
    private TableColumn<SalaryPayment, String> paymentIdColumn;

    @FXML
    private TableColumn<SalaryPayment, String> employeeNameColumn;

    @FXML
    private TableColumn<SalaryPayment, Double> salaryAmountColumn;

    @FXML
    private TableColumn<SalaryPayment, LocalDate> paymentDateColumn;

    @FXML
    private TableColumn<SalaryPayment, String> paymentStatusColumn;

    @FXML
    private TableColumn<SalaryPayment, String> descriptionColumn;

    private ObservableList<SalaryPayment> paymentList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        paymentStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Paid",
                        "Pending",
                        "Unpaid"
                )
        );

        paymentIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("paymentId"));

        employeeNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("employeeName"));

        salaryAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("salaryAmount"));

        paymentDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("paymentDate"));

        paymentStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("paymentStatus"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        paymentTableView.setItems(paymentList);
    }

    @FXML
    private void handleAddPayment(ActionEvent event) {

        String paymentId = paymentIdTextField.getText();
        String employeeName = employeeNameTextField.getText();
        String salaryText = salaryAmountTextField.getText();
        LocalDate paymentDate = paymentDatePicker.getValue();
        String paymentStatus = paymentStatusComboBox.getValue();
        String description = descriptionTextArea.getText();

        if (paymentId.isEmpty() || employeeName.isEmpty()
                || salaryText.isEmpty() || paymentDate == null
                || paymentStatus == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        try {

            double salaryAmount = Double.parseDouble(salaryText);

            if (salaryAmount <= 0) {
                showAlert("Invalid Salary",
                        "Salary amount must be greater than zero.");
                return;
            }

            SalaryPayment payment = new SalaryPayment(
                    paymentId,
                    employeeName,
                    salaryAmount,
                    paymentDate,
                    paymentStatus,
                    description
            );

            paymentList.add(payment);

            paymentTableView.refresh();

            showAlert("Success",
                    "Salary payment record added successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter a valid salary amount.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String search = searchTextField.getText().toLowerCase();

        ObservableList<SalaryPayment> resultList =
                FXCollections.observableArrayList();

        for (SalaryPayment payment : paymentList) {

            if (payment.getPaymentId().toLowerCase().contains(search)
                    || payment.getEmployeeName().toLowerCase()
                    .contains(search)
                    || payment.getPaymentStatus().toLowerCase()
                    .contains(search)) {

                resultList.add(payment);
            }
        }

        paymentTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        paymentTableView.setItems(paymentList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        paymentIdTextField.clear();
        employeeNameTextField.clear();
        salaryAmountTextField.clear();
        paymentDatePicker.setValue(null);
        paymentStatusComboBox.setValue(null);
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
