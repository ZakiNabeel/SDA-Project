package com.safenest.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class UserAccount {
    private final StringProperty name = new SimpleStringProperty();
    private final StringProperty email = new SimpleStringProperty();
    private final StringProperty role = new SimpleStringProperty();
    private final StringProperty status = new SimpleStringProperty();
    private final StringProperty lastLogin = new SimpleStringProperty();

    public UserAccount(String name, String email, String role, String status, String lastLogin) {
        this.name.set(name);
        this.email.set(email);
        this.role.set(role);
        this.status.set(status);
        this.lastLogin.set(lastLogin);
    }

    public StringProperty nameProperty() {
        return name;
    }

    public StringProperty emailProperty() {
        return email;
    }

    public StringProperty roleProperty() {
        return role;
    }

    public StringProperty statusProperty() {
        return status;
    }

    public StringProperty lastLoginProperty() {
        return lastLogin;
    }
}

