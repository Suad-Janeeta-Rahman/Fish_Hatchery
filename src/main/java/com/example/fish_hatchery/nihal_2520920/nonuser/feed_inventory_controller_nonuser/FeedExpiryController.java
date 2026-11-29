
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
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

    @FXML
    public void initialize() {

        feedTypeComboBox.setItems(
                FXCollections.observableArrayList(
                        "Floating Feed",
                        "Sinking Feed",
                        "Starter Feed",
                        "Grower Feed",
                        "Finisher Feed",
                        "Other"
                )
        );

        expiryStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "Valid",
                        "Expiring Soon",
                        "Expired"
                )
        );

        filterStatusComboBox.setItems(
                FXCollections.observableArrayList(
                        "All",
                        "Valid",
                        "Expiring Soon",
                        "Expired"
                )
        );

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

            String feedId = feedIdTextField.getText().trim();

            String feedName = feedNameTextField.getText().trim();

            String feedType = feedTypeComboBox.getValue();

            String status = expiryStatusComboBox.getValue();

            String remarks = remarksTextArea.getText().trim();

            if (feedId.isEmpty()
                    || feedName.isEmpty()
                    || feedType == null
                    || quantityTextField.getText().trim().isEmpty()
                    || expiryDatePicker.getValue() == null
                    || status == null) {

                showAlert("Please fill in all required fields.");
                return;
            }

            for (FeedExpiry feed : feedExpiryList) {

                if (feed.getFeedId().equalsIgnoreCase(feedId)) {

                    showAlert("Feed ID already exists.");
                    return;
                }
            }

            double quantity = Double.parseDouble(
                    quantityTextField.getText().trim()
            );

            if (quantity < 0) {

                showAlert("Quantity cannot be negative.");
                return;
            }

            FeedExpiry feed = new FeedExpiry(
                    feedId,
                    feedName,
                    feedType,
                    quantity,
                    expiryDatePicker.getValue(),
                    status,
                    remarks
            );

            feedExpiryList.add(feed);

            handleClear();

            showAlert("Feed expiry record added successfully.");

        } catch (NumberFormatException e) {

            showAlert("Please enter a valid quantity.");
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

        String keyword =
                searchTextField.getText().trim().toLowerCase();

        String selectedStatus = filterStatusComboBox.getValue();

        ObservableList<FeedExpiry> filteredList =
                FXCollections.observableArrayList();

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

                filteredList.add(feed);
            }
        }

        feedExpiryTableView.setItems(filteredList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();

        filterStatusComboBox.setValue("All");

        feedExpiryTableView.setItems(feedExpiryList);

        feedExpiryTableView.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleClear() {

        feedIdTextField.clear();

        feedNameTextField.clear();

        feedTypeComboBox.setValue(null);

        quantityTextField.clear();

        expiryDatePicker.setValue(null);

        expiryStatusComboBox.setValue(null);

        remarksTextArea.clear();

        feedExpiryTableView.getSelectionModel().clearSelection();
    }

    private void showAlert(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }
}
