
package com.example.fish_hatchery.nihal_2520920.feed_inventory_controller_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class FeedStockController {

    @FXML
    private TextField feedIdTextField;

    @FXML
    private TextField feedNameTextField;

    @FXML
    private TextField currentQuantityTextField;

    @FXML
    private TextField minimumStockTextField;

    @FXML
    private ComboBox<String> unitComboBox;

    @FXML
    private TextField searchTextField;

    @FXML
    private TableView<FeedStock> feedStockTableView;

    @FXML
    private TableColumn<FeedStock, String> feedIdColumn;

    @FXML
    private TableColumn<FeedStock, String> feedNameColumn;

    @FXML
    private TableColumn<FeedStock, Double> currentQuantityColumn;

    @FXML
    private TableColumn<FeedStock, Double> minimumStockColumn;

    @FXML
    private TableColumn<FeedStock, String> unitColumn;

    @FXML
    private TableColumn<FeedStock, String> statusColumn;

    private ObservableList<FeedStock> feedStockList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        unitComboBox.setItems(FXCollections.observableArrayList(
                "Kg", "Bag", "Ton", "Packet"
        ));

        feedIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedId"));

        feedNameColumn.setCellValueFactory(
                new PropertyValueFactory<>("feedName"));

        currentQuantityColumn.setCellValueFactory(
                new PropertyValueFactory<>("currentQuantity"));

        minimumStockColumn.setCellValueFactory(
                new PropertyValueFactory<>("minimumStock"));

        unitColumn.setCellValueFactory(
                new PropertyValueFactory<>("unit"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        feedStockTableView.setItems(feedStockList);
    }

    @FXML
    private void handleAddStock(ActionEvent event) {

        try {
            String feedId = feedIdTextField.getText();
            String feedName = feedNameTextField.getText();

            double currentQuantity =
                    Double.parseDouble(currentQuantityTextField.getText());

            double minimumStock =
                    Double.parseDouble(minimumStockTextField.getText());

            String unit = unitComboBox.getValue();

            if (feedId.isEmpty() || feedName.isEmpty() || unit == null) {
                showAlert("Error", "Please fill in all fields.");
                return;
            }

            if (currentQuantity < 0 || minimumStock < 0) {
                showAlert("Error", "Quantity cannot be negative.");
                return;
            }

            FeedStock feedStock = new FeedStock(
                    feedId,
                    feedName,
                    currentQuantity,
                    minimumStock,
                    unit
            );

            feedStockList.add(feedStock);

            feedStockTableView.setItems(feedStockList);

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter valid quantities.");
        }
    }

    @FXML
    private void handleUpdateStock(ActionEvent event) {

        FeedStock selectedStock =
                feedStockTableView.getSelectionModel().getSelectedItem();

        if (selectedStock == null) {
            showAlert("Error", "Please select a feed stock record.");
            return;
        }

        try {
            double currentQuantity =
                    Double.parseDouble(currentQuantityTextField.getText());

            double minimumStock =
                    Double.parseDouble(minimumStockTextField.getText());

            if (currentQuantity < 0 || minimumStock < 0) {
                showAlert("Error", "Quantity cannot be negative.");
                return;
            }

            selectedStock.setCurrentQuantity(currentQuantity);
            selectedStock.setMinimumStock(minimumStock);

            feedStockTableView.refresh();

            handleClear();

        } catch (NumberFormatException e) {
            showAlert("Error", "Please enter valid quantities.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String searchValue = searchTextField.getText().toLowerCase();

        ObservableList<FeedStock> searchList =
                FXCollections.observableArrayList();

        for (FeedStock stock : feedStockList) {

            if (stock.getFeedId().toLowerCase().contains(searchValue)
                    || stock.getFeedName().toLowerCase().contains(searchValue)
                    || stock.getStatus().toLowerCase().contains(searchValue)) {

                searchList.add(stock);
            }
        }

        feedStockTableView.setItems(searchList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        feedStockTableView.setItems(feedStockList);
        feedStockTableView.getSelectionModel().clearSelection();
    }

    @FXML
    private void handleClear(ActionEvent event) {
        handleClear();
    }

    private void handleClear() {

        feedIdTextField.clear();
        feedNameTextField.clear();
        currentQuantityTextField.clear();
        minimumStockTextField.clear();
        unitComboBox.setValue(null);

        feedStockTableView.getSelectionModel().clearSelection();
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
