package com.example.fish_hatchery.ridwan_2412433.hatchery_manager_nonuser;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class FeedInventoryController
{
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, String> feedTypeCol;
    @javafx.fxml.FXML
    private TextField unitPriceTextField;
    @javafx.fxml.FXML
    private DatePicker expiryDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> feedTypeComboBox;
    @javafx.fxml.FXML
    private TextField feedIdTextField;
    @javafx.fxml.FXML
    private TableView<FeedInventory> feedInventoryTableView;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, Integer> feedIdCol;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, Double> unitPriceCol;
    @javafx.fxml.FXML
    private ComboBox<String> unitComboBox;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, LocalDate> expiryDateCol;
    @javafx.fxml.FXML
    private TextField availableQuantityTextField;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, String> unitCol;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, Double> quantityCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterFeedTypeComboBox;
    @javafx.fxml.FXML
    private CheckBox lowStockCheckBox;
    @javafx.fxml.FXML
    private TextField feedNameTextField;
    @javafx.fxml.FXML
    private TableColumn<FeedInventory, String> feedNameCol;

    private ArrayList<FeedInventory> feedList;

    @javafx.fxml.FXML
    public void initialize() {
        feedList = new ArrayList<>();

        feedIdCol.setCellValueFactory(new PropertyValueFactory<>("feedId"));
        feedNameCol.setCellValueFactory(new PropertyValueFactory<>("feedName"));
        feedTypeCol.setCellValueFactory(new PropertyValueFactory<>("feedType"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("availableQuantity"));
        unitCol.setCellValueFactory(new PropertyValueFactory<>("unit"));
        unitPriceCol.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        expiryDateCol.setCellValueFactory(new PropertyValueFactory<>("expiryDate"));

        feedTypeComboBox.getItems().addAll("Starter", "Grower", "Finisher", "Floating Pellet");
        unitComboBox.getItems().addAll("kg", "Bag", "Ton");
        filterFeedTypeComboBox.getItems().addAll("All", "Starter", "Grower", "Finisher", "Floating Pellet");

        feedInventoryTableView.getItems().addAll(feedList);
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/hatchery_manager/farmDashboard.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @javafx.fxml.FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterFeedTypeComboBox.setValue(null);
        lowStockCheckBox.setSelected(false);
        feedInventoryTableView.getItems().clear();
        feedInventoryTableView.getItems().addAll(feedList);
    }

    @javafx.fxml.FXML
    public void updateFeedButtonOA(ActionEvent actionEvent) {
        if (feedIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Feed ID to update.");
            return;
        }

        int targetId = Integer.parseInt(feedIdTextField.getText());
        boolean found = false;

        for (FeedInventory item : feedList) {
            if (item.getFeedId() == targetId) {
                found = true;
                if (!availableQuantityTextField.getText().isEmpty()) {
                    item.setAvailableQuantity(Double.parseDouble(availableQuantityTextField.getText()));
                }
                if (!unitPriceTextField.getText().isEmpty()) {
                    item.setUnitPrice(Double.parseDouble(unitPriceTextField.getText()));
                }
                if (expiryDatePicker.getValue() != null) {
                    item.setExpiryDate(expiryDatePicker.getValue());
                }
                break;
            }
        }

        if (found) {
            feedInventoryTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Feed record updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Feed ID not found.");
        }
    }

    @javafx.fxml.FXML
    public void saveFeedButtonOA(ActionEvent actionEvent) {
        if (feedIdTextField.getText().isEmpty() || feedNameTextField.getText().isEmpty() ||
                feedTypeComboBox.getValue() == null || availableQuantityTextField.getText().isEmpty() ||
                unitComboBox.getValue() == null || unitPriceTextField.getText().isEmpty() ||
                expiryDatePicker.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(feedIdTextField.getText());
        String name = feedNameTextField.getText();
        String type = feedTypeComboBox.getValue();
        double qty = Double.parseDouble(availableQuantityTextField.getText());
        String unit = unitComboBox.getValue();
        double price = Double.parseDouble(unitPriceTextField.getText());
        LocalDate expiry = expiryDatePicker.getValue();

        if (qty < 0 || price < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Quantity and price cannot be negative.");
            return;
        }

        FeedInventory newFeed = new FeedInventory(id, name, type, qty, unit, price, expiry);
        feedList.add(newFeed);
        feedInventoryTableView.getItems().add(newFeed);

        feedIdTextField.clear();
        feedNameTextField.clear();
        availableQuantityTextField.clear();
        unitPriceTextField.clear();
        feedTypeComboBox.setValue(null);
        unitComboBox.setValue(null);
        expiryDatePicker.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Feed record added successfully!");
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedType = filterFeedTypeComboBox.getValue();
        boolean lowStockOnly = lowStockCheckBox.isSelected();

        feedInventoryTableView.getItems().clear();
        for (FeedInventory item : feedList) {
            boolean matchType = (selectedType == null || selectedType.equals("All") || item.getFeedType().equals(selectedType));
            boolean matchStock = (!lowStockOnly || item.getAvailableQuantity() < 50.0);
            if (matchType && matchStock) {
                feedInventoryTableView.getItems().add(item);
            }
        }
    }
}