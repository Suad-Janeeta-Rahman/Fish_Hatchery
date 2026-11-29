
package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class BudgetSpendingController {

    @FXML
    private TextField budgetIdTextField;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private TextField budgetAmountTextField;

    @FXML
    private TextField amountSpentTextField;

    @FXML
    private ComboBox<String> monthComboBox;

    @FXML
    private TextField searchTextField;

    @FXML
    private ComboBox<String> filterCategoryComboBox;

    @FXML
    private ComboBox<String> filterMonthComboBox;

    @FXML
    private TableView<BudgetSpending> budgetTableView;

    @FXML
    private TableColumn<BudgetSpending, String> budgetIdColumn;

    @FXML
    private TableColumn<BudgetSpending, String> categoryColumn;

    @FXML
    private TableColumn<BudgetSpending, Double> budgetAmountColumn;

    @FXML
    private TableColumn<BudgetSpending, Double> amountSpentColumn;

    @FXML
    private TableColumn<BudgetSpending, String> monthColumn;

    @FXML
    private TableColumn<BudgetSpending, Double> remainingBudgetColumn;

    private ObservableList<BudgetSpending> budgetList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        ObservableList<String> categories =
                FXCollections.observableArrayList(
                        "Feed Purchase",
                        "Electricity",
                        "Water Supply",
                        "Equipment",
                        "Maintenance",
                        "Transportation",
                        "Other"
                );

        ObservableList<String> months =
                FXCollections.observableArrayList(
                        "January", "February", "March",
                        "April", "May", "June",
                        "July", "August", "September",
                        "October", "November", "December"
                );

        categoryComboBox.setItems(categories);
        filterCategoryComboBox.setItems(categories);
        monthComboBox.setItems(months);
        filterMonthComboBox.setItems(months);

        budgetIdColumn.setCellValueFactory(
                new PropertyValueFactory<>("budgetId"));

        categoryColumn.setCellValueFactory(
                new PropertyValueFactory<>("category"));

        budgetAmountColumn.setCellValueFactory(
                new PropertyValueFactory<>("budgetAmount"));

        amountSpentColumn.setCellValueFactory(
                new PropertyValueFactory<>("amountSpent"));

        monthColumn.setCellValueFactory(
                new PropertyValueFactory<>("month"));

        remainingBudgetColumn.setCellValueFactory(
                new PropertyValueFactory<>("remainingBudget"));

        budgetTableView.setItems(budgetList);
    }

    @FXML
    private void handleAddBudget(ActionEvent event) {

        String budgetId = budgetIdTextField.getText();
        String category = categoryComboBox.getValue();
        String budgetText = budgetAmountTextField.getText();
        String spentText = amountSpentTextField.getText();
        String month = monthComboBox.getValue();

        if (budgetId.isEmpty() || category == null
                || budgetText.isEmpty() || spentText.isEmpty()
                || month == null) {

            showAlert("Validation Error",
                    "Please fill in all required fields.");
            return;
        }

        try {

            double budgetAmount = Double.parseDouble(budgetText);
            double amountSpent = Double.parseDouble(spentText);

            if (budgetAmount < 0 || amountSpent < 0) {

                showAlert("Invalid Amount",
                        "Budget and spending cannot be negative.");
                return;
            }

            BudgetSpending budget = new BudgetSpending(
                    budgetId,
                    category,
                    budgetAmount,
                    amountSpent,
                    month
            );

            budgetList.add(budget);

            budgetTableView.refresh();

            showAlert("Success",
                    "Budget record added successfully.");

            handleClear(null);

        } catch (NumberFormatException e) {

            showAlert("Invalid Input",
                    "Please enter valid numeric amounts.");
        }
    }

    @FXML
    private void handleSearch(ActionEvent event) {

        String search = searchTextField.getText().toLowerCase();

        ObservableList<BudgetSpending> resultList =
                FXCollections.observableArrayList();

        for (BudgetSpending budget : budgetList) {

            if (budget.getBudgetId().toLowerCase().contains(search)
                    || budget.getCategory().toLowerCase()
                    .contains(search)
                    || budget.getMonth().toLowerCase()
                    .contains(search)) {

                resultList.add(budget);
            }
        }

        budgetTableView.setItems(resultList);
    }

    @FXML
    private void handleReset(ActionEvent event) {

        searchTextField.clear();
        filterCategoryComboBox.setValue(null);
        filterMonthComboBox.setValue(null);

        budgetTableView.setItems(budgetList);
    }

    @FXML
    private void handleClear(ActionEvent event) {

        budgetIdTextField.clear();
        categoryComboBox.setValue(null);
        budgetAmountTextField.clear();
        amountSpentTextField.clear();
        monthComboBox.setValue(null);
    }

    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
