module com.example.fish_hatchery {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.fish_hatchery to javafx.fxml;
    opens com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician
            to javafx.fxml, javafx.base;
    opens com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager
            to javafx.fxml, javafx.base;
    exports com.example.fish_hatchery;
    opens com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician to javafx.base, javafx.fxml;
    opens com.example.fish_hatchery.sayma_2531636.nonuser to javafx.base, javafx.fxml;
}