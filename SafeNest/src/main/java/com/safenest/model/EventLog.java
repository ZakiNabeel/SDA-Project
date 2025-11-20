package com.safenest.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;

public class EventLog {
    private final ObjectProperty<LocalDateTime> timestamp = new SimpleObjectProperty<>();
    private final StringProperty type = new SimpleStringProperty();
    private final StringProperty event = new SimpleStringProperty();
    private final StringProperty device = new SimpleStringProperty();
    private final StringProperty user = new SimpleStringProperty();
    private final StringProperty severity = new SimpleStringProperty();

    public EventLog(LocalDateTime timestamp, String type, String event, String device, String user, String severity) {
        this.timestamp.set(timestamp);
        this.type.set(type);
        this.event.set(event);
        this.device.set(device);
        this.user.set(user);
        this.severity.set(severity);
    }

    public StringProperty typeProperty() {
        return type;
    }

    public ObjectProperty<LocalDateTime> timestampProperty() {
        return timestamp;
    }

    public StringProperty eventProperty() {
        return event;
    }

    public StringProperty deviceProperty() {
        return device;
    }

    public StringProperty userProperty() {
        return user;
    }

    public StringProperty severityProperty() {
        return severity;
    }
}

