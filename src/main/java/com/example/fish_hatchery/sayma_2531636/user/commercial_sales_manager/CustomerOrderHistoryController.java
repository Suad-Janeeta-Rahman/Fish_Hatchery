package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CustomerOrderHistoryController
{
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> statusTableColumn;
    @javafx.fxml.FXML
    private Label customerOrderHistoryLabel;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> orderIdTableColumn;
    @javafx.fxml.FXML
    private TextField remarksTextField;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> remarksTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> productTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, LocalDate> orderDateTableColumn;
    @javafx.fxml.FXML
    private TableView<CustomerOrder> tableViewId;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private ComboBox<String> customerIdComboBox;
    @javafx.fxml.FXML
    private TextField orderIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
        customerIdComboBox.getItems().addAll("C001","C002", "C003", "C004") ;

        orderDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        productTableColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        orderDateTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        remarksTableColumn.setCellValueFactory(new PropertyValueFactory<>("remarks"));
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        customerIdComboBox.setValue(null);

        orderIdTextField.clear() ;
        remarksTextField.clear() ;

        messageLabel.setText("");

    }

    @javafx.fxml.FXML
    public void updateRemarksButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewOrderHistoryButtonOA(ActionEvent actionEvent) {
    }
}