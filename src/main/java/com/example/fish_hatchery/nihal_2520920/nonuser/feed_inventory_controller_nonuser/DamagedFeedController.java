
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class DamagedFeedController {

    @FXML
    private TextField recordIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private TextField quantityTextField;

    @FXML
    private ComboBox<String> unitComboBox;

    @FXML
    private ComboBox<String> damageTypeComboBox;

    @FXML
    private TextField reasonTextField;

    @FXML
    private DatePicker reportDatePicker;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<DamagedFeed> damagedFeedTableView;

    @FXML
    private TableColumn<DamagedFeed, String> recordIdColumn;

    @FXML
    private TableColumn<DamagedFeed, String> feedNameColumn;

    @FXML
    private TableColumn<DamagedFeed, Double> quantityColumn;

    @FXML
    private TableColumn<DamagedFeed, String> unitColumn;

    @FXML
    private TableColumn<DamagedFeed, String> damageTypeColumn;

    @FXML
    private TableColumn<DamagedFeed, String> reasonColumn;

    @FXML
    private TableColumn<DamagedFeed, LocalDate> reportDateColumn;

    @FXML
    private TableColumn<DamagedFeed, String> remarksColumn;

    private ObservableList<DamagedFeed> damagedFeedList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        unitComboBox.setItems(FXCollections.observableArrayList(
                "Kg", "Bag", "Ton", "Packet"
        ));

        damageTypeComboBox.setItems(FXCollections.observableArrayList(
                "Damaged", "Expired", "Contaminated", "Other"
        ));

        recordIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("recordId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        unitColumn.setCellValueFactory(
                new PropertyValueFactory<>("unit"));

        damageTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("damageType"));

        reasonColumn.setCellValueFactory(
                new PropertyValueFactory<>("reason"));

        reportDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("reportDate"));

        remarksColumn.setCellValueFactory(
                new PropertyValueFactory<>("remarks"));

        damagedFeedTableView.setItems(damagedFeedList);
    }

    @FXML
    private void handleAddRecord(ActionEvent event) {

        try {
            String recordId = recordIdTextField.getText();
            String feedName = feedNameTextField.getText();

            double quantity =
                    Double.parseDouble(quantityTextField.getText());

            String unit = unitComboBox.getValue();
            String damageType = damageTypeComboBox.getValue();
            String reason = reasonTextField.getText();

            LocalDate reportDate = reportDatePicker.getValue();

            String remarks = remarksTextArea.getText();

            if (recordId.isEmpty()
                    || feedName.isEmpty()
                    || unit == null
                    || damageType == null
                    || reason.isEmpty()
                    || reportDate == null) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            if (quantity <= 0) {
                showAlert("Error", "Quantity must be greater than zero.");
                return;
            }

            DamagedFeed damagedFeed = new DamagedFeed(
                    recordId,
                    feedName,
                    quantity,
                    unit,
                    damageType,
                    reason,
                    reportDate,
                    remarks
            );

            damagedFeedList.add(damagedFeed);

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid quantity.");
        }
    }

    @FXML
    private void handleUpdateRecord(ActionEvent event) {

        DamagedFeed selectedRecord =
                damagedFeedTableView.getSelectionModel().getSelectedItem();

        if (selectedRecord == null) {
            showAlert("Error", "Please select a record first.");
            return;
        }

        try {
            String feedName = feedNameTextField.getText();

            double quantity =
                    Double.parseDouble(quantityTextField.getText());

            String unit = unitComboBox.getValue();
            String damageType = damageTypeComboBox.getValue();
            String reason = reasonTextField.getText();

            LocalDate reportDate = reportDatePicker.getValue();

            String remarks = remarksTextArea.getText();

            if (feedName.isEmpty()
                    || unit == null
                    || damageType == null
                    || reason.isEmpty()
                    || reportDate == null) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            if (quantity <= 0) {
                showAlert("Error", "Quantity must be greater than zero.");
                return;
            }

            selectedRecord.setFeedName(feedName);
            selectedRecord.setQuantity(quantity);
            selectedRecord.setUnit(unit);
            selectedRecord.setDamageType(damageType);
            selectedRecord.setReason(reason);
            selectedRecord.setReportDate(reportDate);
            selectedRecord.setRemarks(remarks);

            damagedFeedTableView.refresh();

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid quantity.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String searchValue =
                searchTextField.getText().toLowerCase();

        ObservableList<DamagedFeed> searchList =
                FXCollections.observableArrayList();

        for (DamagedFeed record : damagedFeedList) {

            if (record.getRecordId().toLowerCase().contains(searchValue)
                    || record.getFeedName().toLowerCase().contains(searchValue)
                    || record.getDamageType().toLowerCase().contains(searchValue)
                    || record.getReason().toLowerCase().contains(searchValue)) {

                searchList.add(record);
            }
        }

        damagedFeedTableView.setItems(searchList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        damagedFeedTableView.setItems(damagedFeedList);
        damagedFeedTableView.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleClear(ActionEvent event) {
        handleClear();
    }

    private void handleClear() {

        recordIdTextField.clear();
        feedNameTextField.clear();
        quantityTextField.clear();
        unitComboBox.setValue(null);
        damageTypeComboBox.setValue(null);
        reasonTextField.clear();
        reportDatePicker.setValue(null);
        remarksTextArea.clear();

        damagedFeedTableView.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
