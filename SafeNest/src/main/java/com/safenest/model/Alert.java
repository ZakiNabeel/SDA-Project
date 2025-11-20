package com.safenest.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;

public class Alert {

    public enum Severity {
        INFO, WARNING, CRITICAL
    }

    private final StringProperty message = new SimpleStringProperty();
    private final StringProperty device = new SimpleStringProperty();
    private final ObjectProperty<Severity> severity = new SimpleObjectProperty<>();
    private final ObjectProperty<LocalDateTime> timestamp = new SimpleObjectProperty<>();
    private final StringProperty status = new SimpleStringProperty();

    public Alert(String message, String device, Severity severity, LocalDateTime timestamp, String status) {
        this.message.set(message);
        this.device.set(device);
        this.severity.set(severity);
        this.timestamp.set(timestamp);
        this.status.set(status);
    }

    public StringProperty messageProperty() {
        return message;
    }

    public StringProperty deviceProperty() {
        return device;
    }

    public ObjectProperty<Severity> severityProperty() {
        return severity;
    }

    public ObjectProperty<LocalDateTime> timestampProperty() {
        return timestamp;
    }

    public StringProperty statusProperty() {
        return status;
    }
}

