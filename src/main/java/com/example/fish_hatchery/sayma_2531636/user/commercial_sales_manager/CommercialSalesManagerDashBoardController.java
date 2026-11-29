package com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class CommercialSalesManagerDashBoardController {

    @FXML
    private Button customerRegistrationButton;

    @FXML
    private Button availableFishStockCheckButton;

    @FXML
    private Button customerOrderRegistrationButton;

    @FXML
    private Button orderAvailabilityVerificationButton;

    @FXML
    private Button fishOrderManagementButton;

    @FXML
    private Button orderStatusTrackingButton;

    @FXML
    private Button customerSalesRecordManagementButton;

    @FXML
    private Button salesReportGenerationButton;

    @FXML
    private void customerRegistrationButtonOA(ActionEvent event) {
        switchScene(event, "CustomerRegistration.fxml");
    }

    @FXML
    private void availableFishStockCheckButtonOA(ActionEvent event) {
        switchScene(event, "CheckStock.fxml");
    }

    @FXML
    private void customerOrderRegistrationButtonOA(ActionEvent event) {
        switchScene(event, "OrderRegistration.fxml");
    }

    @FXML
    private void orderAvailabilityVerificationButtonOA(ActionEvent event) {
        switchScene(event, "OrderAvailability.fxml");
    }

    @FXML
    private void fishOrderManagementButtonOA(ActionEvent event) {
        switchScene(event, "OrderManagement.fxml");
    }

    @FXML
    private void orderStatusTrackingButtonOA(ActionEvent event) {
        switchScene(event, "OrderStatusTracking.fxml");
    }

    @FXML
    private void customerSalesRecordManagementButtonOA(ActionEvent event) {
        switchScene(event, "CustomerOrderHistory.fxml");
    }

    @FXML
    private void salesReportGenerationButtonOA(ActionEvent event) {
        switchScene(event, "SalesReport.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlFileName) {
        try {
            URL fxmlLocation = getClass().getResource(fxmlFileName);
            if (fxmlLocation == null) {
                System.err.println("FXML file not found: " + fxmlFileName);
                return;
            }
            Parent root = FXMLLoader.load(fxmlLocation);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}