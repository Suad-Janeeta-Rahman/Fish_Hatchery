package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class orderviewController
{
    @javafx.fxml.FXML
    private TextField totalPriceTextField;
    @javafx.fxml.FXML
    private TableColumn<Order, String> speciesNameCol;
    @javafx.fxml.FXML
    private Label orderLabel;
    @javafx.fxml.FXML
    private Label totalPriceLabel;
    @javafx.fxml.FXML
    private TableColumn<Order, String> batchIdCol;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private DatePicker requestedDeliveryDatePicker;
    @javafx.fxml.FXML
    private TableColumn<Order, String> buyerIdCol;
    @javafx.fxml.FXML
    private Label speciesName;
    @javafx.fxml.FXML
    private Label deliveryAddreeLabel;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableColumn<Order, Integer> orderQuantityCol;
    @javafx.fxml.FXML
    private Label orderQuantityLabel;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private ComboBox<String> speciesNameComboBox;
    @javafx.fxml.FXML
    private TableView<Order> tableView;
    @javafx.fxml.FXML
    private TextField orderIdtextField;
    @javafx.fxml.FXML
    private TableColumn<Order, String> deliveryAddressCol;
    @javafx.fxml.FXML
    private TableColumn<Order,String> requestedDeliveryAddress;
    @javafx.fxml.FXML
    private TextField deliveryAddressTextField;
    @javafx.fxml.FXML
    private TableColumn<Order, String> orderIdCol;
    @javafx.fxml.FXML
    private TextField orderQuantityTextField;
    @javafx.fxml.FXML
    private Label batchIdLabel;
    @javafx.fxml.FXML
    private TableColumn<Order, Float> totalPriceCol;
    @javafx.fxml.FXML
    private ComboBox<String> batchIdComboBox;
    @javafx.fxml.FXML
    private Label requestedDeliveryDateLabel;

    @javafx.fxml.FXML
    public void initialize() {
        batchIdCol.setCellValueFactory(new PropertyValueFactory<>("batchId"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        deliveryAddressCol.setCellValueFactory(new PropertyValueFactory<>("deliveryAddress"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        orderQuantityCol.setCellValueFactory(new PropertyValueFactory<>("orderQuantity"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));
        totalPriceCol.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));

        batchIdComboBox.getItems().addAll("BATCH-101", "BATCH-102", "BATCH-103");
        speciesNameComboBox.getItems().addAll("Rui", "hilsha", "Carp");
    }

    @javafx.fxml.FXML
    public void placeOrderMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}