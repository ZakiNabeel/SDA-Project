package com.safenest.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class NotificationChannel {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty recipients = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty();

    public NotificationChannel(String name, String recipients, String status) {
        this.name.set(name);
        this.recipients.set(recipients);
        this.status.set(status);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty recipientsProperty() {
        return recipients;
    }

    public StringProperty statusProperty() {
        return status;
    }
}

