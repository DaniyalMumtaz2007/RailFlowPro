package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class ScheduleFormController {
    @FXML private TextField txtDep, txtArr;
    @FXML private ComboBox<Route> cbRoute;
    @FXML private ComboBox<TrainUnit> cbTrain;

    private ScheduleDAO dao = new ScheduleDAO();
    private Schedule existing;

    @FXML
    public void initialize() {
        cbRoute.getItems().addAll(new RouteDAO().getAll());
        cbRoute.setConverter(new StringConverter<Route>() {
            public String toString(Route r) { return r == null ? "" : r.getOriginStationName() + " -> " + r.getDestinationStationName(); }
            public Route fromString(String s) { return null; }
        });

        cbTrain.getItems().addAll(new TrainUnitDAO().getAll());
        cbTrain.setConverter(new StringConverter<TrainUnit>() {
            public String toString(TrainUnit t) { return t == null ? "" : "Unit: " + t.getSerialNumber(); }
            public TrainUnit fromString(String s) { return null; }
        });
    }

    public void setSchedule(Schedule s) {
        existing = s;
        if(s != null) {
            cbRoute.getItems().stream().filter(r -> r.getRouteId() == s.getRouteId()).findFirst().ifPresent(cbRoute::setValue);
            cbTrain.getItems().stream().filter(t -> t.getSerialNumber() == s.getSerialNumber()).findFirst().ifPresent(cbTrain::setValue);
            txtDep.setText(s.getDepartureTime());
            txtArr.setText(s.getArrivalTime());
        }
    }

    @FXML
    private void handleSave() {
        try {
            if(cbRoute.getValue() == null || cbTrain.getValue() == null) throw new Exception("Select Route and Train");

            int routeId = cbRoute.getValue().getRouteId();
            int serial = cbTrain.getValue().getSerialNumber();

            if(existing == null) {
                dao.insert(new Schedule(0, routeId, serial, txtDep.getText(), txtArr.getText()));
            } else {
                dao.update(new Schedule(existing.getScheduleId(), routeId, serial, txtDep.getText(), txtArr.getText()));
            }
            ((Stage)txtDep.getScene().getWindow()).close();
        } catch(Exception e) {
            AlertUtils.showError("Input Error", e.getMessage());
        }
    }
}