module com.safenest {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.safenest.app;
    exports com.safenest.controller.common;
    exports com.safenest.controller.dashboard;
    exports com.safenest.controller.devices;
    exports com.safenest.controller.alerts;
    exports com.safenest.controller.schedules;
    exports com.safenest.controller.history;
    exports com.safenest.controller.admin;
    exports com.safenest.controller.login;

    opens com.safenest.app to javafx.fxml;
    opens com.safenest.controller.common to javafx.fxml;
    opens com.safenest.controller.dashboard to javafx.fxml;
    opens com.safenest.controller.devices to javafx.fxml;
    opens com.safenest.controller.alerts to javafx.fxml;
    opens com.safenest.controller.schedules to javafx.fxml;
    opens com.safenest.controller.history to javafx.fxml;
    opens com.safenest.controller.admin to javafx.fxml;
    opens com.safenest.controller.login to javafx.fxml;
    opens com.safenest.model to javafx.base;
}

