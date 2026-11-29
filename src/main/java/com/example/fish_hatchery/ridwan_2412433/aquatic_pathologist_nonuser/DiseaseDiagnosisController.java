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

public class DiseaseDiagnosisController {

    @FXML private TableColumn<DiseaseDiagnosis, Integer> diagnosisIdCol;
    @FXML private TextField diseaseNameTextField;
    @FXML private TextField labTestIdTextField;
    @FXML private TableColumn<DiseaseDiagnosis, String> resultCol;
    @FXML private DatePicker diagnosisDatePicker;
    @FXML private TableColumn<DiseaseDiagnosis, LocalDate> diagnosisDateCol;
    @FXML private TextField diagnosisIdTextField;
    @FXML private TableColumn<DiseaseDiagnosis, String> diseaseNameCol;
    @FXML private TextField caseIdTextField;
    @FXML private TableView<DiseaseDiagnosis> diagnosisTableView;
    @FXML private ComboBox<String> diagnosisResultComboBox;
    @FXML private TableColumn<DiseaseDiagnosis, Integer> labTestIdCol;
    @FXML private TableColumn<DiseaseDiagnosis, Integer> caseIdCol;
    @FXML private ComboBox<String> filterResultComboBox;
    @FXML private TextArea remarksTextArea;
    @FXML private TableColumn<DiseaseDiagnosis, String> remarksCol;

    private ArrayList<DiseaseDiagnosis> diagnosisList;

    @FXML
    public void initialize() {
        diagnosisList = new ArrayList<>();

        diagnosisIdCol.setCellValueFactory(new PropertyValueFactory<>("diagnosisId"));
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        diseaseNameCol.setCellValueFactory(new PropertyValueFactory<>("diseaseName"));
        resultCol.setCellValueFactory(new PropertyValueFactory<>("diagnosisResult"));
        diagnosisDateCol.setCellValueFactory(new PropertyValueFactory<>("diagnosisDate"));
        labTestIdCol.setCellValueFactory(new PropertyValueFactory<>("labTestId"));
        remarksCol.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        diagnosisResultComboBox.getItems().addAll("Positive", "Negative", "Inconclusive", "Confirmed");
        filterResultComboBox.getItems().addAll("All", "Positive", "Negative", "Inconclusive", "Confirmed");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveDiagnosisButtonOA(ActionEvent actionEvent) {
        if (diagnosisIdTextField.getText().isEmpty() || caseIdTextField.getText().isEmpty() ||
                diseaseNameTextField.getText().isEmpty() || diagnosisResultComboBox.getValue() == null ||
                diagnosisDatePicker.getValue() == null || labTestIdTextField.getText().isEmpty() ||
                remarksTextArea.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(diagnosisIdTextField.getText());
        int caseId = Integer.parseInt(caseIdTextField.getText());
        String disease = diseaseNameTextField.getText();
        String result = diagnosisResultComboBox.getValue();
        LocalDate date = diagnosisDatePicker.getValue();
        int labTestId = Integer.parseInt(labTestIdTextField.getText());
        String remarks = remarksTextArea.getText();

        DiseaseDiagnosis diagnosis = new DiseaseDiagnosis(id, caseId, disease, result, date, labTestId, remarks);
        diagnosisList.add(diagnosis);
        diagnosisTableView.getItems().add(diagnosis);

        diagnosisIdTextField.clear();
        caseIdTextField.clear();
        diseaseNameTextField.clear();
        diagnosisResultComboBox.setValue(null);
        diagnosisDatePicker.setValue(null);
        labTestIdTextField.clear();
        remarksTextArea.clear();

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Disease diagnosis saved!");
    }

    @FXML
    public void updateDiagnosisButtonOA(ActionEvent actionEvent) {
        if (diagnosisIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Diagnosis ID to update.");
            return;
        }

        int targetId = Integer.parseInt(diagnosisIdTextField.getText());
        boolean found = false;

        for (DiseaseDiagnosis item : diagnosisList) {
            if (item.getDiagnosisId() == targetId) {
                found = true;
                if (diagnosisResultComboBox.getValue() != null) {
                    item.setDiagnosisResult(diagnosisResultComboBox.getValue());
                }
                if (!remarksTextArea.getText().isEmpty()) {
                    item.setRemarks(remarksTextArea.getText());
                }
                break;
            }
        }

        if (found) {
            diagnosisTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Disease diagnosis updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Diagnosis ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedResult = filterResultComboBox.getValue();

        diagnosisTableView.getItems().clear();
        for (DiseaseDiagnosis item : diagnosisList) {
            if (selectedResult == null || selectedResult.equals("All") || item.getDiagnosisResult().equals(selectedResult)) {
                diagnosisTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterResultComboBox.setValue(null);
        diagnosisTableView.getItems().clear();
        diagnosisTableView.getItems().addAll(diagnosisList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}