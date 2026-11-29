package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class OrderStatusTrackingController
{
    @javafx.fxml.FXML
    private Label orderStatusTrackingLabel;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> orderIdTableColumn;
    @javafx.fxml.FXML
    private ComboBox<String> newStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, Integer> quantityTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> productTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> customerTableColumn;
    @javafx.fxml.FXML
    private TableColumn<CustomerOrder, String> currentStatusTableColumn;
    @javafx.fxml.FXML
    private TableView<CustomerOrder> tableViewId;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private TextField currentStatusTextField;

    @javafx.fxml.FXML
    public void initialize() {
        orderIdComboBox.getItems().addAll("ORD-001", "ORD-002", "ORD-003", "ORD-004");
        newStatusComboBox.getItems().addAll("ORD-001", "ORD-002", "ORD-003") ;

        orderIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        customerTableColumn.setCellValueFactory(new PropertyValueFactory<>("customer"));
        productTableColumn.setCellValueFactory(new PropertyValueFactory<>("product"));
        quantityTableColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        currentStatusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        orderIdComboBox.setValue(null);
        newStatusComboBox.setValue(null);

        currentStatusTextField.clear();

        messageLabel.setText("");
    }

    @javafx.fxml.FXML
    public void updateStatusButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void trackOrdersButtonOA(ActionEvent actionEvent) {
    }
}