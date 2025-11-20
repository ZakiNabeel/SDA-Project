package com.safenest.controller.schedules;

import com.safenest.model.Schedule;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.VBox;

class ScheduleListCell extends ListCell<Schedule> {

    private final VBox wrapper = new VBox(4);
    private final Label title = new Label();
    private final Label meta = new Label();

    ScheduleListCell() {
        wrapper.getChildren().addAll(title, meta);
        wrapper.setPadding(new Insets(8));
        title.getStyleClass().add("view-title");
        meta.getStyleClass().add("caption");
    }

    @Override
    protected void updateItem(Schedule item, boolean empty) {
        super.updateItem(item, empty);
        if (empty || item == null) {
            setGraphic(null);
        } else {
            title.setText(item.nameProperty().get());
            meta.setText(item.startTimeProperty().get() + " - " + item.endTimeProperty().get()
                    + " · " + item.daysProperty().get()
                    + (item.activeProperty().get() ? " · Active" : " · Paused"));
            setGraphic(wrapper);
        }
    }
}

