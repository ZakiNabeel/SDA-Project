package com.safenest.app;

/**
 * Centralized registry of FXML views for navigation.
 */
public enum View {
    DASHBOARD("Dashboard", "/com/safenest/view/DashboardView.fxml"),
    DEVICES("Devices", "/com/safenest/view/DevicesView.fxml"),
    ALERTS("Alerts", "/com/safenest/view/AlertsView.fxml"),
    SCHEDULES("Schedules", "/com/safenest/view/SchedulesView.fxml"),
    HISTORY("History", "/com/safenest/view/HistoryView.fxml"),
    ADMIN("Admin", "/com/safenest/view/AdminView.fxml");

    private final String title;
    private final String fxmlPath;

    View(String title, String fxmlPath) {
        this.title = title;
        this.fxmlPath = fxmlPath;
    }

    public String getTitle() {
        return title;
    }

    public String getFxmlPath() {
        return fxmlPath;
    }
}

