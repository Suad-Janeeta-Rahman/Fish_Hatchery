
package com.example.fish_hatchery.nihal_2520920.user.feed_inventory_controller;

import javafx.event.ActionEvent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FeedExpiryController {

    @FXML
    private TextField feedIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private ComboBox<String> feedTypeComboBox;

    @FXML
    private TextField quantityTextField;

    @FXML
    private DatePicker expiryDatePicker;

    @FXML
    private ComboBox<String> expiryStatusComboBox;

    @FXML
    private TextArea remarksTextArea;

    @FXML
    private TextField searchTextField;

    @FXML
    private ComboBox<String> filterStatusComboBox;

    @FXML
    private TableView<FeedExpiry> feedExpiryTableView;

    @FXML
    private TableColumn<FeedExpiry, String> feedIdColumn;

    @FXML
    private TableColumn<FeedExpiry, String> feedNameColumn;

    @FXML
    private TableColumn<FeedExpiry, String> feedTypeColumn;

    @FXML
    private TableColumn<FeedExpiry, Double> quantityColumn;

    @FXML
    private TableColumn<FeedExpiry, LocalDate> expiryDateColumn;

    @FXML
    private TableColumn<FeedExpiry, String> expiryStatusColumn;

    @FXML
    private TableColumn<FeedExpiry, String> remarksColumn;

    private ObservableList<FeedExpiry> feedExpiryList =
            FXCollections.observableArrayList();

    private ObservableList<FeedExpiry> searchList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        feedTypeComboBox.setItems(FXCollections.observableArrayList(
                "Floating Feed", "Sinking Feed", "Starter Feed",
                "Grower Feed", "Finisher Feed", "Other"
        ));

        expiryStatusComboBox.setItems(FXCollections.observableArrayList(
                "Valid", "Expiring Soon", "Expired"
        ));

        filterStatusComboBox.setItems(FXCollections.observableArrayList(
                "All", "Valid", "Expiring Soon", "Expired"
        ));

        filterStatusComboBox.setValue("All");

        feedIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        feedTypeColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedType"));

        quantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("quantity"));

        expiryDateColumn.setCellValueFactory(
                new PropertyValueFactory<>("expiryDate"));

        expiryStatusColumn.setCellValueFactory(
                new PropertyValueFactory<>("expiryStatus"));

        remarksColumn.setCellValueFactory(
                new PropertyValueFactory<>("remarks"));

        feedExpiryTableView.setItems(feedExpiryList);
    }

    @FXML
    private void handleAddFeed(ActionEvent event) {

        try {
            String feedId = feedIdTextField.getText();
            String feedName = feedNameTextField.getText();
            String feedType = feedTypeComboBox.getValue();
            double quantity = Double.parseDouble(
                    quantityTextField.getText());
            LocalDate expiryDate = expiryDatePicker.getValue();
            String expiryStatus = expiryStatusComboBox.getValue();
            String remarks = remarksTextArea.getText();

            if (feedId.isEmpty() || feedName.isEmpty()
                    || feedType == null || expiryDate == null
                    || expiryStatus == null) {

                showAlert("Error", "Please fill in all required fields.");
                return;
            }

            FeedExpiry feed = new FeedExpiry(
                    feedId, feedName, feedType, quantity,
                    expiryDate, expiryStatus, remarks
            );

            feedExpiryList.add(feed);

            showAlert("Success", "Feed expiry record added successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter a valid quantity.");
        }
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

        searchList.clear();

        String keyword = searchTextField.getText().toLowerCase();
        String selectedStatus = filterStatusComboBox.getValue();

        for (FeedExpiry feed : feedExpiryList) {

            boolean matchesSearch =
                    feed.getFeedId().toLowerCase().contains(keyword)
                            || feed.getFeedName().toLowerCase().contains(keyword)
                            || feed.getFeedType().toLowerCase().contains(keyword);

            boolean matchesStatus =
                    selectedStatus == null
                            || selectedStatus.equals("All")
                            || feed.getExpiryStatus().equals(selectedStatus);

            if (matchesSearch && matchesStatus) {
                searchList.add(feed);
            }
        }

        feedExpiryTableView.setItems(searchList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        filterStatusComboBox.setValue("All");

        feedExpiryTableView.setItems(feedExpiryList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        feedIdTextField.clear();
        feedNameTextField.clear();
        feedTypeComboBox.setValue(null);
        quantityTextField.clear();
        expiryDatePicker.setValue(null);
        expiryStatusComboBox.setValue(null);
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
