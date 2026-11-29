
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FeedDistributionController {

    @FXML
    private TextField distributionIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private TextField recipientNameTextField;

    @FXML
    private TextField quantityTextField;

    @FXML
    private ComboBox<String> unitComboBox;

    @FXML
    private DatePicker distributionDatePicker;

    @FXML
    private TextField purposeTextField;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<FeedDistribution> distributionTableView;

    @FXML
    private TableColumn<FeedDistribution, String> distributionIdColumn;

    @FXML
    private TableColumn<FeedDistribution, String> feedNameColumn;

    @FXML
    private TableColumn<FeedDistribution, String> recipientNameColumn;

    @FXML
    private TableColumn<FeedDistribution, Double> quantityColumn;

    @FXML
    private TableColumn<FeedDistribution, String> unitColumn;

    @FXML
    private TableColumn<FeedDistribution, LocalDate> distributionDateColumn;

    @FXML
    private TableColumn<FeedDistribution, String> purposeColumn;

    @FXML
    private TableColumn<FeedDistribution, String> remarksColumn;

    private ObservableList<FeedDistribution> distributionList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        unitComboBox.setItems(FXCollections.observableArrayList(
                "Kg", "Bag", "Ton", "Packet"
        ));

        distributionIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("distributionId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        recipientNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("recipientName"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        unitColumn.setCellValueFactory(
                new PropertyValueFactory<>("unit"));

        distributionDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("distributionDate"));

        purposeColumn.setCellValueFactory(
                new PropertyValueFactory<>("purpose"));

        remarksColumn.setCellValueFactory(
                new PropertyValueFactory<>("remarks"));

        distributionTableView.setItems(distributionList);
    }

    @FXML
    private void handleAddDistribution(ActionEvent event) {

        try {
            String distributionId =
                    distributionIdTextField.getText();

            String feedName =
                    feedNameTextField.getText();

            String recipientName =
                    recipientNameTextField.getText();

            double quantity =
                    Double.parseDouble(quantityTextField.getText());

            String unit = unitComboBox.getValue();

            LocalDate distributionDate =
                    distributionDatePicker.getValue();

            String purpose = purposeTextField.getText();

            String remarks = remarksTextArea.getText();

            if (distributionId.isEmpty()
                    || feedName.isEmpty()
                    || recipientName.isEmpty()
                    || unit == null
                    || distributionDate == null
                    || purpose.isEmpty()) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            if (quantity <= 0) {
                showAlert("Error", "Quantity must be greater than zero.");
                return;
            }

            FeedDistribution distribution = new FeedDistribution(
                    distributionId,
                    feedName,
                    recipientName,
                    quantity,
                    unit,
                    distributionDate,
                    purpose,
                    remarks
            );

            distributionList.add(distribution);

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid quantity.");
        }
    }

    @FXML
    private void handleUpdateDistribution(ActionEvent event) {

        FeedDistribution selectedDistribution =
                distributionTableView.getSelectionModel().getSelectedItem();

        if (selectedDistribution == null) {
            showAlert("Error", "Please select a distribution record.");
            return;
        }

        try {
            String feedName = feedNameTextField.getText();
            String recipientName = recipientNameTextField.getText();

            double quantity =
                    Double.parseDouble(quantityTextField.getText());

            String unit = unitComboBox.getValue();

            LocalDate distributionDate =
                    distributionDatePicker.getValue();

            String purpose = purposeTextField.getText();
            String remarks = remarksTextArea.getText();

            if (feedName.isEmpty()
                    || recipientName.isEmpty()
                    || unit == null
                    || distributionDate == null
                    || purpose.isEmpty()) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            if (quantity <= 0) {
                showAlert("Error", "Quantity must be greater than zero.");
                return;
            }

            selectedDistribution.setFeedName(feedName);
            selectedDistribution.setRecipientName(recipientName);
            selectedDistribution.setQuantity(quantity);
            selectedDistribution.setUnit(unit);
            selectedDistribution.setDistributionDate(distributionDate);
            selectedDistribution.setPurpose(purpose);
            selectedDistribution.setRemarks(remarks);

            distributionTableView.refresh();

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid quantity.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String searchValue =
                searchTextField.getText().toLowerCase();

        ObservableList<FeedDistribution> searchList =
                FXCollections.observableArrayList();

        for (FeedDistribution distribution : distributionList) {

            if (distribution.getDistributionId().toLowerCase()
                    .contains(searchValue)
                    || distribution.getFeedName().toLowerCase()
                    .contains(searchValue)
                    || distribution.getRecipientName().toLowerCase()
                    .contains(searchValue)
                    || distribution.getPurpose().toLowerCase()
                    .contains(searchValue)) {

                searchList.add(distribution);
            }
        }

        distributionTableView.setItems(searchList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        distributionTableView.setItems(distributionList);
        distributionTableView.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleClear(ActionEvent event) {
        handleClear();
    }

    private void handleClear() {

        distributionIdTextField.clear();
        feedNameTextField.clear();
        recipientNameTextField.clear();
        quantityTextField.clear();
        unitComboBox.setValue(null);
        distributionDatePicker.setValue(null);
        purposeTextField.clear();
        remarksTextArea.clear();

        distributionTableView.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
