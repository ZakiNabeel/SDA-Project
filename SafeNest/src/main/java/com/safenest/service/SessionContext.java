package com.safenest.service;

import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ReadOnlyStringWrapper;

/**
 * Simple session placeholder storing the active user's context.
 */
public final class SessionContext {

    private static final ReadOnlyStringWrapper currentUserName = new ReadOnlyStringWrapper("Jordan Wells");
    private static final ReadOnlyStringWrapper currentUserRole = new ReadOnlyStringWrapper("Admin");

    private SessionContext() {
    }

    public static ReadOnlyStringProperty currentUserNameProperty() {
        return currentUserName.getReadOnlyProperty();
    }

    public static ReadOnlyStringProperty currentUserRoleProperty() {
        return currentUserRole.getReadOnlyProperty();
    }

    public static void setUser(String name, String role) {
        currentUserName.set(name);
        currentUserRole.set(role);
    }
}

