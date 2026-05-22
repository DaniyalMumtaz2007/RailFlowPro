package com.example.railflowpro.controllers;

import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.DutyAssignmentFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.*;

public class DutyAssignmentController {
    @FXML private TableView<DutyAssignment> dutyTable;
    @FXML private TableColumn<DutyAssignment, String> colDriver, colRoute, colTime, colShift, colTrain;

    private final DutyAssignmentDAO dao = new DutyAssignmentDAO();
    private final ObservableList<DutyAssignment> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Map simple fields
        colDriver.setCellValueFactory(new PropertyValueFactory<>("driverName"));
        colShift.setCellValueFactory(new PropertyValueFactory<>("shiftType"));
        colTrain.setCellValueFactory(new PropertyValueFactory<>("trainSerial"));

        // Map concatenated fields for a cleaner UI
        colRoute.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getOriginStation() + " → " + cellData.getValue().getDestinationStation()));

        colTime.setCellValueFactory(cellData -> new SimpleStringProperty(
                cellData.getValue().getDepartureTime() + " - " + cellData.getValue().getArrivalTime()));

        refreshTable();
    }

    public void refreshTable() {
        masterData.setAll(dao.getAll());
        dutyTable.setItems(masterData);
    }

    @FXML private void handleAdd() { openForm(null); }

    @FXML private void handleUpdate() {
        DutyAssignment selected = dutyTable.getSelectionModel().getSelectedItem();
        if (selected != null) openForm(selected);
        else AlertUtils.showError("Selection Error", "Please select an assignment to update.");
    }

    @FXML private void handleRemove() {
        DutyAssignment selected = dutyTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Remove assignment for " + selected.getDriverName() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if (dao.delete(selected.getScheduleId(), selected.getDriverId())) refreshTable();
                else AlertUtils.showError("Delete Error", "Could not remove duty assignment.");
            }
        }
    }

    private void openForm(DutyAssignment da) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/duty-form.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            ((DutyAssignmentFormController) loader.getController()).setEntity(da);
            stage.showAndWait();
            refreshTable();
        } catch (Exception e) { e.printStackTrace(); }
    }
}