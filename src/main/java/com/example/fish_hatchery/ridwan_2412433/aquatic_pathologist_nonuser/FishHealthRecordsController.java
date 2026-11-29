package com.example.fish_hatchery.ridwan_2412433.aquatic_pathologist_nonuser;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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

public class FishHealthRecordsController {

    @FXML private TableColumn<FishHealthRecords, LocalDate> observationDateCol;
    @FXML private TableColumn<FishHealthRecords, String> pondIdCol;
    @FXML private TextField affectedQuantityTextField;
    @FXML private TextField pondIdTextField;
    @FXML private ComboBox<String> filterConditionComboBox;
    @FXML private TextField recordIdTextField;
    @FXML private TableColumn<FishHealthRecords, String> conditionCol;
    @FXML private ComboBox<String> filterSpeciesComboBox;
    @FXML private ComboBox<String> fishSpeciesComboBox;
    @FXML private TableView<FishHealthRecords> healthRecordsTableView;
    @FXML private TableColumn<FishHealthRecords, String> fishIdCol;
    @FXML private DatePicker observationDatePicker;
    @FXML private TableColumn<FishHealthRecords, String> speciesCol;
    @FXML private ComboBox<String> healthConditionComboBox;
    @FXML private TableColumn<FishHealthRecords, Integer> recordIdCol;
    @FXML private TableColumn<FishHealthRecords, Integer> affectedQtyCol;
    @FXML private TextField fishIdTextField;

    private ArrayList<FishHealthRecords> recordsList;

    @FXML
    public void initialize() {
        recordsList = new ArrayList<>();

        recordIdCol.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        fishIdCol.setCellValueFactory(new PropertyValueFactory<>("fishId"));
        speciesCol.setCellValueFactory(new PropertyValueFactory<>("fishSpecies"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        conditionCol.setCellValueFactory(new PropertyValueFactory<>("healthCondition"));
        affectedQtyCol.setCellValueFactory(new PropertyValueFactory<>("affectedQuantity"));
        observationDateCol.setCellValueFactory(new PropertyValueFactory<>("observationDate"));

        fishSpeciesComboBox.getItems().addAll("Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        healthConditionComboBox.getItems().addAll("Healthy", "Mild Infection", "Critical", "Under Observation");

        filterSpeciesComboBox.getItems().addAll("All", "Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        filterConditionComboBox.getItems().addAll("All", "Healthy", "Mild Infection", "Critical", "Under Observation");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void switchScene(ActionEvent event, String fxmlFileName) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/" + fxmlFileName));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    public void saveRecordButtonOA(ActionEvent actionEvent) {
        if (recordIdTextField.getText().isEmpty() || fishIdTextField.getText().isEmpty() ||
                fishSpeciesComboBox.getValue() == null || pondIdTextField.getText().isEmpty() ||
                healthConditionComboBox.getValue() == null || affectedQuantityTextField.getText().isEmpty() ||
                observationDatePicker.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(recordIdTextField.getText());
        String fishId = fishIdTextField.getText();
        String species = fishSpeciesComboBox.getValue();
        String pond = pondIdTextField.getText();
        String condition = healthConditionComboBox.getValue();
        int affectedQty = Integer.parseInt(affectedQuantityTextField.getText());
        LocalDate date = observationDatePicker.getValue();

        if (affectedQty < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Affected quantity cannot be negative.");
            return;
        }

        FishHealthRecords record = new FishHealthRecords(id, fishId, species, pond, condition, affectedQty, date);
        recordsList.add(record);
        healthRecordsTableView.getItems().add(record);

        recordIdTextField.clear();
        fishIdTextField.clear();
        fishSpeciesComboBox.setValue(null);
        pondIdTextField.clear();
        healthConditionComboBox.setValue(null);
        affectedQuantityTextField.clear();
        observationDatePicker.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Fish health record saved!");
    }

    @FXML
    public void updateRecordButtonOA(ActionEvent actionEvent) {
        if (recordIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Record ID to update.");
            return;
        }

        int targetId = Integer.parseInt(recordIdTextField.getText());
        boolean found = false;

        for (FishHealthRecords item : recordsList) {
            if (item.getRecordId() == targetId) {
                found = true;
                if (healthConditionComboBox.getValue() != null) {
                    item.setHealthCondition(healthConditionComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            healthRecordsTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Health condition updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Record ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedSpecies = filterSpeciesComboBox.getValue();
        String selectedCondition = filterConditionComboBox.getValue();

        healthRecordsTableView.getItems().clear();
        for (FishHealthRecords item : recordsList) {
            boolean matchSpecies = (selectedSpecies == null || selectedSpecies.equals("All") || item.getFishSpecies().equals(selectedSpecies));
            boolean matchCondition = (selectedCondition == null || selectedCondition.equals("All") || item.getHealthCondition().equals(selectedCondition));
            if (matchSpecies && matchCondition) {
                healthRecordsTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterSpeciesComboBox.setValue(null);
        filterConditionComboBox.setValue(null);
        healthRecordsTableView.getItems().clear();
        healthRecordsTableView.getItems().addAll(recordsList);
    }

    @FXML
    public void diseaseCasesButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "diseaseCasesView.fxml");
    }

    @FXML
    public void diagnosisButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "diseaseDiagnosisView.fxml");
    }

    @FXML
    public void diseaseStatusButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "diseaseStatusView.fxml");
    }

    @FXML
    public void symptomsButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "diseaseSymptomsView.fxml");
    }

    @FXML
    public void recoveryMonitoringButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "fishRecoveryMonitoringView.fxml");
    }

    @FXML
    public void treatmentDetailsButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "treatmentDetailsView.fxml");
    }

    @FXML
    public void prescriptionButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "treatmentPrescriptionView.fxml");
    }

    @FXML
    public void signOutButtonOA(ActionEvent actionEvent)  {
        //
    }
}