
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PurchaseExpenseRequestController {

    @FXML
    private TextField searchTextField;

    @FXML
    private ComboBox<String> filterStatusComboBox;

    @FXML
    private ComboBox<String> requestStatusComboBox;

    @FXML
    private TableView<PurchaseExpenseRequest> requestTableView;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> requestIdColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> requestTypeColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> categoryColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> requesterNameColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, Double> amountColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, LocalDate> requestDateColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> priorityColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> statusColumn;

    @FXML
    private TableColumn<PurchaseExpenseRequest, String> descriptionColumn;

    private ObservableList<PurchaseExpenseRequest> requestList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        filterStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "All", "Pending", "Approved", "Rejected"
                )
        );

        requestStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Pending", "Approved", "Rejected"
                )
        );

        requestIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestId"));

        requestTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestType"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        requesterNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("requesterName"));

        amountColumn.setCellValueFactory(
                new PropertyValueFactory<>("amount"));

        requestDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestDate"));

        priorityColumn.setCellValueFactory(
                new PropertyValueFactory<>("priority"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        descriptionColumn.setCellValueFactory(
                new PropertyValueFactory<>("description"));

        requestTableView.setItems(requestList);
    }

    @FXML
    private void handleUpdateStatus(ActionEvent event) {

        PurchaseExpenseRequest selectedRequest =
                requestTableView.getSelectionModel().getSelectedItem();

        String newStatus = requestStatusComboBox.getValue();

        if (selectedRequest == null) {

            showAlert("Selection Error",
                    "Please select a request from the table.");
            return;
        }

        if (newStatus == null) {

            showAlert("Validation Error",
                    "Please select a request status.");
            return;
        }

        selectedRequest.setStatus(newStatus);

        requestTableView.refresh();

        showAlert("Success",
                "Request status updated successfully.");
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        applyFilters();
    }

    @FXML
    private void handleFilter(ActionEvent event) {

        applyFilters();
    }

    private void applyFilters() {

        String search = searchTextField.getText().toLowerCase();
        String selectedStatus = filterStatusComboBox.getValue();

        ObservableList<PurchaseExpenseRequest> resultList =
                FXCollections.observableArrayList();

        for (PurchaseExpenseRequest request : requestList) {

            boolean matchesSearch =
                    request.getRequestId().toLowerCase().contains(search)
                            || request.getRequestType().toLowerCase()
                            .contains(search)
                            || request.getCategory().toLowerCase()
                            .contains(search)
                            || request.getRequesterName().toLowerCase()
                            .contains(search);

            boolean matchesStatus =
                    selectedStatus == null
                            || selectedStatus.equals("All")
                            || request.getStatus().equalsIgnoreCase(selectedStatus);

            if (matchesSearch && matchesStatus) {
                resultList.add(request);
            }
        }

        requestTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        filterStatusComboBox.setValue("All");
        requestTableView.setItems(requestList);
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
