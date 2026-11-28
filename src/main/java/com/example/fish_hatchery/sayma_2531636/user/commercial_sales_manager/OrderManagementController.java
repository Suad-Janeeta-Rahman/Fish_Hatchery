package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class OrderManagementController
{
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> orderIdTableColumn;
    @javafx.fxml.FXML
    private TextField orderIdTextField;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> statusTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder,Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private Label editOrderForm;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> customerTableColumn;
    @javafx.fxml.FXML
    private Label orderManagementLabel;
    @javafx.fxml.FXML
    private DatePicker orderDateDatePicker;
    @javafx.fxml.FXML
    private TableView<CustomerOrder> tableViewId;
    @javafx.fxml.FXML
    private TextField quantityTextField;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> productTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, LocalDate> orderDateTableColumn;

    @javafx.fxml.FXML
    public void initialize() {
        orderDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        customerTableColumn.setCellValueFactory(new PropertyValueFactory<>("customer"));
        productTableColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        orderDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void viewOrderButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        orderIdTextField.clear();
        quantityTextField.clear();

        orderDateDatePicker.setValue(null);

        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void updateOrderButtonOA(ActionEvent actionEvent) {
    }
}