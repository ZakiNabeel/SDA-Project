package com.safenest.controller.common;

import com.safenest.app.AppNavigator;
import com.safenest.app.View;
import com.safenest.service.SessionContext;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.StackPane;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller for the main shell containing the top bar, sidebar, and routed content.
 */
public class MainLayoutController implements Initializable {

    @FXML
    private StackPane contentHost;
    @FXML
    private Label systemTitle;
    @FXML
    private Label roleLabel;
    @FXML
    private Label userLabel;
    @FXML
    private Button logoutButton;
    @FXML
    private ToggleButton dashboardButton;
    @FXML
    private ToggleButton devicesButton;
    @FXML
    private ToggleButton alertsButton;
    @FXML
    private ToggleButton schedulesButton;
    @FXML
    private ToggleButton historyButton;
    @FXML
    private ToggleButton adminButton;

    private final ToggleGroup navGroup = new ToggleGroup();
    private AppNavigator navigator;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        navigator = new AppNavigator(contentHost);
        bindUserContext();
        configureNavGroup();
        dashboardButton.fire();
    }

    private void bindUserContext() {
        systemTitle.setText("SafeNest Smart Home");
        roleLabel.textProperty().bind(SessionContext.currentUserRoleProperty());
        userLabel.textProperty().bind(SessionContext.currentUserNameProperty());
        adminButton.managedProperty().bind(adminButton.visibleProperty());
        adminButton.visibleProperty().bind(
                SessionContext.currentUserRoleProperty().isEqualTo("Admin"));
    }

    private void configureNavGroup() {
        dashboardButton.setToggleGroup(navGroup);
        devicesButton.setToggleGroup(navGroup);
        alertsButton.setToggleGroup(navGroup);
        schedulesButton.setToggleGroup(navGroup);
        historyButton.setToggleGroup(navGroup);
        adminButton.setToggleGroup(navGroup);

        dashboardButton.setUserData(View.DASHBOARD);
        devicesButton.setUserData(View.DEVICES);
        alertsButton.setUserData(View.ALERTS);
        schedulesButton.setUserData(View.SCHEDULES);
        historyButton.setUserData(View.HISTORY);
        adminButton.setUserData(View.ADMIN);
    }

    @FXML
    private void handleNavigation(ActionEvent event) {
        ToggleButton source = (ToggleButton) event.getSource();
        View view = (View) source.getUserData();
        navigator.navigate(view);
    }

    @FXML
    private void handleLogout() {
        System.out.println("Logout clicked - wire into authentication flow.");
    }
}

