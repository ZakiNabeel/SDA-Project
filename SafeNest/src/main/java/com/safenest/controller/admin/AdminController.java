package com.safenest.controller.admin;

import com.safenest.model.UserAccount;
import com.safenest.service.MockDataService;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {

    @FXML
    private ComboBox<String> roleFilter;
    @FXML
    private ComboBox<String> statusFilter;
    @FXML
    private TableView<UserAccount> userTable;
    @FXML
    private TableColumn<UserAccount, String> nameColumn;
    @FXML
    private TableColumn<UserAccount, String> emailColumn;
    @FXML
    private TableColumn<UserAccount, String> roleColumn;
    @FXML
    private TableColumn<UserAccount, String> statusColumn;
    @FXML
    private TableColumn<UserAccount, String> lastLoginColumn;

    private FilteredList<UserAccount> filteredUsers;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        roleFilter.getItems().addAll("All Roles", "Admin", "Homeowner", "Technician");
        roleFilter.getSelectionModel().selectFirst();
        statusFilter.getItems().addAll("All Status", "Active", "Invited", "Disabled");
        statusFilter.getSelectionModel().selectFirst();

        filteredUsers = new FilteredList<>(MockDataService.getUsers(), user -> true);
        userTable.setItems(filteredUsers);

        nameColumn.setCellValueFactory(cell -> cell.getValue().nameProperty());
        emailColumn.setCellValueFactory(cell -> cell.getValue().emailProperty());
        roleColumn.setCellValueFactory(cell -> cell.getValue().roleProperty());
        statusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());
        lastLoginColumn.setCellValueFactory(cell -> cell.getValue().lastLoginProperty());

        roleFilter.valueProperty().addListener((obs, o, n) -> applyFilters());
        statusFilter.valueProperty().addListener((obs, o, n) -> applyFilters());
    }

    private void applyFilters() {
        String role = roleFilter.getValue();
        String status = statusFilter.getValue();

        filteredUsers.setPredicate(user -> {
            boolean matchesRole = "All Roles".equals(role)
                    || user.roleProperty().get().equalsIgnoreCase(role);
            boolean matchesStatus = "All Status".equals(status)
                    || user.statusProperty().get().equalsIgnoreCase(status);
            return matchesRole && matchesStatus;
        });
    }

    @FXML
    private void addUser() {
        System.out.println("Launch add user wizard.");
    }

    @FXML
    private void resetPassword() {
        UserAccount selected = userTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            System.out.println("Sending reset email to " + selected.emailProperty().get());
        }
    }

    @FXML
    private void disableUser() {
        UserAccount selected = userTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.statusProperty().set("Disabled");
            userTable.refresh();
        }
    }
}

