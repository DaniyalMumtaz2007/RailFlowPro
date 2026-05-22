package com.example.railflowpro.controllers;

import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.TrainUnitFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.*;

public class TrainUnitController {
    @FXML private TableView<TrainUnit> trainTable;
    @FXML
    private TableColumn<TrainUnit, Integer> colSerial;
    @FXML private TableColumn<TrainUnit, String> colModel, colManufacturer, colStatus, colDate;
    @FXML private TextField txtSearch;

    private final TrainUnitDAO dao = new TrainUnitDAO();
    private final ObservableList<TrainUnit> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colSerial.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
        colModel.setCellValueFactory(new PropertyValueFactory<>("modelId"));
        colManufacturer.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("commissionDate"));

        setupFilter();
        refreshTable();
    }

    private void setupFilter() {
        FilteredList<TrainUnit> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(tu -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return String.valueOf(tu.getSerialNumber()).contains(lower) ||
                        tu.getModelId().toLowerCase().contains(lower);
            });
        });
        trainTable.setItems(filteredData);
    }

    public void refreshTable() { masterData.setAll(dao.getAll()); }

    @FXML private void handleAdd() { openForm(null); }

    @FXML private void handleUpdate() {
        TrainUnit selected = trainTable.getSelectionModel().getSelectedItem();
        if (selected != null) openForm(selected);
        else AlertUtils.showError("Selection Error", "Please select a train unit to update.");
    }

    @FXML private void handleRemove() {
        TrainUnit selected = trainTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete Train #" + selected.getSerialNumber() + "?", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if (dao.delete(selected.getSerialNumber())) refreshTable();
                else AlertUtils.showError("Delete Error", "Cannot delete. Train may have existing schedules or records.");
            }
        }
    }

    private void openForm(TrainUnit tu) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/trainunit-form.fxml"));

            // 1. Load the Parent first
            Parent root = loader.load();

            // 2. Get the controller ONLY after load() is called
            TrainUnitFormController controller = loader.getController();

            // 3. Pass the entity (the controller fields are now safe to use)
            if (tu != null) {
                controller.setEntity(tu);
            }

            Stage stage = new Stage();
            stage.setTitle(tu == null ? "Add New Train Unit" : "Update Train Unit");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            refreshTable();
        } catch (Exception e) {
            e.printStackTrace();
            AlertUtils.showError("System Error", "Could not open the form.");
        }
    }
}