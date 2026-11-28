package com.example.fish_hatchery.suad_2521067.user.managingDirector;

import javafx.scene.control.*;

import java.time.LocalDate;

public class FishPricingviewController
{
    @javafx.fxml.FXML
    private Label speciesNameLabel;
    @javafx.fxml.FXML
    private TableColumn<FishPricing, String> speciesNameCol;
    @javafx.fxml.FXML
    private DatePicker datePicker;
    @javafx.fxml.FXML
    private ComboBox<FishPricing> speciesNameComboBox;
    @javafx.fxml.FXML
    private TableView<FishPricing> tableView;
    @javafx.fxml.FXML
    private TextField pricetextField;
    @javafx.fxml.FXML
    private TableColumn<FishPricing, Float> priceCol;
    @javafx.fxml.FXML
    private Label dateLabel;
    @javafx.fxml.FXML
    private Label discountLabel;
    @javafx.fxml.FXML
    private TableColumn<FishPricing, LocalDate> dateCol;
    @javafx.fxml.FXML
    private TextField discountTexField;
    @javafx.fxml.FXML
    private TableColumn<FishPricing, Float> discountCol;
    @javafx.fxml.FXML
    private Label fishPriicingLabel;
    @javafx.fxml.FXML
    private Label priceLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void addMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMouseClick(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backTodashboarMouseClick(ActionEvent actionEvent) {
    }
}