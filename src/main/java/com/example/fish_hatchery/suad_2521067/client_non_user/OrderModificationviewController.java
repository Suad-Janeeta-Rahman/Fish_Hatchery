package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class OrderModificationviewController
{
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> speciesNameCol;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> reasonCol;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> modivficationIdCol;
    @javafx.fxml.FXML
    private Label newDeliveryDateLabel;
    @javafx.fxml.FXML
    private DatePicker newDeliveryDatePicker;
    @javafx.fxml.FXML
    private Label approvalStatusLabel;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> modificationTypeCol;
    @javafx.fxml.FXML
    private Label modivficationTypeLabel;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> buyerIdCol;
    @javafx.fxml.FXML
    private Label newQuantityLabel;
    @javafx.fxml.FXML
    private Label orderModificationLabel;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, LocalDate> newDeliveryDate;
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, LocalDate> approvalDateCol;
    @javafx.fxml.FXML
    private TableView<OrderModification> tableView;
    @javafx.fxml.FXML
    private TextField speciesNameTextField;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, String> orderIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> modivficationTypeComboBox;
    @javafx.fxml.FXML
    private TextField newQuantityTextField;
    @javafx.fxml.FXML
    private TextField approvalStatusTextField;
    @javafx.fxml.FXML
    private Label modivficationIdLabel;
    @javafx.fxml.FXML
    private TableColumn<OrderModification, Integer> newQuantityCol;
    @javafx.fxml.FXML
    private TextField modivficationIdTextField;
    @javafx.fxml.FXML
    private TextArea reasonTextArea;

    @javafx.fxml.FXML
    public void initialize() {
        approvalDateCol.setCellValueFactory(new PropertyValueFactory<>("approvalDate"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        modificationTypeCol.setCellValueFactory(new PropertyValueFactory<>("modificationType"));
        modivficationIdCol.setCellValueFactory(new PropertyValueFactory<>("modificationId"));
        newQuantityCol.setCellValueFactory(new PropertyValueFactory<>("newQuantity"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        reasonCol.setCellValueFactory(new PropertyValueFactory<>("reason"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));

        modivficationTypeComboBox.getItems().addAll("Increase Quantity", "Decrease Quantity", "Cancel Order");
        orderIdComboBox.getItems().addAll("ORD-1", "ORD-2", "ORD-3");
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitMouseClick(ActionEvent actionEvent) {
    }
}