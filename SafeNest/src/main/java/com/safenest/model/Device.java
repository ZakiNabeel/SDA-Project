package com.safenest.model;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;

public class Device {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty type = new SimpleStringProperty();
    private final StringProperty zone = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty();
    private final ObjectProperty<LocalDateTime> lastActive = new SimpleObjectProperty<>();

    public Device(String name, String type, String zone, String status, LocalDateTime lastActive) {
        this.name.set(name);
        this.type.set(type);
        this.zone.set(zone);
        this.status.set(status);
        this.lastActive.set(lastActive);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty typeProperty() {
        return type;
    }

    public StringProperty zoneProperty() {
        return zone;
    }

    public StringProperty statusProperty() {
        return status;
    }

    public ObjectProperty<LocalDateTime> lastActiveProperty() {
        return lastActive;
    }
}

