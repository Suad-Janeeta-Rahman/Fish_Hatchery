package com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class JarAssignmentController
{
    @javafx.fxml.FXML
    private TextField eggCountingTextField;
    @javafx.fxml.FXML
    private Label jarAssignmentLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> batchIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> jarIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<JarAssignment, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<JarAssignment, String> batchIdTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TableColumn<JarAssignment, String> jarIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<JarAssignment, Integer> eggCountingTableColumn;
    @javafx.fxml.FXML
    private TableView<JarAssignment> tableViewId;

    private ArrayList<JarAssignment> jarList = new ArrayList<>() ;

    @javafx.fxml.FXML
    public void initialize() {
        batchIdComboBox.getItems().addAll("BATCH-01", "BATCH-02", "BATCH-03", "BATCH_04") ;
        jarIdComboBox.getItems().addAll("JAR-01", "JAR-02", "JAR-03", "JAR-04") ;
        statusComboBox.getItems().addAll("Assigned", "In Progress", "Completed") ;

        batchIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        jarIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("jarId"));
        eggCountingTableColumn.setCellValueFactory(new PropertyValueFactory<>("eggCount"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        batchIdComboBox.setValue(null);
        jarIdComboBox.setValue(null);
        statusComboBox.setValue(null);

        eggCountingTextField.clear() ;

        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void assignButtonOA(ActionEvent actionEvent) {
        JarAssignment Jar = new JarAssignment(
                batchIdComboBox.getValue(),
                jarIdComboBox.getValue(),
                Integer.parseInt(eggCountingTextField.getText()),
                statusComboBox.getValue()
        ) ;

        tableViewId.getItems().add(Jar);

        jarList.add(Jar) ;

        messageLabel.setText("Jar Assigned Completed");
    }

}