package com.safenest.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class AlertRule {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty condition = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty();

    public AlertRule(String name, String condition, String status) {
        this.name.set(name);
        this.condition.set(condition);
        this.status.set(status);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty conditionProperty() {
        return condition;
    }

    public StringProperty statusProperty() {
        return status;
    }
}

