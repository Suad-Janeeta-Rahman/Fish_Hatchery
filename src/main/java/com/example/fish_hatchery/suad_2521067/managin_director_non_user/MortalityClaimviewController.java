package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;

public class MortalityClaimviewController
{
    @javafx.fxml.FXML
    private TableView<MortalityClaim> tableView;
    @javafx.fxml.FXML
    private TextField deadCountTextField;
    @javafx.fxml.FXML
    private TableColumn<MortalityClaim, Boolean> isApproveCol;
    @javafx.fxml.FXML
    private Label deadCountLabel;
    @javafx.fxml.FXML
    private ComboBox<String> orderIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> actionCombooBox;
    @javafx.fxml.FXML
    private Label actionLabel;
    @javafx.fxml.FXML
    private TableColumn<MortalityClaim, String> orderIdCol;
    @javafx.fxml.FXML
    private CheckBox isApproveCheckBox;
    @javafx.fxml.FXML
    private TableColumn<MortalityClaim, Integer> deaddCountCol;
    @javafx.fxml.FXML
    private Label orderIdLabel;
    @javafx.fxml.FXML
    private TableColumn<MortalityClaim, String> actionCol;
    @javafx.fxml.FXML
    private Label mortalityClaimLabel;

    @javafx.fxml.FXML
    public void initialize() {
        actionCol.setCellValueFactory(new PropertyValueFactory<>("action"));
        deaddCountCol.setCellValueFactory(new PropertyValueFactory<>("deadCount"));
        isApproveCol.setCellValueFactory(new PropertyValueFactory<>("isApproved"));
        orderIdCol.setCellValueFactory(new PropertyValueFactory<>("ordeId"));

        actionCombooBox.getItems().addAll("Approve Refund", "Approve Replacement", "Reject Claim");
        orderIdComboBox.getItems().addAll("ORD-101", "ORD-102", "ORD-3");
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashboardMouseCllick(ActionEvent actionEvent) {
    }
}