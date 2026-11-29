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

public class TreatmentPrescriptionController {

    @FXML private TextField medicineIdTextField;
    @FXML private TableColumn<TreatmentPrescription, Integer> prescriptionIdCol;
    @FXML private TableColumn<TreatmentPrescription, String> dosageCol;
    @FXML private TableColumn<TreatmentPrescription, LocalDate> prescribedDateCol;
    @FXML private ComboBox<String> frequencyComboBox;
    @FXML private TableColumn<TreatmentPrescription, String> frequencyCol;
    @FXML private TableColumn<TreatmentPrescription, Integer> medicineIdCol;
    @FXML private TextField dosageTextField;
    @FXML private TableColumn<TreatmentPrescription, String> durationCol;
    @FXML private DatePicker prescribedDatePicker;
    @FXML private TextField prescriptionIdTextField;
    @FXML private TextField caseIdTextField;
    @FXML private TableView<TreatmentPrescription> prescriptionTableView;
    @FXML private TextField durationTextField;
    @FXML private DatePicker filterDatePicker;
    @FXML private TableColumn<TreatmentPrescription, Integer> caseIdCol;
    @FXML private TableColumn<TreatmentPrescription, String> medicineNameCol;
    @FXML private TextField medicineNameTextField;

    private ArrayList<TreatmentPrescription> prescriptionList;

    @FXML
    public void initialize() {
        prescriptionList = new ArrayList<>();

        prescriptionIdCol.setCellValueFactory(new PropertyValueFactory<>("prescriptionId"));
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        medicineIdCol.setCellValueFactory(new PropertyValueFactory<>("medicineId"));
        medicineNameCol.setCellValueFactory(new PropertyValueFactory<>("medicineName"));
        dosageCol.setCellValueFactory(new PropertyValueFactory<>("dosage"));
        frequencyCol.setCellValueFactory(new PropertyValueFactory<>("frequency"));
        durationCol.setCellValueFactory(new PropertyValueFactory<>("duration"));
        prescribedDateCol.setCellValueFactory(new PropertyValueFactory<>("prescribedDate"));

        frequencyComboBox.getItems().addAll("Once Daily", "Twice Daily", "Three Times Daily", "Every 48 Hours", "Single Dose");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void savePrescriptionButtonOA(ActionEvent actionEvent) {
        if (prescriptionIdTextField.getText().isEmpty() || caseIdTextField.getText().isEmpty() ||
                medicineIdTextField.getText().isEmpty() || medicineNameTextField.getText().isEmpty() ||
                dosageTextField.getText().isEmpty() || frequencyComboBox.getValue() == null ||
                durationTextField.getText().isEmpty() || prescribedDatePicker.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(prescriptionIdTextField.getText());
        int caseId = Integer.parseInt(caseIdTextField.getText());
        int medicineId = Integer.parseInt(medicineIdTextField.getText());
        String medicineName = medicineNameTextField.getText();
        String dosage = dosageTextField.getText();
        String frequency = frequencyComboBox.getValue();
        String duration = durationTextField.getText();
        LocalDate date = prescribedDatePicker.getValue();

        TreatmentPrescription prescription = new TreatmentPrescription(id, caseId, medicineId, medicineName, dosage, frequency, duration, date);
        prescriptionList.add(prescription);
        prescriptionTableView.getItems().add(prescription);

        prescriptionIdTextField.clear();
        caseIdTextField.clear();
        medicineIdTextField.clear();
        medicineNameTextField.clear();
        dosageTextField.clear();
        frequencyComboBox.setValue(null);
        durationTextField.clear();
        prescribedDatePicker.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Treatment prescription saved!");
    }

    @FXML
    public void updatePrescriptionButtonOA(ActionEvent actionEvent) {
        if (prescriptionIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Prescription ID to update.");
            return;
        }

        int targetId = Integer.parseInt(prescriptionIdTextField.getText());
        boolean found = false;

        for (TreatmentPrescription item : prescriptionList) {
            if (item.getPrescriptionId() == targetId) {
                found = true;
                if (!dosageTextField.getText().isEmpty()) {
                    item.setDosage(dosageTextField.getText());
                }
                if (frequencyComboBox.getValue() != null) {
                    item.setFrequency(frequencyComboBox.getValue());
                }
                if (!durationTextField.getText().isEmpty()) {
                    item.setDuration(durationTextField.getText());
                }
                break;
            }
        }

        if (found) {
            prescriptionTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Prescription updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Prescription ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        LocalDate selectedDate = filterDatePicker.getValue();

        prescriptionTableView.getItems().clear();
        for (TreatmentPrescription item : prescriptionList) {
            if (selectedDate == null || item.getPrescribedDate().equals(selectedDate)) {
                prescriptionTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterDatePicker.setValue(null);
        prescriptionTableView.getItems().clear();
        prescriptionTableView.getItems().addAll(prescriptionList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}