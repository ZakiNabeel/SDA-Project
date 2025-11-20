package com.safenest.controller.schedules;

import com.safenest.model.Schedule;
import com.safenest.service.MockDataService;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SchedulesController implements Initializable {

    @FXML
    private ListView<Schedule> scheduleList;
    @FXML
    private TextField scheduleNameField;
    @FXML
    private TextField startTimeField;
    @FXML
    private TextField endTimeField;
    @FXML
    private ComboBox<String> modeCombo;
    @FXML
    private Button disableButton;
    @FXML
    private Button deleteButton;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        scheduleList.setItems(MockDataService.getSchedules());
        scheduleList.setCellFactory(list -> new ScheduleListCell());
        modeCombo.getItems().addAll("Home", "Away", "Night");

        scheduleList.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            boolean disabled = newSel == null;
            disableButton.setDisable(disabled);
            deleteButton.setDisable(disabled);

            if (newSel != null) {
                scheduleNameField.setText(newSel.nameProperty().get());
                startTimeField.setText(newSel.startTimeProperty().get());
                endTimeField.setText(newSel.endTimeProperty().get());
                modeCombo.getSelectionModel().selectFirst();
            } else {
                scheduleNameField.clear();
                startTimeField.clear();
                endTimeField.clear();
                modeCombo.getSelectionModel().clearSelection();
            }
        });
        scheduleList.getSelectionModel().selectFirst();
    }

    @FXML
    private void addSchedule() {
        scheduleList.getItems().add(new Schedule("New Schedule", "00:00", "00:00", "Mon-Fri", true));
    }

    @FXML
    private void saveSchedule() {
        Schedule selected = scheduleList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.nameProperty().set(scheduleNameField.getText());
            selected.startTimeProperty().set(startTimeField.getText());
            selected.endTimeProperty().set(endTimeField.getText());
        }
    }

    @FXML
    private void disableSchedule() {
        Schedule selected = scheduleList.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.activeProperty().set(!selected.activeProperty().get());
            scheduleList.refresh();
        }
    }

    @FXML
    private void deleteSchedule() {
        scheduleList.getItems().remove(scheduleList.getSelectionModel().getSelectedItem());
    }
}

