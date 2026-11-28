package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import com.sun.org.apache.xpath.internal.operations.Or;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class OrderApprovalviewController
{
    @javafx.fxml.FXML
    private TableColumn<OrderApproval, String> buyerIdCol;
    @javafx.fxml.FXML
    private Label amountLabel;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private TableColumn<OrderApproval, Boolean> amountCol;
    @javafx.fxml.FXML
    private TableColumn<OrderApproval, Boolean> approvedCol;
    @javafx.fxml.FXML
    private CheckBox approvedCheckBox;
    @javafx.fxml.FXML
    private TextField amountTextField;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableView<OrderApproval> tableView;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<OrderApproval, String> orderIdCol;

    @javafx.fxml.FXML
    public void initialize() {
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        approvedCol.setCellValueFactory(new PropertyValueFactory<>("approved"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));

        orderIdComboBox.getItems().addAll("Rui", "hilsha", "Carp");
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backTodashBoardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}