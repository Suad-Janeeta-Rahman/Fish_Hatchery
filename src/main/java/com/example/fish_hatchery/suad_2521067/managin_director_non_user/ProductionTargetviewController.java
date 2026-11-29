package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class ProductionTargetviewController
{
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private ComboBox<String> monthCommboBox;
    @javafx.fxml.FXML
    private TableColumn<ProductionTarget, String> speciesNameCol;
    @javafx.fxml.FXML
    private Label productionTargetLabel;
    @javafx.fxml.FXML
    private ComboBox<String> speciesNameComboBox;
    @javafx.fxml.FXML
    private TableView<ProductionTarget> tableView;
    @javafx.fxml.FXML
    private TextField revenueTextField;
    @javafx.fxml.FXML
    private TableColumn<ProductionTarget, Float> revenueCol;
    @javafx.fxml.FXML
    private Label monthLabel;
    @javafx.fxml.FXML
    private Label quantitylabel;
    @javafx.fxml.FXML
    private Label revenueLabel;
    @javafx.fxml.FXML
    private TableColumn<ProductionTarget, Integer> quantityCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionTarget, String> monthCol;
    @javafx.fxml.FXML
    private TextField quantityTextField;

    @javafx.fxml.FXML
    public void initialize() {

        monthCol.setCellValueFactory(new PropertyValueFactory<>("month"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        revenueCol.setCellValueFactory(new PropertyValueFactory<>("revenue"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));

        monthCommboBox.getItems().addAll("January", "February", "March");
        speciesNameComboBox.getItems().addAll("Rui", "Hilsha", "Carp");
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}