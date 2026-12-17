module Final_Fall2026_RobertMorada {
    requires javafx.controls;
    requires java.sql;

    exports rm.vehicleservice;

    opens rm.vehicleservice.model to javafx.base;
}