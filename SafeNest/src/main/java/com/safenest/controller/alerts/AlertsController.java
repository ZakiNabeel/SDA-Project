package com.safenest.controller.alerts;

import com.safenest.model.Alert;
import com.safenest.model.AlertRule;
import com.safenest.model.NotificationChannel;
import com.safenest.service.MockDataService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class AlertsController implements Initializable {

    @FXML
    private ComboBox<String> severityFilter;
    @FXML
    private ComboBox<String> statusFilter;
    @FXML
    private TableView<Alert> activeAlertsTable;
    @FXML
    private TableColumn<Alert, Alert.Severity> severityColumn;
    @FXML
    private TableColumn<Alert, String> messageColumn;
    @FXML
    private TableColumn<Alert, String> deviceColumn;
    @FXML
    private TableColumn<Alert, String> timeColumn;
    @FXML
    private TableColumn<Alert, String> statusColumn;
    @FXML
    private TextField ruleSearchField;
    @FXML
    private TableView<AlertRule> rulesTable;
    @FXML
    private TableColumn<AlertRule, String> ruleNameColumn;
    @FXML
    private TableColumn<AlertRule, String> ruleConditionColumn;
    @FXML
    private TableColumn<AlertRule, String> ruleStatusColumn;
    @FXML
    private TableView<NotificationChannel> channelsTable;
    @FXML
    private TableColumn<NotificationChannel, String> channelNameColumn;
    @FXML
    private TableColumn<NotificationChannel, String> channelRecipientsColumn;
    @FXML
    private TableColumn<NotificationChannel, String> channelStatusColumn;

    private FilteredList<Alert> filteredAlerts;
    private FilteredList<AlertRule> filteredRules;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("MMM d HH:mm");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureFilters();
        configureActiveAlertsTable();
        configureRulesTable();
        configureChannelsTable();
    }

    private void configureFilters() {
        severityFilter.getItems().addAll("All Severities", "Info", "Warning", "Critical");
        severityFilter.getSelectionModel().selectFirst();
        statusFilter.getItems().addAll("All Status", "Unacknowledged", "Escalated", "Acknowledged");
        statusFilter.getSelectionModel().selectFirst();
    }

    private void configureActiveAlertsTable() {
        filteredAlerts = new FilteredList<>(MockDataService.getActiveAlerts(), alert -> true);
        activeAlertsTable.setItems(filteredAlerts);

        severityColumn.setCellValueFactory(cell -> cell.getValue().severityProperty());
        messageColumn.setCellValueFactory(cell -> cell.getValue().messageProperty());
        deviceColumn.setCellValueFactory(cell -> cell.getValue().deviceProperty());
        timeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(timeFormatter.format(cell.getValue().timestampProperty().get())));
        statusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());

        severityFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyAlertFilter());
        statusFilter.valueProperty().addListener((obs, oldVal, newVal) -> applyAlertFilter());
    }

    private void configureRulesTable() {
        filteredRules = new FilteredList<>(MockDataService.getAlertRules(), rule -> true);
        rulesTable.setItems(filteredRules);

        ruleNameColumn.setCellValueFactory(cell -> cell.getValue().nameProperty());
        ruleConditionColumn.setCellValueFactory(cell -> cell.getValue().conditionProperty());
        ruleStatusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());

        ruleSearchField.textProperty().addListener((obs, oldVal, newVal) -> applyRuleFilter());
    }

    private void configureChannelsTable() {
        channelsTable.setItems(MockDataService.getNotificationChannelsList());
        channelNameColumn.setCellValueFactory(cell -> cell.getValue().nameProperty());
        channelRecipientsColumn.setCellValueFactory(cell -> cell.getValue().recipientsProperty());
        channelStatusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());
    }

    private void applyAlertFilter() {
        String severitySelection = severityFilter.getValue();
        String statusSelection = statusFilter.getValue();

        filteredAlerts.setPredicate(alert -> {
            boolean matchesSeverity = "All Severities".equals(severitySelection)
                    || alert.severityProperty().get().name().equalsIgnoreCase(severitySelection);
            boolean matchesStatus = "All Status".equals(statusSelection)
                    || alert.statusProperty().get().equalsIgnoreCase(statusSelection);
            return matchesSeverity && matchesStatus;
        });
    }

    private void applyRuleFilter() {
        String searchText = ruleSearchField.getText() == null ? "" : ruleSearchField.getText().toLowerCase();
        filteredRules.setPredicate(rule -> rule.nameProperty().get().toLowerCase().contains(searchText)
                || rule.conditionProperty().get().toLowerCase().contains(searchText));
    }

    @FXML
    private void acknowledgeAlert() {
        Alert selected = activeAlertsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.statusProperty().set("Acknowledged");
            activeAlertsTable.refresh();
        }
    }

    @FXML
    private void addRule() {
        System.out.println("Launch add rule dialog.");
    }

    @FXML
    private void addChannel() {
        System.out.println("Launch add notification channel dialog.");
    }
}

