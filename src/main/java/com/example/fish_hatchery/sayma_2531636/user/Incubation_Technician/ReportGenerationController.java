package com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class ReportGenerationController
{
    @javafx.fxml.FXML
    private DatePicker endDateDatePicker;
    @javafx.fxml.FXML
    private Label incubationPerformanceReportLabel;
    @javafx.fxml.FXML
    private ComboBox<String> reportTypeComboBox;
    @javafx.fxml.FXML
    private DatePicker startDateDatePicker;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private Label incubationPerformanceSummaryLabel;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord,Double> avgTemperatureTableColumn;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, String> batchRegistrationTableColumn;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Integer> larvaeTrasferTableColumn;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Integer> totalMortalityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord, Double> avgOxygenLevelTableColumn;
    @javafx.fxml.FXML
    private TableView<HatchSuccessRecord> tableViewId;
    @javafx.fxml.FXML
    private TableColumn<HatchSuccessRecord,Double> hatchSuccessRatio;


    private ArrayList<IncubationReport> report = new ArrayList<>() ;


    @javafx.fxml.FXML
    public void initialize() {
        startDateDatePicker.setValue(LocalDate.now());
        endDateDatePicker.setValue(LocalDate.now());

        reportTypeComboBox.getItems().addAll("Daily", "Weekly") ;
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        reportTypeComboBox.setValue(null);

        startDateDatePicker.setValue(null);
        endDateDatePicker.setValue(null);

        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void generateReportButtonOA(ActionEvent actionEvent) {
        System.out.println("Generate Report Button Clicked!");
    }
}