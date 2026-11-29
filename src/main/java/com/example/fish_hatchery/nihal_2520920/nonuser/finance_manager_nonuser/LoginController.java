package com.example.fish_hatchery.nihal_2520920.finance_manager_nonuser;

import  javafx.fxml.FXML;
import  javafx.fxml.FXMLLoader;
import  javafx.scene.Scene;
import  javafx.scene.control.Alert;
import  javafx.scene.control.PasswordField;
import  javafx.scene.control.TextField;
import  javafx.stage.Stage;

import  java.io.File;
import  java.io.FileInputStream;
import  java.io.FileOutputStream;
import  java.io.ObjectInputStream;
import  java.io.ObjectOutputStream;
import java.io.EOFException;
import  java.io.IOException;

public class LoginController{
    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField passwordField;

    private File loginFile = new File("login.dat");

    @FXML
    public void initialize() {
        if (loginFile.exists()) {
            return;
        }

        try {
            ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(loginFile));

            Login financeManager = new Login("finance", "finance123");

            Login feedInventoryController = new Login("feed", "feed123");

            output.writeObject(financeManager);
            output.writeObject(feedInventoryController);

            output.close();

        } catch (IOException e) {
            showAlert("File Error", "Could not create login file.");
            e.printStackTrace();
        }
    }

    @FXML
    private void handleLogin() {
        String username = usernameTextField.getText();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showAlert("Login Error", "Please enter username and password.");
            return;
        }

        try {
            ObjectInputStream input = new ObjectInputStream(new FileInputStream(loginFile));


            boolean loginSuccessful = false;
            String dashboardPath = "";
            String dashboardTitle = "";

            while (true) {

                try {
                    Login login = (Login) input.readObject();

                    if (username.equals(login.getUsername()) &&
                            password.equals(login.getPassword())) {

                        loginSuccessful = true;

                        if (username.equals("finance")) {

                            dashboardPath = "/com/example/fish_hatchery/nihal_2520920/finance_manager/finance_manager_dashboard.view.fxml";
                            dashboardTitle = "Finance Manager Dashboard";


                        } else if (username.equals("feed")) {

                            dashboardPath = "com.example.fish_hatchery.nihal_2520920.feed_inventory_controller";
                            dashboardTitle = "Feed Inventory Controller Dashboard";

                        }
                        break;
                    }


                } catch (EOFException e) {                    break;
                }
            }

            input.close();

            if (loginSuccessful) {
                openDashboard(dashboardPath, dashboardTitle);

            } else {
                showAlert("Login Failed", "Invalid username or password.");
            }

            } catch (IOException | ClassNotFoundException e) {

                showAlert("File Error", "Could not read login information.");
                e.printStackTrace();



            }
         }

         private  void openDashboard(String filePath, String title) {

            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource(filePath));

                Scene scene = new Scene(loader.load());
                Stage stage = (Stage) usernameTextField.getScene().getWindow();

                stage.setScene(scene);
                stage.setTitle(title);
                stage.show();


            }catch (IOException | NullPointerException e) {

                showAlert("Error", "Dashboard FXML file could not be loaded.");

                e.printStackTrace();
            }
         }
         @FXML
         private void handleClear() {
            usernameTextField.clear();
            passwordField.clear();
         }
         private void showAlert(String title, String message) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();



    }


}
