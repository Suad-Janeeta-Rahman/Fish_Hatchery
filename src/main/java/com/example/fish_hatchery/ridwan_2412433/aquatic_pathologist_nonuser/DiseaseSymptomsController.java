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

public class DiseaseSymptomsController {

    @FXML private TableColumn<DiseaseSymptoms, String> symptomNameCol;
    @FXML private TableColumn<DiseaseSymptoms, LocalDate> observationDateCol;
    @FXML private TableColumn<DiseaseSymptoms, String> severityCol;
    @FXML private TextField symptomNameTextField;
    @FXML private TableView<DiseaseSymptoms> symptomsTableView;
    @FXML private ComboBox<String> filterSeverityComboBox;
    @FXML private TableColumn<DiseaseSymptoms, String> descriptionCol;
    @FXML private TextField symptomIdTextField;
    @FXML private TextField caseIdTextField;
    @FXML private TextArea symptomDescriptionTextArea;
    @FXML private TableColumn<DiseaseSymptoms, Integer> symptomIdCol;
    @FXML private TableColumn<DiseaseSymptoms, Integer> caseIdCol;
    @FXML private DatePicker observationDatePicker;
    @FXML private ComboBox<String> severityComboBox;

    private ArrayList<DiseaseSymptoms> symptomsList;

    @FXML
    public void initialize() {
        symptomsList = new ArrayList<>();

        symptomIdCol.setCellValueFactory(new PropertyValueFactory<>("symptomId"));
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        symptomNameCol.setCellValueFactory(new PropertyValueFactory<>("symptomName"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("symptomDescription"));
        severityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        observationDateCol.setCellValueFactory(new PropertyValueFactory<>("observationDate"));

        severityComboBox.getItems().addAll("Mild", "Moderate", "Severe", "Critical");
        filterSeverityComboBox.getItems().addAll("All", "Mild", "Moderate", "Severe", "Critical");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveSymptomButtonOA(ActionEvent actionEvent) {
        if (symptomIdTextField.getText().isEmpty() || caseIdTextField.getText().isEmpty() ||
                symptomNameTextField.getText().isEmpty() || symptomDescriptionTextArea.getText().isEmpty() ||
                severityComboBox.getValue() == null || observationDatePicker.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(symptomIdTextField.getText());
        int caseId = Integer.parseInt(caseIdTextField.getText());
        String name = symptomNameTextField.getText();
        String description = symptomDescriptionTextArea.getText();
        String severity = severityComboBox.getValue();
        LocalDate date = observationDatePicker.getValue();

        DiseaseSymptoms symptom = new DiseaseSymptoms(id, caseId, name, description, severity, date);
        symptomsList.add(symptom);
        symptomsTableView.getItems().add(symptom);

        symptomIdTextField.clear();
        caseIdTextField.clear();
        symptomNameTextField.clear();
        symptomDescriptionTextArea.clear();
        severityComboBox.setValue(null);
        observationDatePicker.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Disease symptom saved!");
    }

    @FXML
    public void updateSymptomButtonOA(ActionEvent actionEvent) {
        if (symptomIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Symptom ID to update.");
            return;
        }

        int targetId = Integer.parseInt(symptomIdTextField.getText());
        boolean found = false;

        for (DiseaseSymptoms item : symptomsList) {
            if (item.getSymptomId() == targetId) {
                found = true;
                if (!symptomDescriptionTextArea.getText().isEmpty()) {
                    item.setSymptomDescription(symptomDescriptionTextArea.getText());
                }
                if (severityComboBox.getValue() != null) {
                    item.setSeverity(severityComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            symptomsTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Disease symptom updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Symptom ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedSeverity = filterSeverityComboBox.getValue();

        symptomsTableView.getItems().clear();
        for (DiseaseSymptoms item : symptomsList) {
            if (selectedSeverity == null || selectedSeverity.equals("All") || item.getSeverity().equals(selectedSeverity)) {
                symptomsTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterSeverityComboBox.setValue(null);
        symptomsTableView.getItems().clear();
        symptomsTableView.getItems().addAll(symptomsList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}