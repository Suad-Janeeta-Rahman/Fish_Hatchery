package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class ProfitReportviewController
{
    @javafx.fxml.FXML
    private TableView<ProfitReport> tableView;
    @javafx.fxml.FXML
    private TableColumn<ProfitReport, String> profitCol;
    @javafx.fxml.FXML
    private TextField revenueTextField;
    @javafx.fxml.FXML
    private TableColumn<ProfitReport, Float> revenueCol;
    @javafx.fxml.FXML
    private Label monthLabel;
    @javafx.fxml.FXML
    private TextField exepenseTextFiled;
    @javafx.fxml.FXML
    private Label profitLabel;
    @javafx.fxml.FXML
    private Label expenseLabel;
    @javafx.fxml.FXML
    private TableColumn<ProfitReport, Float> expenseCol;
    @javafx.fxml.FXML
    private Label revenueLabel;
    @javafx.fxml.FXML
    private ComboBox<String> monthComboBox;
    @javafx.fxml.FXML
    private Label profitReportLabel;
    @javafx.fxml.FXML
    private TableColumn<ProfitReport, String> monthCol;

    @javafx.fxml.FXML
    public void initialize() {
        expenseCol.setCellValueFactory(new PropertyValueFactory<>("expense"));
        monthCol.setCellValueFactory(new PropertyValueFactory<>("month"));
        profitCol.setCellValueFactory(new PropertyValueFactory<>("profit"));
        revenueCol.setCellValueFactory(new PropertyValueFactory<>("revenue"));

        monthComboBox.getItems().addAll("January", "February", "March");
    }

    @javafx.fxml.FXML
    public void backToDashboard(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ClearMouseClick(ActionEvent actionEvent) {
    }
}