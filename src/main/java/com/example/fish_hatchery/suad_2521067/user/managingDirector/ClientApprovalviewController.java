package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class ClientApprovalviewController
{
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> phoneCol;
    @javafx.fxml.FXML
    private TextField phoneTextField;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval,String> approvedCol;
    @javafx.fxml.FXML
    private CheckBox approvedCheckBox;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> districtCol;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private Label clientApprovedLabel;
    @javafx.fxml.FXML
    private TableView<ClientApproval> tableView;
    @javafx.fxml.FXML
    private Label phoneLabel;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> nameCol;
    @javafx.fxml.FXML
    private Label districtLabel;
    @javafx.fxml.FXML
    private Label nameLabel;
    @javafx.fxml.FXML
    private ComboBox<String> districtComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        districtCol.setCellValueFactory(new PropertyValueFactory<>("district"));
        approvedCol.setCellValueFactory(new PropertyValueFactory<>("approved"));

        districtComboBox.getItems().addAll("Dhaka", "Rajshahi", "Khulna");
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}