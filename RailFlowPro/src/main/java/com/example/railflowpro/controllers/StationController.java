package com.example.railflowpro.controllers;

import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.StationFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.*;

public class StationController {
    @FXML private TableView<Station> stationTable;
    @FXML private TableColumn<Station, Integer> colId, colPlatforms;
    @FXML private TableColumn<Station, String> colName, colCity;
    @FXML private TextField txtSearch;

    private final StationDAO dao = new StationDAO();
    private final ObservableList<Station> masterData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("stationId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("stationName"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("city"));
        colPlatforms.setCellValueFactory(new PropertyValueFactory<>("platforms"));

        FilteredList<Station> filteredData = new FilteredList<>(masterData, p -> true);
        txtSearch.textProperty().addListener((obs, oldVal, newVal) -> {
            filteredData.setPredicate(s -> newVal == null || newVal.isEmpty() ||
                    s.getStationName().toLowerCase().contains(newVal.toLowerCase()) ||
                    s.getCity().toLowerCase().contains(newVal.toLowerCase()));
        });
        stationTable.setItems(filteredData);
        refreshTable();
    }

    public void refreshTable() { masterData.setAll(dao.getAll()); }

    @FXML private void handleAdd() { openForm(null); }

    @FXML private void handleUpdate() {
        Station s = stationTable.getSelectionModel().getSelectedItem();
        if (s != null) openForm(s);
        else AlertUtils.showError("Selection Error", "Select a station.");
    }

    @FXML private void handleRemove() {
        Station s = stationTable.getSelectionModel().getSelectedItem();
        if (s != null && AlertUtils.showConfirmation("Delete", "Delete " + s.getStationName() + "?")) {
            if (dao.delete(s.getStationId())) refreshTable();
        }
    }

    private void openForm(Station s) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/station-form.fxml"));
            Stage stage = new Stage();
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(loader.load()));
            ((StationFormController) loader.getController()).setEntity(s);
            stage.showAndWait();
            refreshTable();
        } catch (Exception e) { e.printStackTrace(); }
    }
}