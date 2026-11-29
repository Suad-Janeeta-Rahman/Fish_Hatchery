package com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;



public class IncubationDashBoardController
{
    @FXML
    private Button eggBatchRegistrationButtonOA;
    private void changeScene(String IncubationDashBoard) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(IncubationDashBoard));

            Stage stage = (Stage) eggBatchRegistrationButtonOA.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @javafx.fxml.FXML
    private Label incubationTechnicianDashboardLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void DailyEggMortalityButtonOA(ActionEvent actionEvent) {
        changeScene("EggBatchRegistration.fxml");
    }

    @javafx.fxml.FXML
    public void dailyOrWeeklyReportGenerationButtonOA(ActionEvent actionEvent) {
        changeScene("ReportGeneration.fxml");
    }

    @javafx.fxml.FXML
    public void hatchedLarvaeTransfer(ActionEvent actionEvent) {
        changeScene("LarvaeTransfer.fxml");
    }

    @javafx.fxml.FXML
    public void dissolvedOxygenLevelCheckButtonOA(ActionEvent actionEvent) {
        changeScene("RecordDO.fxml");
    }

    @javafx.fxml.FXML
    public void eggBatchRegistrationButtonOA(ActionEvent actionEvent) {
        changeScene("EggBatchRegistration.fxml");
    }

    @javafx.fxml.FXML
    public void hatchSuccessRationCalculation(ActionEvent actionEvent) {
        changeScene("HatchSuccessCalculation.fxml");
    }

    @javafx.fxml.FXML
    public void temperatureMonitoringButtonOA(ActionEvent actionEvent) {
        changeScene("RecordTemperature.fxml");
    }

}