package com.example.fish_hatchery.ridwan_2412433.hatchery_manager_nonuser;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ProductionStatisticsController
{
    @javafx.fxml.FXML
    private TextField totalHarvestedTextField;
    @javafx.fxml.FXML
    private TextField totalMortalityTextField;
    @javafx.fxml.FXML
    private DatePicker productionDatePicker;
    @javafx.fxml.FXML
    private TableView<ProductionStatistics> productionTableView;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Double> mortRateCol;
    @javafx.fxml.FXML
    private ComboBox<String> filterPeriodComboBox;
    @javafx.fxml.FXML
    private TextField productionIdTextField;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Integer> productionIdCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Double> prodRateCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Integer> producedCol;
    @javafx.fxml.FXML
    private ComboBox<String> productionPeriodComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> fishSpeciesComboBox;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, String> periodCol;
    @javafx.fxml.FXML
    private TextField totalProducedTextField;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, String> speciesCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Integer> harvestedCol;
    @javafx.fxml.FXML
    private TableColumn<ProductionStatistics, Integer> mortalityCol;

    private ArrayList<ProductionStatistics> statsList;

    @javafx.fxml.FXML
    public void initialize() {
        statsList = new ArrayList<>();

        productionIdCol.setCellValueFactory(new PropertyValueFactory<>("productionId"));
        speciesCol.setCellValueFactory(new PropertyValueFactory<>("fishSpecies"));
        producedCol.setCellValueFactory(new PropertyValueFactory<>("totalProduced"));
        harvestedCol.setCellValueFactory(new PropertyValueFactory<>("totalHarvested"));
        mortalityCol.setCellValueFactory(new PropertyValueFactory<>("totalMortality"));
        prodRateCol.setCellValueFactory(new PropertyValueFactory<>("productionRate"));
        mortRateCol.setCellValueFactory(new PropertyValueFactory<>("mortalityRate"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("productionDate"));
        periodCol.setCellValueFactory(new PropertyValueFactory<>("productionPeriod"));

        fishSpeciesComboBox.getItems().addAll("Rui", "Katla", "Tilapia", "Pangash", "Pabda");
        productionPeriodComboBox.getItems().addAll("Weekly", "Monthly", "Quarterly", "Yearly");
        filterPeriodComboBox.getItems().addAll("All", "Weekly", "Monthly", "Quarterly", "Yearly");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/com/example/fish_hatchery/ridwan_2412433/hatchery_manager/farmDashboard.fxml"));
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @javafx.fxml.FXML
    public void refreshButtonOA(ActionEvent actionEvent) {
        filterPeriodComboBox.setValue(null);
        productionTableView.getItems().clear();
        productionTableView.getItems().addAll(statsList);
    }

    @javafx.fxml.FXML
    public void saveStatsButtonOA(ActionEvent actionEvent) {
        if (productionIdTextField.getText().isEmpty() || fishSpeciesComboBox.getValue() == null ||
                totalProducedTextField.getText().isEmpty() || totalHarvestedTextField.getText().isEmpty() ||
                totalMortalityTextField.getText().isEmpty() || productionDatePicker.getValue() == null ||
                productionPeriodComboBox.getValue() == null) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Please fill in all fields.");
            return;
        }

        int id = Integer.parseInt(productionIdTextField.getText());
        String species = fishSpeciesComboBox.getValue();
        int produced = Integer.parseInt(totalProducedTextField.getText());
        int harvested = Integer.parseInt(totalHarvestedTextField.getText());
        int mortality = Integer.parseInt(totalMortalityTextField.getText());
        LocalDate date = productionDatePicker.getValue();
        String period = productionPeriodComboBox.getValue();

        if (produced <= 0 || harvested < 0 || mortality < 0) {
            showAlert(Alert.AlertType.ERROR, "Validation Error", "Produced must be greater than 0 and values cannot be negative.");
            return;
        }

        double prodRate = ((double) harvested / produced) * 100.0;
        double mortRate = ((double) mortality / produced) * 100.0;

        ProductionStatistics newStat = new ProductionStatistics(id, species, produced, harvested, mortality, prodRate, mortRate, date, period);
        statsList.add(newStat);
        productionTableView.getItems().add(newStat);

        productionIdTextField.clear();
        fishSpeciesComboBox.setValue(null);
        totalProducedTextField.clear();
        totalHarvestedTextField.clear();
        totalMortalityTextField.clear();
        productionDatePicker.setValue(null);
        productionPeriodComboBox.setValue(null);

        showAlert(Alert.AlertType.INFORMATION, "Saved", "Production statistics saved!");
    }

    @javafx.fxml.FXML
    public void filterButtonOA(ActionEvent actionEvent) {
        String selectedPeriod = filterPeriodComboBox.getValue();

        productionTableView.getItems().clear();
        for (ProductionStatistics item : statsList) {
            if (selectedPeriod == null || selectedPeriod.equals("All") || item.getProductionPeriod().equals(selectedPeriod)) {
                productionTableView.getItems().add(item);
            }
        }
    }
}