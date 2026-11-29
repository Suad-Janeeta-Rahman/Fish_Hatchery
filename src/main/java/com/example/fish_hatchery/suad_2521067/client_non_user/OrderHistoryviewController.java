package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class OrderHistoryviewController
{
    @javafx.fxml.FXML
    private TableColumn<OrderHistory, String> speciesNameCol;
    @javafx.fxml.FXML
    private TableColumn<OrderHistory, Float> amountCol;
    @javafx.fxml.FXML
    private TableColumn<OrderHistory, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<OrderHistory, Integer> quantityCol;
    @javafx.fxml.FXML
    private TableView<OrderHistory> tableView;
    @javafx.fxml.FXML
    private ComboBox<String> speciesNameComboBox;
    @javafx.fxml.FXML
    private Label orderHistoryFilter;

    @javafx.fxml.FXML
    public void initialize() {
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));

        speciesNameComboBox.getItems().addAll("Rui", "Hilsha", "Carp");
    }

    @javafx.fxml.FXML
    public void clearMiuseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }
}