package com.safenest.controller.dashboard;

import com.safenest.model.Alert;
import com.safenest.model.Device;
import com.safenest.model.EventLog;
import com.safenest.service.MockDataService;
import com.safenest.model.Schedule;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Controller backing the dashboard tiles, tables, and quick actions.
 */
public class DashboardController implements Initializable {

    @FXML
    private Label systemStatusLabel;
    @FXML
    private Label deviceCountLabel;
    @FXML
    private Label activeAlertsLabel;
    @FXML
    private Label nextScheduleLabel;
    @FXML
    private TableView<Device> liveDevicesTable;
    @FXML
    private TableColumn<Device, String> deviceNameColumn;
    @FXML
    private TableColumn<Device, String> deviceZoneColumn;
    @FXML
    private TableColumn<Device, String> deviceStatusColumn;
    @FXML
    private TableView<Alert> recentAlertsTable;
    @FXML
    private TableColumn<Alert, String> alertMessageColumn;
    @FXML
    private TableColumn<Alert, Alert.Severity> alertSeverityColumn;
    @FXML
    private TableColumn<Alert, String> alertTimeColumn;
    @FXML
    private Button armToggleButton;
    @FXML
    private Label armStateHint;
    @FXML
    private ListView<String> eventSnapshotList;

    private boolean armed = true;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureTables();
        loadData();
    }

    private void configureTables() {
        deviceNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        deviceZoneColumn.setCellValueFactory(new PropertyValueFactory<>("zone"));
        deviceStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        alertMessageColumn.setCellValueFactory(new PropertyValueFactory<>("message"));
        alertSeverityColumn.setCellValueFactory(new PropertyValueFactory<>("severity"));
        alertTimeColumn.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        timeFormatter.format(cellData.getValue().timestampProperty().get())));
    }

    private void loadData() {
        ObservableList<Device> devices = MockDataService.getDevices();
        ObservableList<Alert> alerts = MockDataService.getActiveAlerts();
        ObservableList<EventLog> logs = MockDataService.getEventLogs();
        ObservableList<Schedule> schedules = MockDataService.getSchedules();

        liveDevicesTable.setItems(devices);
        recentAlertsTable.setItems(alerts);
        eventSnapshotList.getItems().setAll(
                logs.stream()
                        .limit(5)
                        .map(log -> timeFormatter.format(log.timestampProperty().get()) + " · " + log.eventProperty().get())
                        .toList()
        );

        long onlineDevices = devices.stream()
                .filter(device -> "Online".equalsIgnoreCase(device.statusProperty().get()))
                .count();

        systemStatusLabel.setText(armed ? "Armed · Home" : "Disarmed");
        deviceCountLabel.setText(onlineDevices + "/" + devices.size());
        activeAlertsLabel.setText(String.valueOf(alerts.size()));
        if (!schedules.isEmpty()) {
            nextScheduleLabel.setText(schedules.get(0).nameProperty().get());
        } else {
            nextScheduleLabel.setText("Not scheduled");
        }
    }

    @FXML
    private void toggleArmState() {
        armed = !armed;
        systemStatusLabel.setText(armed ? "Armed · Home" : "Disarmed");
        armToggleButton.setText(armed ? "Disarm System" : "Arm System");
        armStateHint.setText(armed ? "System currently armed (Home)" : "System currently disarmed");
    }

    @FXML
    private void openAlerts() {
        System.out.println("Navigate to Alerts screen via sidebar (handled in main layout).");
    }
}

