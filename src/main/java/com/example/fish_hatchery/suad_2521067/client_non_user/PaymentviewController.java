package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class PaymentviewController
{
    @javafx.fxml.FXML
    private Label transactionIdLabel;
    @javafx.fxml.FXML
    private Label paymentLabel;
    @javafx.fxml.FXML
    private Label paymentMethodLabel;
    @javafx.fxml.FXML
    private TextField transactionIdTextField;
    @javafx.fxml.FXML
    private TextField totalBilllAmountTextField;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentMethodCol;
    @javafx.fxml.FXML
    private TextField amountPaidTextField;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> buyerIdCol;
    @javafx.fxml.FXML
    private Label amountPaidLabel;
    @javafx.fxml.FXML
    private TextField paymentIdTextFiield;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> paymentIdCol;
    @javafx.fxml.FXML
    private TableColumn<Payment, LocalDate> paymentDateCol;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private Label paymentIdLabel;
    @javafx.fxml.FXML
    private TableView<Payment> tableView;
    @javafx.fxml.FXML
    private DatePicker paymentDatePicker;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> orderIdCol;
    @javafx.fxml.FXML
    private Label totalBilllAmountLabel;
    @javafx.fxml.FXML
    private TableColumn<Payment, Float> totalBillAmountCol;
    @javafx.fxml.FXML
    private ComboBox<String> paymentMethodComboBox;
    @javafx.fxml.FXML
    private Label paymentDateLabel;
    @javafx.fxml.FXML
    private TableColumn<Payment, String > amountPaidCol;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> transactionIdCol;

    @javafx.fxml.FXML
    public void initialize() {
        amountPaidCol.setCellValueFactory(new PropertyValueFactory<>("amountPaid"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        paymentDateCol.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        paymentMethodCol.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));
        paymentIdCol.setCellValueFactory(new PropertyValueFactory<>("paymentId"));
        totalBillAmountCol.setCellValueFactory(new PropertyValueFactory<>("totalBillAmount"));
        transactionIdCol.setCellValueFactory(new PropertyValueFactory<>("trasactionId"));

        orderIdComboBox.getItems().addAll("ORD-101, ORD-102", "ORD-103");
        paymentMethodComboBox.getItems().addAll("Bkash", "Nagad", "Bank Transfer");
    }

    @javafx.fxml.FXML
    public void submitPaymentMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}