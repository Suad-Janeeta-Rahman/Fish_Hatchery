package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class CheckStockController
{
    @javafx.fxml.FXML
    private Label checkStockLabel;
    @javafx.fxml.FXML
    private ComboBox<String> filterBySpeciesComboBox;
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

    private ArrayList<CheckStock> stockList = new ArrayList<>() ;
    @javafx.fxml.FXML
    private Label messageLabel;

    @javafx.fxml.FXML
    public void initialize() {
        lastUpdatedDatePicker.setValue(LocalDate.now());

        filterBySpeciesComboBox.getItems().addAll("Rui", "Katla", "Hilsa", "Carp") ;
        filterBySizeComboBox.getItems().addAll("Large", "Medium", "Small") ;

        speciesTableColumn.setCellValueFactory(new PropertyValueFactory<>("species"));
        sizeTableColumn.setCellValueFactory(new PropertyValueFactory<>("size"));
        availableQuantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("availableQuantity"));
        lastUpdatedTableColumn.setCellValueFactory(new PropertyValueFactory<>("lastUpdated"));
    }

    @javafx.fxml.FXML
    public void checkStockButtonOA(ActionEvent actionEvent) {
        CheckStock Stock = new CheckStock(
                filterBySpeciesComboBox.getValue(),
                Integer.parseInt(availableQuantityTextField.getText()),
                filterBySizeComboBox.getValue(),
                lastUpdatedDatePicker.getValue()
        );

        tableViewId.getItems().add(Stock) ;

        stockList.add(Stock) ;

        messageLabel.setText("Available");
    }

    @javafx.fxml.FXML
    public void clearFilterButtonOA(ActionEvent actionEvent) {
        filterBySpeciesComboBox.setValue(null);
        filterBySizeComboBox.setValue(null);

        availableQuantityTextField.clear();
        lastUpdatedDatePicker.setValue(null);

        messageLabel.setText(null);
    }
}