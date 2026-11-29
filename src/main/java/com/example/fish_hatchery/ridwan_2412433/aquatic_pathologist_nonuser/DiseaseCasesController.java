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

public class DiseaseCasesController {

    @FXML private TextField diseaseNameTextField;
    @FXML private ComboBox<String> filterStatusComboBox;
    @FXML private TableColumn<DiseaseCases, String> diseaseTypeCol;
    @FXML private ComboBox<String> diseaseTypeComboBox;
    @FXML private TableColumn<DiseaseCases, String> pondIdCol;
    @FXML private TextField affectedQuantityTextField;
    @FXML private DatePicker reportedDatePicker;
    @FXML private TextField pondIdTextField;
    @FXML private TableColumn<DiseaseCases, String> diseaseNameCol;
    @FXML private TextField caseIdTextField;
    @FXML private TableColumn<DiseaseCases, String> statusCol;
    @FXML private ComboBox<String> filterTypeComboBox;
    @FXML private TableColumn<DiseaseCases, Integer> caseIdCol;
    @FXML private TableColumn<DiseaseCases, String> fishIdCol;
    @FXML private TableView<DiseaseCases> diseaseCasesTableView;
    @FXML private TableColumn<DiseaseCases, Integer> affectedQtyCol;
    @FXML private TableColumn<DiseaseCases, LocalDate> reportedDateCol;
    @FXML private TextField fishIdTextField;
    @FXML private ComboBox<String> caseStatusComboBox;

    private ArrayList<DiseaseCases> casesList;

    @FXML
    public void initialize() {
        casesList = new ArrayList<>();

        caseIdCol.setCellValueFactory(new PropertyValueFactory<>("caseId"));
        fishIdCol.setCellValueFactory(new PropertyValueFactory<>("fishId"));
        diseaseNameCol.setCellValueFactory(new PropertyValueFactory<>("diseaseName"));
        diseaseTypeCol.setCellValueFactory(new PropertyValueFactory<>("diseaseType"));
        affectedQtyCol.setCellValueFactory(new PropertyValueFactory<>("affectedQuantity"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        reportedDateCol.setCellValueFactory(new PropertyValueFactory<>("reportedDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("caseStatus"));

        diseaseTypeComboBox.getItems().addAll("Bacterial", "Viral", "Fungal", "Parasitic", "Environmental");
        caseStatusComboBox.getItems().addAll("Open", "Under Investigation", "Under Treatment", "Closed");

        filterTypeComboBox.getItems().addAll("All", "Bacterial", "Viral", "Fungal", "Parasitic", "Environmental");
        filterStatusComboBox.getItems().addAll("All", "Open", "Under Investigation", "Under Treatment", "Closed");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    public void saveCaseButtonOA(ActionEvent actionEvent) {
        if (caseIdTextField.getText().isEmpty() || fishIdTextField.getText().isEmpty() ||
                diseaseNameTextField.getText().isEmpty() || diseaseTypeComboBox.getValue() == null ||
                affectedQuantityTextField.getText().isEmpty() || pondIdTextField.getText().isEmpty() ||
                reportedDatePicker.getValue() == null || caseStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(caseIdTextField.getText());
        String fishId = fishIdTextField.getText();
        String name = diseaseNameTextField.getText();
        String type = diseaseTypeComboBox.getValue();
        int qty = Integer.parseInt(affectedQuantityTextField.getText());
        String pond = pondIdTextField.getText();
        LocalDate date = reportedDatePicker.getValue();
        String status = caseStatusComboBox.getValue();

        if (qty < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Affected quantity cannot be negative.");
            return;
        }

        DiseaseCases newCase = new DiseaseCases(id, fishId, name, type, qty, pond, date, status);
        casesList.add(newCase);
        diseaseCasesTableView.getItems().add(newCase);

        caseIdTextField.clear();
        fishIdTextField.clear();
        diseaseNameTextField.clear();
        diseaseTypeComboBox.setValue(null);
        affectedQuantityTextField.clear();
        pondIdTextField.clear();
        reportedDatePicker.setValue(null);
        caseStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Disease case saved!");
    }

    @FXML
    public void updateCaseButtonOA(ActionEvent actionEvent) {
        if (caseIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Case ID to update.");
            return;
        }

        int targetId = Integer.parseInt(caseIdTextField.getText());
        boolean found = false;

        for (DiseaseCases item : casesList) {
            if (item.getCaseId() == targetId) {
                found = true;
                if (caseStatusComboBox.getValue() != null) {
                    item.setCaseStatus(caseStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            diseaseCasesTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Disease case status updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Case ID not found.");
        }
    }

    @FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedType = filterTypeComboBox.getValue();
        String selectedStatus = filterStatusComboBox.getValue();

        diseaseCasesTableView.getItems().clear();
        for (DiseaseCases item : casesList) {
            boolean matchType = (selectedType == null || selectedType.equals("All") || item.getDiseaseType().equals(selectedType));
            boolean matchStatus = (selectedStatus == null || selectedStatus.equals("All") || item.getCaseStatus().equals(selectedStatus));
            if (matchType && matchStatus) {
                diseaseCasesTableView.getItems().add(item);
            }
        }
    }

    @FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterTypeComboBox.setValue(null);
        filterStatusComboBox.setValue(null);
        diseaseCasesTableView.getItems().clear();
        diseaseCasesTableView.getItems().addAll(casesList);
    }

    @FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/aquatic_pathologist/fishHealthRecordsView.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }
}