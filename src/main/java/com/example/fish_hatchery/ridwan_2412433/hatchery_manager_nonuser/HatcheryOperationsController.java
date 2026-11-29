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

public class HatcheryOperationsController
{
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> operationNameCol;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, LocalDate> endDateCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> operationTypeComboBox;
    @javafx.fxml.FXML
    private TableView<HatcheryOperations> operationsTableView;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, Integer> operationIdCol;
    @javafx.fxml.FXML
    private DatePicker startDatePicker;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> pondIdCol;
    @javafx.fxml.FXML
    private TextField pondIdTextField;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> operationTypeCol;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> batchIdCol;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> staffCol;
    @javafx.fxml.FXML
    private TextField assignedStaffTextField;
    @javafx.fxml.FXML
    private DatePicker endDatePicker;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, LocalDate> startDateCol;
    @javafx.fxml.FXML
    private TextField batchIdTextField;
    @javafx.fxml.FXML
    private TableColumn<HatcheryOperations, String> statusCol;
    @javafx.fxml.FXML
    private TextField operationNameTextField;
    @javafx.fxml.FXML
    private TextField operationIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> operationStatusComboBox;

    private ArrayList<HatcheryOperations> operationsList;

    @javafx.fxml.FXML
    public void initialize() {
        operationsList = new ArrayList<>();

        operationIdCol.setCellValueFactory(new PropertyValueFactory<>("operationId"));
        operationTypeCol.setCellValueFactory(new PropertyValueFactory<>("operationType"));
        pondIdCol.setCellValueFactory(new PropertyValueFactory<>("pondId"));
        staffCol.setCellValueFactory(new PropertyValueFactory<>("assignedStaff"));
        startDateCol.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDateCol.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("operationStatus"));

        operationTypeComboBox.getItems().addAll("Feeding", "Water Exchange", "Spawning", "Pond Cleaning", "Harvesting");
        operationStatusComboBox.getItems().addAll("Pending", "In Progress", "Completed");
        filterStatusComboBox.getItems().addAll("All", "Pending", "In Progress", "Completed");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void updateOperationButtonOA(ActionEvent actionEvent) {
        if (operationIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Operation ID to update.");
            return;
        }

        int targetId = Integer.parseInt(operationIdTextField.getText());
        boolean found = false;

        for (HatcheryOperations item : operationsList) {
            if (item.getOperationId() == targetId) {
                found = true;
                if (!assignedStaffTextField.getText().isEmpty()) {
                    item.setAssignedStaff(assignedStaffTextField.getText());
                }
                if (endDatePicker.getValue() != null) {
                    item.setEndDate(endDatePicker.getValue());
                }
                if (operationStatusComboBox.getValue() != null) {
                    item.setOperationStatus(operationStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            operationsTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Operation updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Operation ID not found.");
        }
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
        filterStatusComboBox.setValue(null);
        operationsTableView.getItems().clear();
        operationsTableView.getItems().addAll(operationsList);
    }

    @javafx.fxml.FXML
    public void saveOperationButtonOA(ActionEvent actionEvent) {
        if (operationIdTextField.getText().isEmpty() || operationNameTextField.getText().isEmpty() ||
                operationTypeComboBox.getValue() == null || pondIdTextField.getText().isEmpty() ||
                batchIdTextField.getText().isEmpty() || assignedStaffTextField.getText().isEmpty() ||
                startDatePicker.getValue() == null || endDatePicker.getValue() == null ||
                operationStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(operationIdTextField.getText());
        String name = operationNameTextField.getText();
        String type = operationTypeComboBox.getValue();
        String pond = pondIdTextField.getText();
        String batch = batchIdTextField.getText();
        String staff = assignedStaffTextField.getText();
        LocalDate start = startDatePicker.getValue();
        LocalDate end = endDatePicker.getValue();
        String status = operationStatusComboBox.getValue();

        HatcheryOperations newOp = new HatcheryOperations(id, name, type, pond, batch, staff, start, end, status);
        operationsList.add(newOp);
        operationsTableView.getItems().add(newOp);

        operationIdTextField.clear();
        operationNameTextField.clear();
        pondIdTextField.clear();
        batchIdTextField.clear();
        assignedStaffTextField.clear();
        operationTypeComboBox.setValue(null);
        startDatePicker.setValue(null);
        endDatePicker.setValue(null);
        operationStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Operation added successfully!");
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedStatus = filterStatusComboBox.getValue();

        operationsTableView.getItems().clear();
        for (HatcheryOperations item : operationsList) {
            if (selectedStatus == null || selectedStatus.equals("All") || item.getOperationStatus().equals(selectedStatus)) {
                operationsTableView.getItems().add(item);
            }
        }
    }
}