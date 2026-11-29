
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FeedSupplyRequestController {

    @FXML
    private TextField requestIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private TextField requesterNameTextField;

    @FXML
    private TextField requestedQuantityTextField;

    @FXML
    private ComboBox<String> unitComboBox;

    @FXML
    private DatePicker requestDatePicker;

    @FXML
    private ComboBox<String> priorityComboBox;

    @FXML
    private ComboBox<String> statusComboBox;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private ComboBox<String> filterStatusComboBox;

    @FXML
    private TableView<FeedSupplyRequest> requestTableView;

    @FXML
    private TableColumn<FeedSupplyRequest, String> requestIdColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> feedNameColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> requesterNameColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, Double> requestedQuantityColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> unitColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, LocalDate> requestDateColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> priorityColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> statusColumn;

    @FXML
    private TableColumn<FeedSupplyRequest, String> remarksColumn;

    private ObservableList<FeedSupplyRequest> requestList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        unitComboBox.setItems(FXCollections.observableArrayList(
                "Kg", "Bag", "Ton", "Packet"
        ));

        priorityComboBox.setItems(FXCollections.observableArrayList(
                "Low", "Medium", "High", "Urgent"
        ));

        statusComboBox.setItems(FXCollections.observableArrayList(
                "Pending", "Approved", "Rejected"
        ));

        filterStatusComboBox.setItems(FXCollections.observableArrayList(
                "All", "Pending", "Approved", "Rejected"
        ));

        filterStatusComboBox.setValue("All");

        requestIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        requesterNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("requesterName"));

        requestedQuantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestedQuantity"));

        unitColumn.setCellValueFactory(
                new PropertyValueFactory<>("unit"));

        requestDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("requestDate"));

        priorityColumn.setCellValueFactory(
                new PropertyValueFactory<>("priority"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        remarksColumn.setCellValueFactory(
                new PropertyValueFactory<>("remarks"));

        requestTableView.setItems(requestList);
    }

    @FXML
    private void handleAddRequest(ActionEvent event) {

        try {
            String requestId = requestIdTextField.getText();
            String feedName = feedNameTextField.getText();
            String requesterName = requesterNameTextField.getText();

            double requestedQuantity =
                    Double.parseDouble(requestedQuantityTextField.getText());

            String unit = unitComboBox.getValue();
            LocalDate requestDate = requestDatePicker.getValue();
            String priority = priorityComboBox.getValue();
            String status = statusComboBox.getValue();
            String remarks = remarksTextArea.getText();

            if (requestId.isEmpty()
                    || feedName.isEmpty()
                    || requesterName.isEmpty()
                    || unit == null
                    || requestDate == null
                    || priority == null
                    || status == null) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            if (requestedQuantity <= 0) {
                showAlert("Error", "Requested quantity must be greater than zero.");
                return;
            }

            FeedSupplyRequest request = new FeedSupplyRequest(
                    requestId,
                    feedName,
                    requesterName,
                    requestedQuantity,
                    unit,
                    requestDate,
                    priority,
                    status,
                    remarks
            );

            requestList.add(request);

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid requested quantity.");
        }
    }

    @FXML
    private void handleUpdateStatus(ActionEvent event) {

        FeedSupplyRequest selectedRequest =
                requestTableView.getSelectionModel().getSelectedItem();

        if (selectedRequest == null) {
            showAlert("Error", "Please select a request first.");
            return;
        }

        String newStatus = statusComboBox.getValue();

        if (newStatus == null) {
            showAlert("Error", "Please select a request status.");
            return;
        }

        selectedRequest.setStatus(newStatus);

        requestTableView.refresh();

        handleClear();
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String searchValue = searchTextField.getText().toLowerCase();

        ObservableList<FeedSupplyRequest> searchList =
                FXCollections.observableArrayList();

        for (FeedSupplyRequest request : requestList) {

            if (request.getRequestId().toLowerCase().contains(searchValue)
                    || request.getFeedName().toLowerCase().contains(searchValue)
                    || request.getRequesterName().toLowerCase().contains(searchValue)
                    || request.getStatus().toLowerCase().contains(searchValue)) {

                searchList.add(request);
            }
        }

        requestTableView.setItems(searchList);
    }

    @FXML
    private void handleFilter(ActionEvent event) {

        applyFilters();
    }

    private void applyFilters() {

        String selectedStatus = filterStatusComboBox.getValue();

        ObservableList<FeedSupplyRequest> filteredList =
                FXCollections.observableArrayList();

        for (FeedSupplyRequest request : requestList) {

            if (selectedStatus == null
                    || selectedStatus.equals("All")
                    || request.getStatus().equals(selectedStatus)) {

                filteredList.add(request);
            }
        }

        requestTableView.setItems(filteredList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        filterStatusComboBox.setValue("All");

        requestTableView.setItems(requestList);

        requestTableView.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleClear(ActionEvent event) {

        handleClear();
    }

    private void handleClear() {

        requestIdTextField.clear();
        feedNameTextField.clear();
        requesterNameTextField.clear();
        requestedQuantityTextField.clear();
        unitComboBox.setValue(null);
        requestDatePicker.setValue(null);
        priorityComboBox.setValue(null);
        statusComboBox.setValue(null);
        remarksTextArea.clear();

        requestTableView.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
