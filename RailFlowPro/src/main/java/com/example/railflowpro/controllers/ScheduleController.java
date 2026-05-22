package com.example.railflowpro.controllers;

import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.ScheduleFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.*;

public class ScheduleController {
    @FXML private TableView<Schedule> scheduleTable;
    @FXML private TableColumn<Schedule, Integer> colId, colTrain;
    @FXML private TableColumn<Schedule, String> colRoute, colDeparture, colArrival;
    @FXML private TextField txtSearch;

    private final ScheduleDAO dao = new ScheduleDAO();
    private final ObservableList<Schedule> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Standard ID and Time mappings
        colId.setCellValueFactory(new PropertyValueFactory<>("scheduleId"));
        colTrain.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        colDeparture.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        colArrival.setCellValueFactory(new PropertyValueFactory<>("arrivalTime"));

        // Custom mapping to show "Origin -> Destination" names instead of Route ID
        colRoute.setCellValueFactory(cellData -> {
            Schedule s = cellData.getValue();
            return new SimpleStringProperty(s.getOriginStationName() + " → " + s.getDestinationStationName());
        });

        setupSearchFilter();
        refreshTable();
    }

    private void setupSearchFilter() {
        FilteredList<Schedule> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(s -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return s.getOriginStationName().toLowerCase().contains(lower) ||
                        s.getDestinationStationName().toLowerCase().contains(lower) ||
                        String.valueOf(s.getSerialNumber()).contains(lower);
            });
        });
        scheduleTable.setItems(filteredData);
    }

    public void refreshTable() {
        masterData.setAll(dao.getAll());
    }

    @FXML private void handleAdd() {
        openForm(null);
    }

    @FXML private void handleUpdate() {
        Schedule selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected != null) openForm(selected);
        else AlertUtils.showError("Selection Error", "Please select a schedule to update.");
    }

    @FXML private void handleRemove() {
        Schedule selected = scheduleTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete schedule " + selected.getScheduleId() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if(dao.delete(selected.getScheduleId())) refreshTable();
                else AlertUtils.showError("Delete Error", "Could not delete schedule (check assigned duties).");
            }
        }
    }

    private void openForm(Schedule s) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/schedule-form.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));

            ScheduleFormController controller = loader.getController();
            controller.setSchedule(s);

            stage.showAndWait();
            refreshTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}