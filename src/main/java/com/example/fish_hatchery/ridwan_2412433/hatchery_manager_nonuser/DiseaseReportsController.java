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

public class DiseaseReportsController
{
    @javafx.fxml.FXML
    private TextField diseaseNameTextField;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> reportStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> severityCol;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> pondIdCol;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, LocalDate> reportDateCol;
    @javafx.fxml.FXML
    private TableView<DiseaseReports> diseaseTableView;
    @javafx.fxml.FXML
    private TextField affectedQuantityTextField;
    @javafx.fxml.FXML
    private TextField pondIdTextField;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> batchIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterSeverityComboBox;
    @javafx.fxml.FXML
    private TextField reportIdTextField;
    @javafx.fxml.FXML
    private DatePicker reportDatePicker;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> diseaseNameCol;
    @javafx.fxml.FXML
    private TextField batchIdTextField;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> statusCol;
    @javafx.fxml.FXML
    private ComboBox<String> fishSpeciesComboBox;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, String> speciesCol;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, Integer> affectedQtyCol;
    @javafx.fxml.FXML
    private ComboBox<String> severityComboBox;
    @javafx.fxml.FXML
    private TableColumn<DiseaseReports, Integer> reportIdCol;

    private ArrayList<DiseaseReports> reportsList;

    @javafx.fxml.FXML
    public void initialize() {
        reportsList = new ArrayList<>();

        reportIdCol.setCellValueFactory(new PropertyValueFactory<>("reportId"));
        speciesCol.setCellValueFactory(new PropertyValueFactory<>("fishSpecies"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        batchIdCol.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        affectedQtyCol.setCellValueFactory(new PropertyValueFactory<>("affectedQuantity"));
        diseaseNameCol.setCellValueFactory(new PropertyValueFactory<>("diseaseName"));
        reportDateCol.setCellValueFactory(new PropertyValueFactory<>("reportDate"));
        severityCol.setCellValueFactory(new PropertyValueFactory<>("severity"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("reportStatus"));

        fishSpeciesComboBox.getItems().addAll("Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        severityComboBox.getItems().addAll("Low", "Moderate", "High", "Critical");
        reportStatusComboBox.getItems().addAll("Open", "Under Treatment", "Resolved");

        filterSeverityComboBox.getItems().addAll("All", "Low", "Moderate", "High", "Critical");
        filterStatusComboBox.getItems().addAll("All", "Open", "Under Treatment", "Resolved");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void saveReportButtonOA(ActionEvent actionEvent) {
        if (reportIdTextField.getText().isEmpty() || fishSpeciesComboBox.getValue() == null ||
                pondIdTextField.getText().isEmpty() || batchIdTextField.getText().isEmpty() ||
                affectedQuantityTextField.getText().isEmpty() || diseaseNameTextField.getText().isEmpty() ||
                reportDatePicker.getValue() == null || severityComboBox.getValue() == null ||
                reportStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(reportIdTextField.getText());
        String species = fishSpeciesComboBox.getValue();
        String pond = pondIdTextField.getText();
        String batch = batchIdTextField.getText();
        int affectedQty = Integer.parseInt(affectedQuantityTextField.getText());
        String disease = diseaseNameTextField.getText();
        LocalDate date = reportDatePicker.getValue();
        String severity = severityComboBox.getValue();
        String status = reportStatusComboBox.getValue();

        if (affectedQty < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Affected quantity cannot be negative.");
            return;
        }

        DiseaseReports newReport = new DiseaseReports(id, species, pond, batch, affectedQty, disease, date, severity, status);
        reportsList.add(newReport);
        diseaseTableView.getItems().add(newReport);

        reportIdTextField.clear();
        fishSpeciesComboBox.setValue(null);
        pondIdTextField.clear();
        batchIdTextField.clear();
        affectedQuantityTextField.clear();
        diseaseNameTextField.clear();
        reportDatePicker.setValue(null);
        severityComboBox.setValue(null);
        reportStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Disease report saved!");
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
        filterSeverityComboBox.setValue(null);
        filterStatusComboBox.setValue(null);
        diseaseTableView.getItems().clear();
        diseaseTableView.getItems().addAll(reportsList);
    }

    @javafx.fxml.FXML
    public void updateReportButtonOA(ActionEvent actionEvent) {
        if (reportIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Report ID to update.");
            return;
        }

        int targetId = Integer.parseInt(reportIdTextField.getText());
        boolean found = false;

        for (DiseaseReports item : reportsList) {
            if (item.getReportId() == targetId) {
                found = true;
                if (reportStatusComboBox.getValue() != null) {
                    item.setReportStatus(reportStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            diseaseTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Disease report status updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Report ID not found.");
        }
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedSeverity = filterSeverityComboBox.getValue();
        String selectedStatus = filterStatusComboBox.getValue();

        diseaseTableView.getItems().clear();
        for (DiseaseReports item : reportsList) {
            boolean matchSeverity = (selectedSeverity == null || selectedSeverity.equals("All") || item.getSeverity().equals(selectedSeverity));
            boolean matchStatus = (selectedStatus == null || selectedStatus.equals("All") || item.getReportStatus().equals(selectedStatus));
            if (matchSeverity && matchStatus) {
                diseaseTableView.getItems().add(item);
            }
        }
    }
}