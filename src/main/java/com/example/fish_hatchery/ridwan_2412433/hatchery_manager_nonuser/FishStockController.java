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
import java.util.ArrayList;

public class FishStockController
{
    @javafx.fxml.FXML
    private TableView<FishStock> fishStockTableView;
    @javafx.fxml.FXML
    private TextField averageWeightTextField;
    @javafx.fxml.FXML
    private TableColumn<FishStock, String> pondIdCol;
    @javafx.fxml.FXML
    private TableColumn<FishStock, Double> avgWeightCol;
    @javafx.fxml.FXML
    private TextField pondIdTextField;
    @javafx.fxml.FXML
    private TableColumn<FishStock, String> batchIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> stockStatusComboBox;
    @javafx.fxml.FXML
    private TextField mortalityCountTextField;
    @javafx.fxml.FXML
    private TextField batchIdTextField;
    @javafx.fxml.FXML
    private TableColumn<FishStock, String> statusCol;
    @javafx.fxml.FXML
    private TextField stockIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> fishSpeciesComboBox;
    @javafx.fxml.FXML
    private TableColumn<FishStock, Integer> quantityCol;
    @javafx.fxml.FXML
    private TableColumn<FishStock, Integer> stockIdCol;
    @javafx.fxml.FXML
    private TableColumn<FishStock, String> speciesCol;
    @javafx.fxml.FXML
    private TextField quantityTextField;
    @javafx.fxml.FXML
    private TableColumn<FishStock, Integer> mortalityCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> filterSpeciesComboBox;

    private ArrayList<FishStock> stockList;

    @javafx.fxml.FXML
    public void initialize() {
        stockList = new ArrayList<>();

        stockIdCol.setCellValueFactory(new PropertyValueFactory<>("stockId"));
        speciesCol.setCellValueFactory(new PropertyValueFactory<>("fishSpecies"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        avgWeightCol.setCellValueFactory(new PropertyValueFactory<>("averageWeight"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        batchIdCol.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        mortalityCol.setCellValueFactory(new PropertyValueFactory<>("mortalityCount"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("stockStatus"));

        fishSpeciesComboBox.getItems().addAll("Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        stockStatusComboBox.getItems().addAll("Healthy", "Low Stock", "Critical");

        filterSpeciesComboBox.getItems().addAll("All", "Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        filterStatusComboBox.getItems().addAll("All", "Healthy", "Low Stock", "Critical");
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
    public void updateStockButtonOA(ActionEvent actionEvent) {
        if (stockIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Stock ID to update.");
            return;
        }

        int targetId = Integer.parseInt(stockIdTextField.getText());
        boolean found = false;

        for (FishStock item : stockList) {
            if (item.getStockId() == targetId) {
                found = true;
                if (!quantityTextField.getText().isEmpty()) {
                    item.setQuantity(Integer.parseInt(quantityTextField.getText()));
                }
                if (!averageWeightTextField.getText().isEmpty()) {
                    item.setAverageWeight(Double.parseDouble(averageWeightTextField.getText()));
                }
                if (stockStatusComboBox.getValue() != null) {
                    item.setStockStatus(stockStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            fishStockTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Stock record updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Stock ID not found.");
        }
    }

    @javafx.fxml.FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterSpeciesComboBox.setValue(null);
        filterStatusComboBox.setValue(null);
        fishStockTableView.getItems().clear();
        fishStockTableView.getItems().addAll(stockList);
    }

    @javafx.fxml.FXML
    public void saveStockButtonOA(ActionEvent actionEvent) {
        if (stockIdTextField.getText().isEmpty() || fishSpeciesComboBox.getValue() == null ||
                quantityTextField.getText().isEmpty() || averageWeightTextField.getText().isEmpty() ||
                pondIdTextField.getText().isEmpty() || batchIdTextField.getText().isEmpty() ||
                mortalityCountTextField.getText().isEmpty() || stockStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(stockIdTextField.getText());
        String species = fishSpeciesComboBox.getValue();
        int qty = Integer.parseInt(quantityTextField.getText());
        double weight = Double.parseDouble(averageWeightTextField.getText());
        String pond = pondIdTextField.getText();
        String batch = batchIdTextField.getText();
        int mortality = Integer.parseInt(mortalityCountTextField.getText());
        String status = stockStatusComboBox.getValue();

        if (qty < 0 || weight < 0 || mortality < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Values cannot be negative.");
            return;
        }

        FishStock newStock = new FishStock(id, species, qty, weight, pond, batch, mortality, status);
        stockList.add(newStock);
        fishStockTableView.getItems().add(newStock);

        stockIdTextField.clear();
        quantityTextField.clear();
        averageWeightTextField.clear();
        pondIdTextField.clear();
        batchIdTextField.clear();
        mortalityCountTextField.clear();
        fishSpeciesComboBox.setValue(null);
        stockStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Fish stock record added!");
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedSpecies = filterSpeciesComboBox.getValue();
        String selectedStatus = filterStatusComboBox.getValue();

        fishStockTableView.getItems().clear();
        for (FishStock item : stockList) {
            boolean matchSpecies = (selectedSpecies == null || selectedSpecies.equals("All") || item.getFishSpecies().equals(selectedSpecies));
            boolean matchStatus = (selectedStatus == null || selectedStatus.equals("All") || item.getStockStatus().equals(selectedStatus));
            if (matchSpecies && matchStatus) {
                fishStockTableView.getItems().add(item);
            }
        }
    }
}