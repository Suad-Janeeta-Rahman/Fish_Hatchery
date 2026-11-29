
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ReceivedFeedSupplyController {

    @FXML
    private TextField supplyIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private TextField supplierNameTextField;

    @FXML
    private TextField quantityTextField;

    @FXML
    private ComboBox<String> unitComboBox;

    @FXML
    private TextField unitPriceTextField;

    @FXML
    private DatePicker receivedDatePicker;

    @FXML
    private DatePicker expiryDatePicker;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<ReceivedFeedSupply> supplyTableView;

    @FXML
    private TableColumn<ReceivedFeedSupply, String> supplyIdColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, String> feedNameColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, String> supplierNameColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, Double> quantityColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, String> unitColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, Double> unitPriceColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, Double> totalCostColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, LocalDate> receivedDateColumn;

    @FXML
    private TableColumn<ReceivedFeedSupply, LocalDate> expiryDateColumn;

    private ObservableList<ReceivedFeedSupply> supplyList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        supplyIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("supplyId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        supplierNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("supplierName"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        unitColumn.setCellValueFactory(
                new PropertyValueFactory<>("unit"));

        unitPriceColumn.setCellValueFactory(
                new PropertyValueFactory<>("unitPrice"));

        totalCostColumn.setCellValueFactory(
                new PropertyValueFactory<>("totalCost"));

        receivedDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("receivedDate"));

        expiryDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("expiryDate"));

        supplyTableView.setItems(supplyList);
    }

    @FXML
    private void handleAddSupply(ActionEvent event) {

        String supplyId = supplyIdTextField.getText();
        String feedName = feedNameTextField.getText();
        String supplierName = supplierNameTextField.getText();
        String quantityText = quantityTextField.getText();
        String unit = unitComboBox.getValue();
        String unitPriceText = unitPriceTextField.getText();

        LocalDate receivedDate = receivedDatePicker.getValue();
        LocalDate expiryDate = expiryDatePicker.getValue();

        String remarks = remarksTextArea.getText();

        if (supplyId.isEmpty() || feedName.isEmpty()
                || supplierName.isEmpty() || quantityText.isEmpty()
                || unit == null || unitPriceText.isEmpty()
                || receivedDate == null || expiryDate == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        if (expiryDate.isBefore(receivedDate)) {

            showAlert("Invalid Date",
                    "Expiry date cannot be before received date.");
            return;
        }

        try {

            double quantity = Double.parseDouble(quantityText);
            double unitPrice = Double.parseDouble(unitPriceText);

            if (quantity <= 0 || unitPrice <= 0) {

                showAlert("Invalid Input",
                        "Quantity and unit price must be greater than zero.");
                return;
            }

            ReceivedFeedSupply supply = new ReceivedFeedSupply(
                    supplyId,
                    feedName,
                    supplierName,
                    quantity,
                    unit,
                    unitPrice,
                    receivedDate,
                    expiryDate,
                    remarks
            );

            supplyList.add(supply);

            supplyTableView.refresh();

            showAlert("Success",
                    "Feed supply recorded successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter valid numeric values.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String search = searchTextField.getText().toLowerCase();

        ObservableList<ReceivedFeedSupply> resultList =
                FXCollections.observableArrayList();

        for (ReceivedFeedSupply supply : supplyList) {

            if (supply.getSupplyId().toLowerCase().contains(search)
                    || supply.getFeedName().toLowerCase().contains(search)
                    || supply.getSupplierName().toLowerCase()
                    .contains(search)) {

                resultList.add(supply);
            }
        }

        supplyTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        supplyTableView.setItems(supplyList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        supplyIdTextField.clear();
        feedNameTextField.clear();
        supplierNameTextField.clear();
        quantityTextField.clear();
        unitComboBox.setValue(null);
        unitPriceTextField.clear();
        receivedDatePicker.setValue(null);
        expiryDatePicker.setValue(null);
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
