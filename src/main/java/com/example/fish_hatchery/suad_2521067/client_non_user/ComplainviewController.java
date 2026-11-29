package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class ComplainviewController
{
    @javafx.fxml.FXML
    private ComboBox<String> issueCategoryComboBox;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> speciesNameCol;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> complainIdCol;
    @javafx.fxml.FXML
    private TextField complainIDTextField;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private Label issueCategoryLabel;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> descriptionCol;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> buyerIdCol;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private Label affectedQuantityLabel;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> issueCategoryCol;
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private Label complainIDLabel;
    @javafx.fxml.FXML
    private Label complaintDateLabel;
    @javafx.fxml.FXML
    private TextArea descriptionTextArea;
    @javafx.fxml.FXML
    private TableView<Complain> tableView;
    @javafx.fxml.FXML
    private TextField affectedQuantityTextField;
    @javafx.fxml.FXML
    private TextField speciesNameTextField;
    @javafx.fxml.FXML
    private Label complainLabel;
    @javafx.fxml.FXML
    private TableColumn<Complain, String> orderIdCol;
    @javafx.fxml.FXML
    private TableColumn<Complain, Integer> affectedQuantityCol;
    @javafx.fxml.FXML
    private TableColumn<Complain, LocalDate> complaintDateCol;
    @javafx.fxml.FXML
    private DatePicker complaintDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        affectedQuantityCol.setCellValueFactory(new PropertyValueFactory<>("affectedQuantity"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        complainIdCol.setCellValueFactory(new PropertyValueFactory<>("complainId"));
        complaintDateCol.setCellValueFactory(new PropertyValueFactory<>("complaintDate"));
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        issueCategoryCol.setCellValueFactory(new PropertyValueFactory<>("issuecategory"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));

        issueCategoryComboBox.getItems().addAll("High Fingerling Mortality", "Wrong Species Delivered", "Late Delivery");
        orderIdComboBox.getItems().addAll("ORD-101","ORD-2","ORD-3");
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backTodashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitComplaintMouseClick(ActionEvent actionEvent) {
    }
}