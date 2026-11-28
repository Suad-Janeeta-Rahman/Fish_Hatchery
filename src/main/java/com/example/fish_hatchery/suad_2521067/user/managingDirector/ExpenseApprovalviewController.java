package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import javafx.scene.control.*;

import java.time.LocalDate;

public class ExpenseApprovalviewController
{
    @javafx.fxml.FXML
    private DatePicker requestDatepicker;
    @javafx.fxml.FXML
    private Label amountBdtLabel;
    @javafx.fxml.FXML
    private ComboBox<ExpenseApproval> expenseCategoryComboBox;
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