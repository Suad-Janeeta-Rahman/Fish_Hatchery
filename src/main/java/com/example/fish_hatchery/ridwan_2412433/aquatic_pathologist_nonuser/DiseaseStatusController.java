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

public class DiseaseStatusController {

    @FXML private TextField diseaseNameTextField;
    @FXML private ComboBox<String> filterCurrentStatusComboBox;
    @FXML private TableColumn<DiseaseStatus, String> currentStatusCol;
    @FXML private TableColumn<DiseaseStatus, LocalDate> updatedDateCol;
    @FXML private TableColumn<DiseaseStatus, Integer> statusIdCol;
    @FXML private TableColumn<DiseaseStatus, String> previousStatusCol;
    @FXML private DatePicker updatedDatePicker;
    @FXML private TableColumn<DiseaseStatus, String> diseaseNameCol;
    @FXML private TextField caseIdTextField;
    @FXML private TextField statusIdTextField;
    @FXML private TableColumn<DiseaseStatus, Integer> caseIdCol;
    @FXML private ComboBox<String> currentStatusComboBox;
    @FXML private TextArea remarksTextArea;
    @FXML private TableView<DiseaseStatus> diseaseStatusTableView;
    @FXML private ComboBox<String> previousStatusComboBox;
    @FXML private TableColumn<DiseaseStatus, String> remarksCol;

    private ArrayList<DiseaseStatus> statusList;

    @FXML
    public void initialize() {
        statusList = new ArrayList<>();

        statusIdCol.setCellValueFactory(new PropertyValueFactory<>("statusId"));
        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        diseaseNameCol.setCellValueFactory(new PropertyValueFactory<>("diseaseName"));
        previousStatusCol.setCellValueFactory(new PropertyValueFactory<>("previousStatus"));
        currentStatusCol.setCellValueFactory(new PropertyValueFactory<>("currentStatus"));
        updatedDateCol.setCellValueFactory(new PropertyValueFactory<>("updatedDate"));
        remarksCol.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        previousStatusComboBox.getItems().addAll("Detected", "Under Observation", "Critical", "Under Treatment");
        currentStatusComboBox.getItems().addAll("Under Observation", "Critical", "Under Treatment", "Recovering", "Resolved");
        filterCurrentStatusComboBox.getItems().addAll("All", "Under Observation", "Critical", "Under Treatment", "Recovering", "Resolved");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveStatusButtonOA(ActionEvent actionEvent) {
        if (statusIdTextField.getText().isEmpty() || caseIdTextField.getText().isEmpty() ||
                diseaseNameTextField.getText().isEmpty() || previousStatusComboBox.getValue() == null ||
                currentStatusComboBox.getValue() == null || updatedDatePicker.getValue() == null ||
                remarksTextArea.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(statusIdTextField.getText());
        int caseId = Integer.parseInt(caseIdTextField.getText());
        String disease = diseaseNameTextField.getText();
        String prevStatus = previousStatusComboBox.getValue();
        String currStatus = currentStatusComboBox.getValue();
        LocalDate date = updatedDatePicker.getValue();
        String remarks = remarksTextArea.getText();

        DiseaseStatus statusObj = new DiseaseStatus(id, caseId, disease, prevStatus, currStatus, date, remarks);
        statusList.add(statusObj);
        diseaseStatusTableView.getItems().add(statusObj);

        statusIdTextField.clear();
        caseIdTextField.clear();
        diseaseNameTextField.clear();
        previousStatusComboBox.setValue(null);
        currentStatusComboBox.setValue(null);
        updatedDatePicker.setValue(null);
        remarksTextArea.clear();

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Disease status record saved!");
    }

    @FXML
    public void updateStatusButtonOA(ActionEvent actionEvent) {
        if (statusIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Status ID to update.");
            return;
        }

        int targetId = Integer.parseInt(statusIdTextField.getText());
        boolean found = false;

        for (DiseaseStatus item : statusList) {
            if (item.getStatusId() == targetId) {
                found = true;
                if (currentStatusComboBox.getValue() != null) {
                    item.setCurrentStatus(currentStatusComboBox.getValue());
                }
                if (!remarksTextArea.getText().isEmpty()) {
                    item.setRemarks(remarksTextArea.getText());
                }
                break;
            }
        }

        if (found) {
            diseaseStatusTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Disease status updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Status ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedStatus = filterCurrentStatusComboBox.getValue();

        diseaseStatusTableView.getItems().clear();
        for (DiseaseStatus item : statusList) {
            if (selectedStatus == null || selectedStatus.equals("All") || item.getCurrentStatus().equals(selectedStatus)) {
                diseaseStatusTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterCurrentStatusComboBox.setValue(null);
        diseaseStatusTableView.getItems().clear();
        diseaseStatusTableView.getItems().addAll(statusList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}