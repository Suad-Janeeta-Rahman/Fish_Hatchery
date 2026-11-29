package com.example.fish_hatchery.ridwan_2412433.hatchery_manager_nonuser;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class WaterQualityController
{
    @javafx.fxml.FXML
    private DatePicker recordedDatePicker;
    @javafx.fxml.FXML
    private TextField temperatureTextField;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, Integer> waterIdCol;
    @javafx.fxml.FXML
    private TextField waterQualityIdTextField;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, LocalDate> recordedDateCol;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, String> pondIdCol;
    @javafx.fxml.FXML
    private TextField phLevelTextField;
    @javafx.fxml.FXML
    private TextField pondIdTextField;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, Double> phLevelCol;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, String> waterStatusCol;
    @javafx.fxml.FXML
    private ComboBox<String> waterStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> filterWaterStatusComboBox;
    @javafx.fxml.FXML
    private DatePicker filterDatePicker;
    @javafx.fxml.FXML
    private TableView<WaterQuality> waterQualityTableView;
    @javafx.fxml.FXML
    private TableColumn<WaterQuality, Double> temperatureCol;

    private ArrayList<WaterQuality> waterQualityList;

    @javafx.fxml.FXML
    public void initialize() {
        waterQualityList = new ArrayList<>();

        waterIdCol.setCellValueFactory(new PropertyValueFactory<>("waterQualityId"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        temperatureCol.setCellValueFactory(new PropertyValueFactory<>("temperature"));
        phLevelCol.setCellValueFactory(new PropertyValueFactory<>("pHLevel"));
        recordedDateCol.setCellValueFactory(new PropertyValueFactory<>("recordedDate"));
        waterStatusCol.setCellValueFactory(new PropertyValueFactory<>("waterStatus"));

        waterStatusComboBox.getItems().addAll("Good", "Moderate", "Poor");
        filterWaterStatusComboBox.getItems().addAll("All", "Good", "Moderate", "Poor");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void saveWaterRecordButtonOA(ActionEvent actionEvent) {
        if (waterQualityIdTextField.getText().isEmpty() || pondIdTextField.getText().isEmpty() ||
                temperatureTextField.getText().isEmpty() || phLevelTextField.getText().isEmpty() ||
                recordedDatePicker.getValue() == null || waterStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(waterQualityIdTextField.getText());
        String pond = pondIdTextField.getText();
        double temp = Double.parseDouble(temperatureTextField.getText());
        double ph = Double.parseDouble(phLevelTextField.getText());
        LocalDate date = recordedDatePicker.getValue();
        String status = waterStatusComboBox.getValue();

        WaterQuality newRecord = new WaterQuality(id, pond, temp, ph, date, status);

        if (!newRecord.isPhSafe()) {
            showAlert(Alert.AlertType.WARNING, "pH Warning", "pH level is outside safe range (6.5 - 8.5)!");
        }

        waterQualityList.add(newRecord);
        waterQualityTableView.getItems().add(newRecord);

        waterQualityIdTextField.clear();
        pondIdTextField.clear();
        temperatureTextField.clear();
        phLevelTextField.clear();
        recordedDatePicker.setValue(null);
        waterStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Water quality record added!");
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
        filterWaterStatusComboBox.setValue(null);
        filterDatePicker.setValue(null);
        waterQualityTableView.getItems().clear();
        waterQualityTableView.getItems().addAll(waterQualityList);
    }

    @javafx.fxml.FXML
    public void updateWaterRecordButtonOA(ActionEvent actionEvent) {
        if (waterQualityIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Water Quality ID to update.");
            return;
        }

        int targetId = Integer.parseInt(waterQualityIdTextField.getText());
        boolean found = false;

        for (WaterQuality item : waterQualityList) {
            if (item.getWaterQualityId() == targetId) {
                found = true;
                if (!temperatureTextField.getText().isEmpty()) {
                    item.setTemperature(Double.parseDouble(temperatureTextField.getText()));
                }
                if (!phLevelTextField.getText().isEmpty()) {
                    item.setpHLevel(Double.parseDouble(phLevelTextField.getText()));
                }
                if (waterStatusComboBox.getValue() != null) {
                    item.setWaterStatus(waterStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            waterQualityTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Water record updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Water Quality ID not found.");
        }
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedStatus = filterWaterStatusComboBox.getValue();
        LocalDate selectedDate = filterDatePicker.getValue();

        waterQualityTableView.getItems().clear();
        for (WaterQuality item : waterQualityList) {
            boolean matchStatus = (selectedStatus == null || selectedStatus.equals("All") || item.getWaterStatus().equals(selectedStatus));
            boolean matchDate = (selectedDate == null || item.getRecordedDate().equals(selectedDate));
            if (matchStatus && matchDate) {
                waterQualityTableView.getItems().add(item);
            }
        }
    }
}