package com.example.fish_hatchery.suad_2521067.client_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class TrackShipmentviewController
{
    @javafx.fxml.FXML
    private DatePicker arrivalDatePicker;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> speciesNameCol;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> currentLocationCol;
    @javafx.fxml.FXML
    private Label shipmentIdLabel;
    @javafx.fxml.FXML
    private Label buyerIdLabel;
    @javafx.fxml.FXML
    private TextField currentLocationTextField;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment,String> buyerIdCol;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TextField vehicleNumberTextField;
    @javafx.fxml.FXML
    private Label currentLocationLabel;
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private TextField buyerIdTextField;
    @javafx.fxml.FXML
    private Label arrivalDateLabel;
    @javafx.fxml.FXML
    private TextField shipmentIdTextField;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, LocalDate> arrivalDateCol;
    @javafx.fxml.FXML
    private TableView<TrackShipment> tableView;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> shipmentIdCol;
    @javafx.fxml.FXML
    private Label vehicleNumberLabel;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> orderIdCol;
    @javafx.fxml.FXML
    private Label trackShipmentLabel;
    @javafx.fxml.FXML
    private TextField drivePathTextField;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> drivePathCol;
    @javafx.fxml.FXML
    private Label drivePathLabel;
    @javafx.fxml.FXML
    private TableColumn<TrackShipment, String> vehicleNumberCol;

    @javafx.fxml.FXML
    public void initialize() {
        arrivalDateCol.setCellValueFactory(new PropertyValueFactory<>("arrivalDate"));
        buyerIdCol.setCellValueFactory(new PropertyValueFactory<>("buyerId"));
        currentLocationCol.setCellValueFactory(new PropertyValueFactory<>("currentLocation"));
        drivePathCol.setCellValueFactory(new PropertyValueFactory<>("drivePath"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        shipmentIdCol.setCellValueFactory(new PropertyValueFactory<>("shipmentId"));
        speciesNameCol.setCellValueFactory(new PropertyValueFactory<>("speciesName"));
        vehicleNumberCol.setCellValueFactory(new PropertyValueFactory<>("vehicleNumber"));

        orderIdComboBox.getItems().addAll("ORD-101", "ORD-102", "ORD-103");
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void searchMousseClick(ActionEvent actionEvent) {
    }
}