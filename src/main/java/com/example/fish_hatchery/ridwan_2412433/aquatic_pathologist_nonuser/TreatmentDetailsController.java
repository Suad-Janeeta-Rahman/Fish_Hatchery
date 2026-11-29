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

public class TreatmentDetailsController {

    @FXML private TextField medicineIdTextField;
    @FXML private TableColumn<TreatmentDetails, LocalDate> endDateCol;
    @FXML private ComboBox<String> filterStatusComboBox;
    @FXML private TableColumn<TreatmentDetails, Integer> prescriptionIdCol;
    @FXML private TableColumn<TreatmentDetails, String> dosageCol;
    @FXML private ComboBox<String> treatmentStatusComboBox;
    @FXML private DatePicker startDatePicker;
    @FXML private TableColumn<TreatmentDetails, Integer> treatmentIdCol;
    @FXML private ComboBox<String> treatmentMethodComboBox;
    @FXML private TableView<TreatmentDetails> treatmentDetailsTableView;
    @FXML private TableColumn<TreatmentDetails, Integer> medicineIdCol;
    @FXML private TextField dosageTextField;
    @FXML private TextField prescriptionIdTextField;
    @FXML private TableColumn<TreatmentDetails, String> methodCol;
    @FXML private DatePicker endDatePicker;
    @FXML private TableColumn<TreatmentDetails, LocalDate> startDateCol;
    @FXML private TableColumn<TreatmentDetails, String> statusCol;
    @FXML private TextField treatmentIdTextField;

    private ArrayList<TreatmentDetails> treatmentList;

    @FXML
    public void initialize() {
        treatmentList = new ArrayList<>();

        treatmentIdCol.setCellValueFactory(new PropertyValueFactory<>("treatmentId"));
        prescriptionIdCol.setCellValueFactory(new PropertyValueFactory<>("prescriptionId"));
        medicineIdCol.setCellValueFactory(new PropertyValueFactory<>("medicineId"));
        methodCol.setCellValueFactory(new PropertyValueFactory<>("treatmentMethod"));
        dosageCol.setCellValueFactory(new PropertyValueFactory<>("dosage"));
        startDateCol.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateCol.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("treatmentStatus"));

        treatmentMethodComboBox.getItems().addAll("Bath Treatment", "Oral (Mixed with Feed)", "Injection", "Pond Dip", "Water Disinfection");
        treatmentStatusComboBox.getItems().addAll("Scheduled", "Ongoing", "Completed", "Discontinued");
        filterStatusComboBox.getItems().addAll("All", "Scheduled", "Ongoing", "Completed", "Discontinued");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveTreatmentButtonOA(ActionEvent actionEvent) {
        if (treatmentIdTextField.getText().isEmpty() || prescriptionIdTextField.getText().isEmpty() ||
                medicineIdTextField.getText().isEmpty() || treatmentMethodComboBox.getValue() == null ||
                dosageTextField.getText().isEmpty() || startDatePicker.getValue() == null ||
                endDatePicker.getValue() == null || treatmentStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(treatmentIdTextField.getText());
        int prescriptionId = Integer.parseInt(prescriptionIdTextField.getText());
        int medicineId = Integer.parseInt(medicineIdTextField.getText());
        String method = treatmentMethodComboBox.getValue();
        String dosage = dosageTextField.getText();
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();
        String status = treatmentStatusComboBox.getValue();

        TreatmentDetails treatment = new TreatmentDetails(id, prescriptionId, medicineId, method, dosage, start, end, status);
        treatmentList.add(treatment);
        treatmentDetailsTableView.getItems().add(treatment);

        treatmentIdTextField.clear();
        prescriptionIdTextField.clear();
        medicineIdTextField.clear();
        treatmentMethodComboBox.setValue(null);
        dosageTextField.clear();
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
        treatmentStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Treatment details saved!");
    }

    @FXML
    public void updateTreatmentButtonOA(ActionEvent actionEvent) {
        if (treatmentIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Treatment ID to update.");
            return;
        }

        int targetId = Integer.parseInt(treatmentIdTextField.getText());
        boolean found = false;

        for (TreatmentDetails item : treatmentList) {
            if (item.getTreatmentId() == targetId) {
                found = true;
                if (endDatePicker.getValue() != null) {
                    item.setEndDate(endDatePicker.getValue());
                }
                if (treatmentStatusComboBox.getValue() != null) {
                    item.setTreatmentStatus(treatmentStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            treatmentDetailsTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Treatment details updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Treatment ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedStatus = filterStatusComboBox.getValue();

        treatmentDetailsTableView.getItems().clear();
        for (TreatmentDetails item : treatmentList) {
            if (selectedStatus == null || selectedStatus.equals("All") || item.getTreatmentStatus().equals(selectedStatus)) {
                treatmentDetailsTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterStatusComboBox.setValue(null);
        treatmentDetailsTableView.getItems().clear();
        treatmentDetailsTableView.getItems().addAll(treatmentList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}