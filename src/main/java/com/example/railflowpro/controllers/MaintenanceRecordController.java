package com.example.railflowpro.controllers;

import com.example.data.MaintenanceRecord;
import com.example.data.MaintenanceRecordDAO;
import com.example.railflowpro.controllers.dialogs.MaintenanceRecordFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class MaintenanceRecordController {
    @FXML private TableView<MaintenanceRecord> maintenanceRecordTable;
    @FXML private TableColumn<MaintenanceRecord, Integer> colRecordId, colSerialNumber;
    @FXML private TableColumn<MaintenanceRecord, String> colModelId, colDate;
    @FXML private TableColumn<MaintenanceRecord, Double> colTotalDuration, colCost;

    private final MaintenanceRecordDAO dao = new MaintenanceRecordDAO();
    private final ObservableList<MaintenanceRecord> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        colSerialNumber.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        colModelId.setCellValueFactory(new PropertyValueFactory<>("modelId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTotalDuration.setCellValueFactory(new PropertyValueFactory<>("totalDuration"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("cost"));

        refreshTable();
    }

    public void refreshTable() {
        masterData.setAll(dao.getAll());
        maintenanceRecordTable.setItems(masterData);
    }

    @FXML
    private void handleAdd() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/maintenancerecord-form.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setTitle("Add Maintenance Record");
            stage.setScene(new Scene(loader.load()));

            stage.showAndWait();
            refreshTable();
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtils.showError("UI Error", "Could not load form.");
        }
    }

    @FXML
    private void handleRemove() {
        MaintenanceRecord selected = maintenanceRecordTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete Record ID: " + selected.getRecordId() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if (dao.delete(selected.getRecordId())) refreshTable();
                else AlertUtils.showError("Delete Error", "Could not delete record.");
            }
        } else {
            AlertUtils.showError("Selection Error", "Please select a record to remove.");
        }
    }
}