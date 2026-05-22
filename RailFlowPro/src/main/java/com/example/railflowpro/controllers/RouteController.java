package com.example.railflowpro.controllers;
import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.RouteFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
public class RouteController {
    @FXML private TableView<Route> routeTable;
    @FXML private TableColumn<Route, Integer> colId, colOriginId, colDestId;
    @FXML private TableColumn<Route, String> colOriginName, colDestName;
    @FXML private TableColumn<Route, Double> colDistance;
    private RouteDAO dao = new RouteDAO();
    @FXML public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("routeId"));
        colOriginId.setCellValueFactory(new PropertyValueFactory<>("originStationId"));
        colOriginName.setCellValueFactory(new PropertyValueFactory<>("originStationName"));
        colDestId.setCellValueFactory(new PropertyValueFactory<>("destinationStationId"));
        colDestName.setCellValueFactory(new PropertyValueFactory<>("destinationStationName"));
        colDistance.setCellValueFactory(new PropertyValueFactory<>("distance"));
        refreshTable();
    }
    public void refreshTable() { routeTable.setItems(FXCollections.observableArrayList(dao.getAll())); }
    @FXML private void handleAdd() { openForm(null); }
    @FXML private void handleUpdate() {
        Route r = routeTable.getSelectionModel().getSelectedItem();
        if(r != null) openForm(r); else AlertUtils.showError("Selection Error", "Please select a record.");
    }
    @FXML private void handleRemove() {
        Route r = routeTable.getSelectionModel().getSelectedItem();
        if(r != null) { dao.delete(r.getRouteId()); refreshTable(); }
    }
    private void openForm(Route r) {
        try {
            FXMLLoader l = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/route-form.fxml"));
            Stage st = new Stage(); st.setScene(new Scene(l.load()));
            ((RouteFormController)l.getController()).setRoute(r);
            st.showAndWait(); refreshTable();
        } catch(Exception e) { e.printStackTrace(); }
    }
}