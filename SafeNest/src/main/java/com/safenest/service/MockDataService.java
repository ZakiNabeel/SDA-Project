package com.safenest.service;

import com.safenest.model.Alert;
import com.safenest.model.AlertRule;
import com.safenest.model.Device;
import com.safenest.model.EventLog;
import com.safenest.model.Schedule;
import com.safenest.model.NotificationChannel;
import com.safenest.model.UserAccount;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDateTime;

/**
 * Provides placeholder observable lists so we can populate JavaFX tables without a backend.
 */
public final class MockDataService {

    private MockDataService() {
    }

    public static ObservableList<Device> getDevices() {
        return FXCollections.observableArrayList(
                new Device("Front Door Sensor", "Contact", "Entryway", "Online", LocalDateTime.now().minusMinutes(2)),
                new Device("Garage Motion", "Motion", "Garage", "Online", LocalDateTime.now().minusMinutes(5)),
                new Device("Backyard Camera", "Camera", "Exterior", "Offline", LocalDateTime.now().minusHours(1)),
                new Device("Glass Break Sensor", "Acoustic", "Living Room", "Online", LocalDateTime.now().minusMinutes(12))
        );
    }

    public static ObservableList<Alert> getActiveAlerts() {
        return FXCollections.observableArrayList(
                new Alert("Motion detected in garage", "Garage Motion",
                        Alert.Severity.WARNING, LocalDateTime.now().minusMinutes(1), "Unacknowledged"),
                new Alert("Backyard camera offline", "Backyard Camera",
                        Alert.Severity.CRITICAL, LocalDateTime.now().minusMinutes(10), "Escalated")
        );
    }

    public static ObservableList<Schedule> getSchedules() {
        return FXCollections.observableArrayList(
                new Schedule("Weekday Nights", "22:00", "06:00", "Mon-Fri", true),
                new Schedule("Weekend Trip", "00:00", "23:59", "Sat-Sun", false)
        );
    }

    public static ObservableList<EventLog> getEventLogs() {
        return FXCollections.observableArrayList(
                new EventLog(LocalDateTime.now().minusMinutes(1), "Alert",
                        "Alert acknowledged", "Garage Motion", "Jordan Wells", "Info"),
                new EventLog(LocalDateTime.now().minusMinutes(10), "Device",
                        "Device offline", "Backyard Camera", "System", "Critical"),
                new EventLog(LocalDateTime.now().minusMinutes(30), "System",
                        "System armed (Away)", "—", "Jordan Wells", "Info"),
                new EventLog(LocalDateTime.now().minusHours(2), "Device",
                        "Door opened", "Front Door Sensor", "Family", "Warning")
        );
    }

    public static ObservableList<UserAccount> getUsers() {
        return FXCollections.observableArrayList(
                new UserAccount("Jordan Wells", "jordan@safenest.com", "Admin", "Active", "2025-11-19 12:15"),
                new UserAccount("Priya Nair", "priya@safenest.com", "Homeowner", "Active", "2025-11-19 08:21"),
                new UserAccount("Miguel Ortiz", "miguel@safenest.com", "Technician", "Invited", "—")
        );
    }

    public static ObservableList<AlertRule> getAlertRules() {
        return FXCollections.observableArrayList(
                new AlertRule("Garage motion escalation", "Motion > 3 in 5 min", "Enabled"),
                new AlertRule("Camera offline", "Device offline for 10 min", "Enabled"),
                new AlertRule("Night window breach", "Window sensor open when armed", "Disabled")
        );
    }

    public static ObservableList<NotificationChannel> getNotificationChannelsList() {
        return FXCollections.observableArrayList(
                new NotificationChannel("Email", "jordan@safenest.com, priya@safenest.com", "Active"),
                new NotificationChannel("SMS", "+1 415 555 0111, +1 415 555 0112", "Active"),
                new NotificationChannel("Push", "SafeNest Mobile App", "Inactive")
        );
    }
}

