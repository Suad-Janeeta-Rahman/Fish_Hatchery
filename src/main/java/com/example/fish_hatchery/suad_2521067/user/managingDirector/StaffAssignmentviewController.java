package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import javafx.scene.control.*;

import java.time.LocalDate;

public class StaffAssignmentviewController
{
    @javafx.fxml.FXML
    private TableColumn<StaffAssignment, Float> salaryCol;
    @javafx.fxml.FXML
    private Label saleryLabel;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private ComboBox<StaffAssignment> roleComboBox;
    @javafx.fxml.FXML
    private DatePicker datePicker;
    @javafx.fxml.FXML
    private TableView<StaffAssignment> tableView;
    @javafx.fxml.FXML
    private Label roleLabel;
    @javafx.fxml.FXML
    private Label dateLabel;
    @javafx.fxml.FXML
    private TextField salaryTextField;
    @javafx.fxml.FXML
    private Label staffAssignmentLabel;
    @javafx.fxml.FXML
    private TableColumn<StaffAssignment, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<StaffAssignment, String > nameCol;
    @javafx.fxml.FXML
    private TableColumn<StaffAssignment, String > roleCol;
    @javafx.fxml.FXML
    private Label nameLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashBoardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}