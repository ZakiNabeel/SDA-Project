package com.safenest.controller.devices;

import com.safenest.model.Device;
import com.safenest.service.MockDataService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.net.URL;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class DevicesController implements Initializable {

    @FXML
    private TextField searchField;
    @FXML
    private ComboBox<String> typeFilter;
    @FXML
    private ComboBox<String> statusFilter;
    @FXML
    private TableView<Device> devicesTable;
    @FXML
    private TableColumn<Device, String> nameColumn;
    @FXML
    private TableColumn<Device, String> typeColumn;
    @FXML
    private TableColumn<Device, String> zoneColumn;
    @FXML
    private TableColumn<Device, String> statusColumn;
    @FXML
    private TableColumn<Device, String> lastActiveColumn;
    @FXML
    private TextField detailNameField;
    @FXML
    private TextField detailZoneField;
    @FXML
    private ComboBox<String> detailModeCombo;
    @FXML
    private TextArea detailNotesArea;
    @FXML
    private Button removeButton;
    @FXML
    private Button testButton;
    @FXML
    private Button saveButton;

    private FilteredList<Device> filteredDevices;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("MMM d HH:mm");

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureFilters();
        configureTable();
        configureSelection();
    }

    private void configureFilters() {
        typeFilter.getItems().addAll("All Types", "Camera", "Motion", "Contact", "Acoustic");
        typeFilter.getSelectionModel().selectFirst();
        statusFilter.getItems().addAll("All Status", "Online", "Offline");
        statusFilter.getSelectionModel().selectFirst();
    }

    private void configureTable() {
        filteredDevices = new FilteredList<>(MockDataService.getDevices(), p -> true);
        devicesTable.setItems(filteredDevices);

        nameColumn.setCellValueFactory(cell -> cell.getValue().nameProperty());
        typeColumn.setCellValueFactory(cell -> cell.getValue().typeProperty());
        zoneColumn.setCellValueFactory(cell -> cell.getValue().zoneProperty());
        statusColumn.setCellValueFactory(cell -> cell.getValue().statusProperty());
        lastActiveColumn.setCellValueFactory(cell ->
                new SimpleStringProperty(timeFormatter.format(cell.getValue().lastActiveProperty().get())));

        searchField.textProperty().addListener((obs, oldValue, newValue) -> applyFilters());
        typeFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyFilters());
        statusFilter.valueProperty().addListener((obs, oldValue, newValue) -> applyFilters());
    }

    private void configureSelection() {
        detailModeCombo.getItems().addAll("Perimeter", "Interior", "24/7");
        devicesTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            boolean disabled = newSel == null;
            removeButton.setDisable(disabled);
            testButton.setDisable(disabled);
            saveButton.setDisable(disabled);

            if (newSel == null) {
                detailNameField.clear();
                detailZoneField.clear();
                detailModeCombo.getSelectionModel().clearSelection();
                detailNotesArea.clear();
            } else {
                detailNameField.setText(newSel.nameProperty().get());
                detailZoneField.setText(newSel.zoneProperty().get());
                detailModeCombo.getSelectionModel().selectFirst();
                detailNotesArea.setText("Sensitivity: Medium\nFirmware: 2.1.4");
            }
        });
    }

    private void applyFilters() {
        String searchText = searchField.getText() == null ? "" : searchField.getText().toLowerCase();
        String selectedType = typeFilter.getValue();
        String selectedStatus = statusFilter.getValue();

        filteredDevices.setPredicate(device -> {
            boolean matchesSearch = device.nameProperty().get().toLowerCase().contains(searchText)
                    || device.zoneProperty().get().toLowerCase().contains(searchText);
            boolean matchesType = "All Types".equals(selectedType)
                    || device.typeProperty().get().equalsIgnoreCase(selectedType);
            boolean matchesStatus = "All Status".equals(selectedStatus)
                    || device.statusProperty().get().equalsIgnoreCase(selectedStatus);
            return matchesSearch && matchesType && matchesStatus;
        });
    }

    @FXML
    private void addDevice() {
        System.out.println("Open device enrollment dialog.");
    }

    @FXML
    private void removeDevice() {
        Device selected = devicesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            System.out.println("Confirm removal for " + selected.nameProperty().get());
        }
    }

    @FXML
    private void testDevice() {
        Device selected = devicesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            System.out.println("Testing device " + selected.nameProperty().get());
        }
    }

    @FXML
    private void saveDevice() {
        Device selected = devicesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.nameProperty().set(detailNameField.getText());
            selected.zoneProperty().set(detailZoneField.getText());
        }
    }

    @FXML
    private void calibrateDevice() {
        Device selected = devicesTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            System.out.println("Launching calibration wizard for " + selected.nameProperty().get());
        }
    }
}

