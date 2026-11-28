package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class OrderAvailabilityController
{
    @javafx.fxml.FXML
    private TextField requestedQuantityTextField;
    @javafx.fxml.FXML
    private TextField productTextField;
    @javafx.fxml.FXML
    private Label messageaLabel;
    @javafx.fxml.FXML
    private TableColumn<OrderAvailability, String> orderIdTableColumn;
    @javafx.fxml.FXML
    private TableColumn<OrderAvailability, String> productTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private Label verificationHistoryLabel;
    @javafx.fxml.FXML
    private TextField availableStockTextField;
    @javafx.fxml.FXML
    private Label orderAvailabilityVerificationLabel;
    @javafx.fxml.FXML
    private TableColumn<OrderAvailability, Integer> requestedTableColumn;
    @javafx.fxml.FXML
    private TextField availabilityStatusTextField;
    @javafx.fxml.FXML
    private TableView<OrderAvailability> tableViewId;
    @javafx.fxml.FXML
    private TableColumn<OrderAvailability, Integer> stockTableColumn;
    @javafx.fxml.FXML
    private TableColumn<OrderAvailability, String> statusTableColumn;

    @javafx.fxml.FXML
    public void initialize() {
        orderIdComboBox.getItems().addAll("ORD-001", "ORD-002", "ORD-003", "ORD-004") ;

        orderIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        productTableColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        requestedTableColumn.setCellValueFactory(new PropertyValueFactory<>("requestedQuantity"));
        stockTableColumn.setCellValueFactory(new PropertyValueFactory<>("availableStock"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("availabilityStatus"));
    }

    @javafx.fxml.FXML
    public void verifyAvailabilityButtonOA(ActionEvent actionEvent) {
    }
}