package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import javafx.scene.control.*;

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
    private ComboBox<MortalityClaim> orderIdComboBox;
    @javafx.fxml.FXML
    private ComboBox<MortalityClaim> actionCombooBox;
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