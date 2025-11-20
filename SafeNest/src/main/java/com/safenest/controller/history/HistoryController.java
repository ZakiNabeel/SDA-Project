package com.safenest.controller.history;

import com.safenest.model.EventLog;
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

public class HistoryController implements Initializable {

    @FXML
    private TextField searchField;
    @FXML
    private ComboBox<String> eventTypeFilter;
    @FXML
    private ComboBox<String> severityFilter;
    @FXML
    private TableView<EventLog> logsTable;
    @FXML
    private TableColumn<EventLog, String> timeColumn;
    @FXML
    private TableColumn<EventLog, String> typeColumn;
    @FXML
    private TableColumn<EventLog, String> eventColumn;
    @FXML
    private TableColumn<EventLog, String> deviceColumn;
    @FXML
    private TableColumn<EventLog, String> userColumn;
    @FXML
    private TableColumn<EventLog, String> severityColumn;

    private FilteredList<EventLog> filteredLogs;
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureFilters();
        configureTable();
    }

    private void configureFilters() {
        eventTypeFilter.getItems().addAll("All Events", "System", "Device", "Alert");
        eventTypeFilter.getSelectionModel().selectFirst();
        severityFilter.getItems().addAll("All Severity", "Info", "Warning", "Critical");
        severityFilter.getSelectionModel().selectFirst();
    }

    private void configureTable() {
        filteredLogs = new FilteredList<>(MockDataService.getEventLogs(), log -> true);
        logsTable.setItems(filteredLogs);

        timeColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(formatter.format(cell.getValue().timestampProperty().get())));
        typeColumn.setCellValueFactory(cell -> cell.getValue().typeProperty());
        eventColumn.setCellValueFactory(cell -> cell.getValue().eventProperty());
        deviceColumn.setCellValueFactory(cell -> cell.getValue().deviceProperty());
        userColumn.setCellValueFactory(cell -> cell.getValue().userProperty());
        severityColumn.setCellValueFactory(cell -> cell.getValue().severityProperty());

        searchField.textProperty().addListener((obs, oldVal, newVal) -> applyFilters());
        eventTypeFilter.valueProperty().addListener((obs, o, n) -> applyFilters());
        severityFilter.valueProperty().addListener((obs, o, n) -> applyFilters());
    }

    private void applyFilters() {
        String text = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
        String severitySelection = severityFilter.getValue();
        String typeSelection = eventTypeFilter.getValue();

        filteredLogs.setPredicate(log -> {
            boolean matchesSearch = log.eventProperty().get().toLowerCase().contains(text)
                    || log.deviceProperty().get().toLowerCase().contains(text)
                    || log.userProperty().get().toLowerCase().contains(text);
            boolean matchesSeverity = "All Severity".equals(severitySelection)
                    || log.severityProperty().get().equalsIgnoreCase(severitySelection);
            boolean matchesType = "All Events".equals(typeSelection)
                    || log.typeProperty().get().equalsIgnoreCase(typeSelection);
            return matchesSearch && matchesSeverity && matchesType;
        });
    }

    @FXML
    private void exportLogs() {
        System.out.println("Exporting logs to CSV...");
    }
}

