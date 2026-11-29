package com.example.fish_hatchery.suad_2521067.managin_director_non_user;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class ClientApprovalviewController
{
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> phoneCol;
    @javafx.fxml.FXML
    private TextField phoneTextField;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval,String> approvedCol;
    @javafx.fxml.FXML
    private CheckBox approvedCheckBox;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> districtCol;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private Label clientApprovedLabel;
    @javafx.fxml.FXML
    private TableView<ClientApproval> tableView;
    @javafx.fxml.FXML
    private Label phoneLabel;
    @javafx.fxml.FXML
    private TableColumn<ClientApproval, String> nameCol;
    @javafx.fxml.FXML
    private Label districtLabel;
    @javafx.fxml.FXML
    private Label nameLabel;
    @javafx.fxml.FXML
    private ComboBox<String> districtComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        districtCol.setCellValueFactory(new PropertyValueFactory<>("district"));
        approvedCol.setCellValueFactory(new PropertyValueFactory<>("approved"));

        districtComboBox.getItems().addAll("Dhaka", "Rajshahi", "Khulna");
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
        ClientApproval c=new ClientApproval(
                nameTextField.getText(),
                phoneTextField.getText(),
                districtComboBox.getValue(),
                approvedCheckBox.isSelected()
        );
        try {
            File ClientApprovalFile= new File ("ClientApproval.bin");
            FileOutputStream fis=new FileOutputStream(ClientApprovalFile);
            ObjectOutputStream oos= new ObjectOutputStream(fis);
            oos.writeObject(c);
            oos.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }


    }

    @javafx.fxml.FXML
    public void backToDashboardMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }
}