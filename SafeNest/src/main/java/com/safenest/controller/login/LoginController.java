package com.safenest.controller.login;

import com.safenest.service.SessionContext;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * Lightweight login controller with inline validation.
 */
public class LoginController {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private CheckBox rememberCheck;
    @FXML
    private Label errorLabel;

    private Runnable onAuthenticated;

    @FXML
    private void initialize() {
        rememberCheck.setSelected(true);
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username == null || username.isBlank()) {
            errorLabel.setText("Username is required.");
            return;
        }
        if (password == null || password.isBlank()) {
            errorLabel.setText("Password is required.");
            return;
        }

        SessionContext.setUser(username, "Admin");
        if (onAuthenticated != null) {
            onAuthenticated.run();
        }
    }

    public void setOnAuthenticated(Runnable onAuthenticated) {
        this.onAuthenticated = onAuthenticated;
    }
}

