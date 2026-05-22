package com.example.railflowpro.controllers;

import com.example.data.TrainModel;
import com.example.data.TrainModelDAO;
import com.example.railflowpro.controllers.dialogs.TrainModelFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class TrainModelController {
    @FXML private TableView<TrainModel> modelTable;
    @FXML private TableColumn<TrainModel, String> colId, colManufacturer, colEngine;
    @FXML private TableColumn<TrainModel, Double> colFuel, colSpeed;
    @FXML private TextField txtSearch;

    private final TrainModelDAO dao = new TrainModelDAO();
    private final ObservableList<TrainModel> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("modelId"));
        colManufacturer.setCellValueFactory(new PropertyValueFactory<>("manufacturer"));
        colEngine.setCellValueFactory(new PropertyValueFactory<>("engineType"));
        colFuel.setCellValueFactory(new PropertyValueFactory<>("fuelCapacity"));
        colSpeed.setCellValueFactory(new PropertyValueFactory<>("maxSpeed"));

        setupSearchFilter();
        refreshTable();
    }

    private void setupSearchFilter() {
        FilteredList<TrainModel> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(tm -> {
                if (newVal == null || newVal.isEmpty()) return true;
                String lower = newVal.toLowerCase();
                return tm.getModelId().toLowerCase().contains(lower) ||
                        tm.getManufacturer().toLowerCase().contains(lower);
            });
        });
        modelTable.setItems(filteredData);
    }

    public void refreshTable() { masterData.setAll(dao.getAll()); }

    @FXML private void handleAdd() { openForm(null); }

    @FXML private void handleUpdate() {
        TrainModel selected = modelTable.getSelectionModel().getSelectedItem();
        if (selected != null) openForm(selected);
        else AlertUtils.showError("Selection Error", "Please select a model to update.");
    }

    @FXML private void handleRemove() {
        TrainModel selected = modelTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete model " + selected.getModelId() + "? This will delete all associated train units!", ButtonType.YES, ButtonType.NO);
            if (confirm.showAndWait().orElse(ButtonType.NO) == ButtonType.YES) {
                if (dao.delete(selected.getModelId())) refreshTable();
                else AlertUtils.showError("Delete Error", "Could not delete model.");
            }
        }
    }

    private void openForm(TrainModel tm) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/trainmodel-form.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            ((TrainModelFormController) loader.getController()).setEntity(tm);
            stage.showAndWait();
            refreshTable();
        } catch (Exception e) { e.printStackTrace(); }
    }
}