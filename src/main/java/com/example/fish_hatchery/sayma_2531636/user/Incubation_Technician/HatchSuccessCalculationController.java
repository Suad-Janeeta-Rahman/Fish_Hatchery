package com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class HatchSuccessCalculationController
{
    @javafx.fxml.FXML
    private Label hatchSuccessRatioCalculationLabel;
    @javafx.fxml.FXML
    private ComboBox<String> batchIdComboBox;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TextField hatchedCountTextField;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, String> batchIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Integer> totalEggsTableColumn;
    @javafx.fxml.FXML
    private TableView<HatchSuccessRecord> tableViewId;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Double> hatchedCountTableColumn;
    @javafx.fxml.FXML
    private Label hatchingRecordLabel;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Double> successRatioTableColumn;

    private ArrayList<HatchSuccessRecord> hatchSuccessRecordList = new ArrayList<>() ;

    @javafx.fxml.FXML
    public void initialize() {

        batchIdComboBox.getItems().addAll("BATCH-01", "BATCH-02", "BATCH-03", "BATCH-04");

        batchIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        hatchedCountTableColumn.setCellValueFactory(new PropertyValueFactory<>("hatchedCount"));
        totalEggsTableColumn.setCellValueFactory(new PropertyValueFactory<>("totalEggs"));
        successRatioTableColumn.setCellValueFactory(new PropertyValueFactory<>("hatchSuccessRatio"));
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        batchIdComboBox.setValue(null);

        hatchedCountTextField.clear() ;

        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void calculateButtonOA(ActionEvent actionEvent) {
        System.out.println("Calculate Button Clicked");

    }
}