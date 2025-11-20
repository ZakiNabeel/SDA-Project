package com.safenest.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Schedule {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty startTime = new SimpleStringProperty();
    private final StringProperty endTime = new SimpleStringProperty();
    private final StringProperty days = new SimpleStringProperty();
    private final BooleanProperty active = new SimpleBooleanProperty(true);

    public Schedule(String name, String startTime, String endTime, String days, boolean active) {
        this.name.set(name);
        this.startTime.set(startTime);
        this.endTime.set(endTime);
        this.days.set(days);
        this.active.set(active);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty startTimeProperty() {
        return startTime;
    }

    public StringProperty endTimeProperty() {
        return endTime;
    }

    public StringProperty daysProperty() {
        return days;
    }

    public BooleanProperty activeProperty() {
        return active;
    }
}

