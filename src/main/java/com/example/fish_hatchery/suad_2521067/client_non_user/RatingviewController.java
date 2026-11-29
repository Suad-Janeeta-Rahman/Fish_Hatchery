package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class RatingviewController
{
    @javafx.fxml.FXML
    private Label ratingLabel;
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private TableColumn<Rating, String> speciedNameCol;
    @javafx.fxml.FXML
    private TableColumn<Rating, String > starRatingCol;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private TableColumn<Rating, String> ratingIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> starRatingComboBox;
    @javafx.fxml.FXML
    private Label ratingIIdLabel;
    @javafx.fxml.FXML
    private Label buyerIdlabel;
    @javafx.fxml.FXML
    private TableView<Rating> tableView;
    @javafx.fxml.FXML
    private TextField speciesNameTextField;
    @javafx.fxml.FXML
    private DatePicker ratingDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<Rating, String> orderIdCol;
    @javafx.fxml.FXML
    private Label starRatinglabel;
    @javafx.fxml.FXML
    private TableColumn<Rating, String> buyerIdCol;
    @javafx.fxml.FXML
    private ComboBox<String> survivalQualityComboBox;
    @javafx.fxml.FXML
    private TextField ratingIIdTextField;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableColumn<Rating, Integer> survivalQualityCol;
    @javafx.fxml.FXML
    private Label survivalQualityLabel;
    @javafx.fxml.FXML
    private TableColumn<Rating, LocalDate> ratingDateCol;
    @javafx.fxml.FXML
    private Label ratingDateLabel;

    @javafx.fxml.FXML
    public void initialize() {
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        ratingDateCol.setCellValueFactory(new PropertyValueFactory<>("ratingDate"));
        ratingIdCol.setCellValueFactory(new PropertyValueFactory<>("ratingId"));
        speciedNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));
        starRatingCol.setCellValueFactory(new PropertyValueFactory<>("starRating"));
        survivalQualityCol.setCellValueFactory(new PropertyValueFactory<>("survivalQuality"));

        orderIdComboBox.getItems().addAll("ORD-101", "ORD-102", "ORD-103");
        starRatingComboBox.getItems().addAll("5 - Good", "4 - Average", "3 - Poor");
        survivalQualityComboBox.getItems().addAll("High", "Moderate", "Low");
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitRatingMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}