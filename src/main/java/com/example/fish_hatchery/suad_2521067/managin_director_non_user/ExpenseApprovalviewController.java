package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class ExpenseApprovalviewController
{
    @javafx.fxml.FXML
    private DatePicker requestDatepicker;
    @javafx.fxml.FXML
    private Label amountBdtLabel;
    @javafx.fxml.FXML
    private ComboBox<String> expenseCategoryComboBox;
    @javafx.fxml.FXML
    private TableColumn<ExpenseApproval, LocalDate> requestDateCol;
    @javafx.fxml.FXML
    private TableView<ExpenseApproval> tableView;
    @javafx.fxml.FXML
    private TableColumn<ExpenseApproval, String> expenseCategoryCol;
    @javafx.fxml.FXML
    private CheckBox isApprovedCheckBox;
    @javafx.fxml.FXML
    private Label expenseApprovalLabel;
    @javafx.fxml.FXML
    private Label expenseCategoryLabel;
    @javafx.fxml.FXML
    private Label requestDateLabel;
    @javafx.fxml.FXML
    private TextField amountBdtTextField;
    @javafx.fxml.FXML
    private TableColumn<ExpenseApproval, Boolean> isApprovedCol;
    @javafx.fxml.FXML
    private TableColumn<ExpenseApproval, Float> amountBdtCol;

    @javafx.fxml.FXML
    public void initialize() {
        amountBdtCol.setCellValueFactory(new PropertyValueFactory<>("expenseCategory"));
        expenseCategoryCol.setCellValueFactory(new PropertyValueFactory<>("amountBdt"));
        isApprovedCol.setCellValueFactory(new PropertyValueFactory<>("isApproved"));
        requestDateCol.setCellValueFactory(new PropertyValueFactory<>("requestDate"));

        expenseCategoryComboBox.getItems().addAll("Fish Feed", "Pond Equipment", "Medicine & Chemicals");
    }

    @javafx.fxml.FXML
    public void addExpenseMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backToDashbordMouseClick(ActionEvent actionEvent) {
    }
}