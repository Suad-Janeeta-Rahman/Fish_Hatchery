package com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;

public class RecordDOController
{
    @javafx.fxml.FXML
    private TableColumn<DOReading, String> statusTableColumn;
    @javafx.fxml.FXML
    private DatePicker readingDateDatePicker;
    @javafx.fxml.FXML
    private TableColumn<DOReading, Double> doValueTableColumn;
    @javafx.fxml.FXML
    private TableColumn<DOReading, String> jarIdTableColumn;
    @javafx.fxml.FXML
    private Label recordDissolvedOxygenLabel;
    @javafx.fxml.FXML
    private ComboBox<String> jarIdComboBox;
    @javafx.fxml.FXML
    private Label doStatusLabel;
    @javafx.fxml.FXML
    private TableColumn<DOReading, LocalDate> readingdateTableColumn;
    @javafx.fxml.FXML
    private TableView<DOReading> tableViewId;
    @javafx.fxml.FXML
    private TextField doValueTextField;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;

    private ArrayList<DOReading> doReadingList = new ArrayList<>() ;


    @javafx.fxml.FXML
    public void initialize() {
        readingDateDatePicker.setValue(LocalDate.now());
        jarIdComboBox.getItems().addAll("JAR-01", "JAR-02", "JAR-03", "JAR-04") ;
        statusComboBox.getItems().addAll("Normal", "Low", "High");

        jarIdTableColumn.setCellValueFactory(new PropertyValueFactory<>("jarId"));
        doValueTableColumn.setCellValueFactory(new PropertyValueFactory<>("doValue"));
        readingdateTableColumn.setCellValueFactory(new PropertyValueFactory<>("readingDate"));
        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
        doValueTextField.clear();;

        jarIdComboBox.setValue(null);

        readingDateDatePicker.setValue(null);

        doStatusLabel.setText("");
    }

    @javafx.fxml.FXML
    public void saveButtonOA(ActionEvent actionEvent) {
        System.out.println("Save Button Clicked");

        DOReading doReading = new DOReading(
                jarIdComboBox.getValue(),
                Double.parseDouble(doValueTextField.getText()),
                readingDateDatePicker.getValue(),
                statusComboBox.getValue()
        ) ;

        tableViewId.getItems().add(doReading) ;

        doReadingList.add(doReading) ;

        doStatusLabel.setText("DO record saved successfully!");
    }
}