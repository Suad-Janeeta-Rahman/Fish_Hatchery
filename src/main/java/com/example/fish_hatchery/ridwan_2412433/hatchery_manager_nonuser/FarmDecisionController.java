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

public class FarmDecisionController
{
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, String> typeCol;
    @javafx.fxml.FXML
    private ComboBox<String> decisionStatusComboBox;
    @javafx.fxml.FXML
    private TableView<FarmDecision> decisionTableView;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, String> titleCol;
    @javafx.fxml.FXML
    private DatePicker decisionDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> filterStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, Integer> decisionIdCol;
    @javafx.fxml.FXML
    private TextField decisionTitleTextField;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, String> descriptionCol;
    @javafx.fxml.FXML
    private TextArea decisionDescriptionTextArea;
    @javafx.fxml.FXML
    private ComboBox<String> priorityComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> decisionTypeComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> filterPriorityComboBox;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, String> statusCol;
    @javafx.fxml.FXML
    private TableColumn<FarmDecision, String> priorityCol;
    @javafx.fxml.FXML
    private TextField decisionIdTextField;

    private ArrayList<FarmDecision> decisionList;

    @javafx.fxml.FXML
    public void initialize() {
        decisionList = new ArrayList<>();

        decisionIdCol.setCellValueFactory(new PropertyValueFactory<>("decisionId"));
        titleCol.setCellValueFactory(new PropertyValueFactory<>("decisionTitle"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("decisionDescription"));
        typeCol.setCellValueFactory(new PropertyValueFactory<>("decisionType"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("decisionDate"));
        priorityCol.setCellValueFactory(new PropertyValueFactory<>("priority"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("decisionStatus"));

        decisionTypeComboBox.getItems().addAll("Stocking", "Feed Purchase", "Water Treatment", "Harvesting", "Disease Control");
        priorityComboBox.getItems().addAll("Low", "Medium", "High", "Urgent");
        decisionStatusComboBox.getItems().addAll("Pending", "Approved", "Implemented");

        filterPriorityComboBox.getItems().addAll("All", "Low", "Medium", "High", "Urgent");
        filterStatusComboBox.getItems().addAll("All", "Pending", "Approved", "Implemented");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void updateDecisionButtonOA(ActionEvent actionEvent) {
        if (decisionIdTextField.getText().isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please enter Decision ID to update.");
            return;
        }

        int targetId = Integer.parseInt(decisionIdTextField.getText());
        boolean found = false;

        for (FarmDecision item : decisionList) {
            if (item.getDecisionId() == targetId) {
                found = true;
                if (!decisionDescriptionTextArea.getText().isEmpty()) {
                    item.setDecisionDescription(decisionDescriptionTextArea.getText());
                }
                if (priorityComboBox.getValue() != null) {
                    item.setPriority(priorityComboBox.getValue());
                }
                if (decisionStatusComboBox.getValue() != null) {
                    item.setDecisionStatus(decisionStatusComboBox.getValue());
                }
                break;
            }
        }

        if (found) {
            decisionTableView.refresh();
            showAlert(Alert.AlertType.INFORMATION, "Updated", "Farm decision updated!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Not Found", "Decision ID not found.");
        }
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent)throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/hatchery_manager/farmDashboard.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @javafx.fxml.FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterPriorityComboBox.setValue(null);
        filterStatusComboBox.setValue(null);
        decisionTableView.getItems().clear();
        decisionTableView.getItems().addAll(decisionList);
    }

    @javafx.fxml.FXML
    public void saveDecisionButtonOA(ActionEvent actionEvent) {
        if (decisionIdTextField.getText().isEmpty() || decisionTitleTextField.getText().isEmpty() ||
                decisionDescriptionTextArea.getText().isEmpty() || decisionTypeComboBox.getValue() == null ||
                decisionDatePicker.getValue() == null || priorityComboBox.getValue() == null ||
                decisionStatusComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(decisionIdTextField.getText());
        String title = decisionTitleTextField.getText();
        String description = decisionDescriptionTextArea.getText();
        String type = decisionTypeComboBox.getValue();
        LocalDate date = decisionDatePicker.getValue();
        String priority = priorityComboBox.getValue();
        String status = decisionStatusComboBox.getValue();

        FarmDecision newDecision = new FarmDecision(id, title, description, type, date, priority, status);
        decisionList.add(newDecision);
        decisionTableView.getItems().add(newDecision);

        decisionIdTextField.clear();
        decisionTitleTextField.clear();
        decisionDescriptionTextArea.clear();
        decisionTypeComboBox.setValue(null);
        decisionDatePicker.setValue(null);
        priorityComboBox.setValue(null);
        decisionStatusComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Farm decision saved!");
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedPriority = filterPriorityComboBox.getValue();
        String selectedStatus = filterStatusComboBox.getValue();

        decisionTableView.getItems().clear();
        for (FarmDecision item : decisionList) {
            boolean matchPriority = (selectedPriority == null || selectedPriority.equals("All") || item.getPriority().equals(selectedPriority));
            boolean matchStatus = (selectedStatus == null || selectedStatus.equals("All") || item.getDecisionStatus().equals(selectedStatus));
            if (matchPriority && matchStatus) {
                decisionTableView.getItems().add(item);
            }
        }
    }
}