package com.example.railflowpro.controllers;

import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.DriverFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.*;

public class DriverController {
    @FXML private TableView<Driver> driverTable;
    @FXML private TableColumn<Driver, Integer> colId;
    @FXML private TableColumn<Driver, String> colName, colLicense, colMedical;
    @FXML private TextField txtSearch;

    private final DriverDAO dao = new DriverDAO();
    private final ObservableList<Driver> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // Mapped to Driver.java: getDriverId(), getName(), getLicenseNumber(), getMedicalStatus()
        colId.setCellValueFactory(new PropertyValueFactory<>("driverId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colLicense.setCellValueFactory(new PropertyValueFactory<>("licenseNumber"));
        colMedical.setCellValueFactory(new PropertyValueFactory<>("medicalStatus"));

        setupSearchFilter();
        refreshTable();
    }

    private void setupSearchFilter() {
        FilteredList<Driver> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(d -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return d.getName().toLowerCase().contains(lower) ||
                        String.valueOf(d.getDriverId()).contains(lower);
            });
        });
        driverTable.setItems(filteredData);
    }

    public void refreshTable() { masterData.setAll(dao.getAll()); }

    @FXML private void handleAdd() { openForm(null); }

    @FXML private void handleUpdate() {
        Driver selected = driverTable.getSelectionModel().getSelectedItem();
        if (selected != null) openForm(selected);
        else AlertUtils.showError("Selection Error", "Please select a driver to update.");
    }

    @FXML private void handleRemove() {
        Driver selected = driverTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            // Since your AlertUtils lacks a confirmation method, I'll use a standard one
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete " + selected.getName() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if(dao.delete(selected.getDriverId())) refreshTable();
                else AlertUtils.showError("Delete Error", "Could not delete driver (check assignments).");
            }
        }
    }

    private void openForm(Driver d) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/driver-form.fxml"));

            // Explicitly load the parent first
            javafx.scene.Parent root = loader.load();

            // Now that load() is finished, all @FXML fields are guaranteed to be injected
            DriverFormController controller = loader.getController();
            controller.setDriver(d);

            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            refreshTable();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static class MaintenanceTeamController {
        @FXML private TableView<MaintenanceTeam> teamTable;
        @FXML private TableColumn<MaintenanceTeam, Integer> colRecordId, colStaffId;
        @FXML private TableColumn<MaintenanceTeam, String> colStaffName, colRole;

        private final MaintenanceTeamDAO dao = new MaintenanceTeamDAO();
        private final ObservableList<MaintenanceTeam> masterData = FXCollections.observableArrayList();

        @FXML
        public void initialize() {
            colRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
            colStaffId.setCellValueFactory(new PropertyValueFactory<>("staffId"));
            colStaffName.setCellValueFactory(new PropertyValueFactory<>("staffName"));
            colRole.setCellValueFactory(new PropertyValueFactory<>("role"));
            refreshTable();
        }

        public void refreshTable() {
            masterData.setAll(dao.getAll());
            teamTable.setItems(masterData);
        }

        @FXML
        private void handleAdd() {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/maintenanceteam-form.fxml"));
                Stage stage = new Stage();
                stage.initModality(Modality.APPLICATION_MODAL);
                stage.setTitle("Assign Staff to Team");
                stage.setScene(new Scene(loader.load()));
                stage.showAndWait();
                refreshTable();
            } catch (Exception e) { e.printStackTrace(); }
        }

        @FXML
        private void handleRemove() {
            MaintenanceTeam selected = teamTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Remove " + selected.getStaffName() + " from Record " + selected.getRecordId() + "?", ButtonType.YES, ButtonType.NO);
                if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                    // Correctly passing both composite key parts
                    if (dao.delete(selected.getRecordId(), selected.getStaffId())) refreshTable();
                    else AlertUtils.showError("Delete Error", "Could not remove staff from team.");
                }
            } else {
                AlertUtils.showError("Selection Error", "Please select a team assignment to remove.");
            }
        }
    }
}