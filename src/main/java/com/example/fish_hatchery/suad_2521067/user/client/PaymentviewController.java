package com.example.fish_hatchery.suad_2521067.user.client;

import javafx.scene.control.*;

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
    private ComboBox<Payment> orderIdComboBox;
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
    private ComboBox<Payment> paymentMethodComboBox;
    @javafx.fxml.FXML
    private Label paymentDateLabel;
    @javafx.fxml.FXML
    private TableColumn<Payment, String > amountPaidCol;
    @javafx.fxml.FXML
    private TableColumn<Payment, String> transactionIdCol;

    @javafx.fxml.FXML
    public void initialize() {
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