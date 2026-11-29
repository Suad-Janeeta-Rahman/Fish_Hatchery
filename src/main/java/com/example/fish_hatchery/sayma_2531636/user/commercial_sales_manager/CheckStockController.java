package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CheckStockController
{
    @javafx.fxml.FXML
    private Label checkStockLabel;
    @javafx.fxml.FXML
    private ComboBox<String> filterBySpeciesComboBox;
    @javafx.fxml.FXML
    private Label availableQuantityLabel;
    @javafx.fxml.FXML
    private ComboBox<String> filterBySizeComboBox;
    @javafx.fxml.FXML
    private TableColumn<CheckStock, Integer> availableQuantityTableColumn;
    @javafx.fxml.FXML
    private TextField availableQuantityTextField;
    @javafx.fxml.FXML
    private DatePicker lastUpdatedDatePicker;
    @javafx.fxml.FXML
    private TableColumn<CheckStock, String> speciesTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CheckStock, LocalDate> lastUpdatedTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CheckStock, String> sizeTableColumn;
    @javafx.fxml.FXML
    private TableView<CheckStock> tableViewId;

    @javafx.fxml.FXML
    public void initialize() {
        filterBySpeciesComboBox.getItems().addAll("Rui", "Katla", "Hilsa", "Carp") ;
        filterBySizeComboBox.getItems().addAll("Large", "Medium", "Small") ;

        speciesTableColumn.setCellValueFactory(new PropertyValueFactory<>("species"));
        sizeTableColumn.setCellValueFactory(new PropertyValueFactory<>("size"));


    }

    @Deprecated
    public void viewStockRecordsButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void checkStockButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearFilterButtonOA(ActionEvent actionEvent) {
        filterBySpeciesComboBox.setValue(null);
        filterBySizeComboBox.setValue(null);

        checkStockLabel.setText(null);
    }
}