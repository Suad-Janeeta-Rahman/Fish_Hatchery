module com.example.fish_hatchery {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.example.fish_hatchery to javafx.fxml, javafx.base;
    opens com.example.fish_hatchery.ridwan_2412433.user to javafx.fxml, javafx.base;
    opens com.example.fish_hatchery.ridwan_2412433.hatchery_manager_nonuser to javafx.fxml, javafx.base;
    opens com.example.fish_hatchery.ridwan_2412433.aquatic_pathologist_nonuser to javafx.fxml, javafx.base;

    opens com.example.fish_hatchery to javafx.fxml;
    opens com.example.fish_hatchery.sayma_2531636.user.Incubation_Technician
            to javafx.fxml, javafx.base;
    opens com.example.fish_hatchery.sayma_2531636.user.commercial_sales_manager
            to javafx.fxml, javafx.base;
    exports com.example.fish_hatchery;
    exports com.example.fish_hatchery.ridwan_2412433.user;
    exports com.example.fish_hatchery.ridwan_2412433.hatchery_manager_nonuser;
    exports com.example.fish_hatchery.ridwan_2412433.aquatic_pathologist_nonuser;
}