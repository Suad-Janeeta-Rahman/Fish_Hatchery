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

public class FishRecoveryMonitoringController {

    @FXML private TableColumn<FishRecoveryMonitoring, LocalDate> monitoringDateCol;
    @FXML private DatePicker monitoringDatePicker;
    @FXML private TextField observedSymptomsTextField;
    @FXML private TableColumn<FishRecoveryMonitoring, Integer> monitoringIdCol;
    @FXML private ComboBox<String> recoveryStatusComboBox;
    @FXML private TextField caseIdTextField;
    @FXML private TableColumn<FishRecoveryMonitoring, String> statusCol;
    @FXML private TextField monitoringIdTextField;
    @FXML private TableView<FishRecoveryMonitoring> recoveryTableView;
    @FXML private TableColumn<FishRecoveryMonitoring, String> conditionCol;
    @FXML private TableColumn<FishRecoveryMonitoring, Integer> caseIdCol;
    @FXML private ComboBox<String> recoveryConditionComboBox;
    @FXML private TableColumn<FishRecoveryMonitoring, String> fishIdCol;
    @FXML private TextArea remarksTextArea;
    @FXML private TextField fishIdTextField;
    @FXML private ComboBox<String> filterRecoveryStatusComboBox;
    @FXML private TableColumn<FishRecoveryMonitoring, String> symptomsCol;
    @FXML private TableColumn<FishRecoveryMonitoring, String> remarksCol;

    private ArrayList<FishRecoveryMonitoring> monitoringList;

    @FXML
    public void initialize() {
        monitoringList = new ArrayList<>();

        monitoringIdCol.setCellValueFactory(new PropertyValueFactory<>("monitoringId"));
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        fishIdCol.setCellValueFactory(new PropertyValueFactory<>("fishId"));
        conditionCol.setCellValueFactory(new PropertyValueFactory<>("recoveryCondition"));
        symptomsCol.setCellValueFactory(new PropertyValueFactory<>("observedSymptoms"));
        monitoringDateCol.setCellValueFactory(new PropertyValueFactory<>("monitoringDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("recoveryStatus"));
        remarksCol.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        recoveryConditionComboBox.getItems().addAll("Improving", "Stable", "Critical", "Fully Recovered");
        recoveryStatusComboBox.getItems().addAll("Ongoing", "Recovered", "Requires Re-treatment");
        filterRecoveryStatusComboBox.getItems().addAll("All", "Ongoing", "Recovered", "Requires Re-treatment");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveMonitoringButtonOA(ActionEvent actionEvent) {
        if (monitoringIdTextField.getText().isEmpty() || caseIdTextField.getText().isEmpty() ||
                fishIdTextField.getText().isEmpty() || recoveryConditionComboBox.getValue() == null ||
                observedSymptomsTextField.getText().isEmpty() || monitoringDatePicker.getValue() == null ||
                recoveryStatusComboBox.getValue() == null || remarksTextArea.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(monitoringIdTextField.getText());
        int caseId = Integer.parseInt(caseIdTextField.getText());
        String fishId = fishIdTextField.getText();
        String condition = recoveryConditionComboBox.getValue();
        String symptoms = observedSymptomsTextField.getText();
        LocalDate date = monitoringDatePicker.getValue();
        String status = recoveryStatusComboBox.getValue();
        String remarks = remarksTextArea.getText();

        FishRecoveryMonitoring record = new FishRecoveryMonitoring(id, caseId, fishId, condition, symptoms, date, status, remarks);
        monitoringList.add(record);
        recoveryTableView.getItems().add(record);

        monitoringIdTextField.clear();
        caseIdTextField.clear();
        fishIdTextField.clear();
        recoveryConditionComboBox.setValue(null);
        observedSymptomsTextField.clear();
        monitoringDatePicker.setValue(null);
        recoveryStatusComboBox.setValue(null);
        remarksTextArea.clear();

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Recovery monitoring record saved!");
    }

    @FXML
    public void updateMonitoringButtonOA(ActionEvent actionEvent) {
        if (monitoringIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Monitoring ID to update.");
            return;
        }

        int targetId = Integer.parseInt(monitoringIdTextField.getText());
        boolean found = false;

        for (FishRecoveryMonitoring item : monitoringList) {
            if (item.getMonitoringId() == targetId) {
                found = true;
                if (recoveryConditionComboBox.getValue() != null) {
                    item.setRecoveryCondition(recoveryConditionComboBox.getValue());
                }
                if (!observedSymptomsTextField.getText().isEmpty()) {
                    item.setObservedSymptoms(observedSymptomsTextField.getText());
                }
                if (recoveryStatusComboBox.getValue() != null) {
                    item.setRecoveryStatus(recoveryStatusComboBox.getValue());
                }
                if (!remarksTextArea.getText().isEmpty()) {
                    item.setRemarks(remarksTextArea.getText());
                }
                break;
            }
        }

        if (found) {
            recoveryTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Recovery monitoring record updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Monitoring ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedStatus = filterRecoveryStatusComboBox.getValue();

        recoveryTableView.getItems().clear();
        for (FishRecoveryMonitoring item : monitoringList) {
            if (selectedStatus == null || selectedStatus.equals("All") || item.getRecoveryStatus().equals(selectedStatus)) {
                recoveryTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterRecoveryStatusComboBox.setValue(null);
        recoveryTableView.getItems().clear();
        recoveryTableView.getItems().addAll(monitoringList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}