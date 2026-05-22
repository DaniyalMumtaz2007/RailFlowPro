package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import java.util.List;

public class RouteFormController {
    @FXML private TextField txtDistance;
    @FXML private ComboBox<Station> cbOrigin, cbDest;

    private RouteDAO dao = new RouteDAO();
    private Route existing;

    @FXML
    public void initialize() {
        List<Station> stations = new StationDAO().getAll();
        cbOrigin.getItems().addAll(stations);
        cbDest.getItems().addAll(stations);

        StringConverter<Station> conv = new StringConverter<Station>() {
            public String toString(Station s) { return (s == null) ? "" : s.getStationName(); }
            public Station fromString(String string) { return null; }
        };
        cbOrigin.setConverter(conv);
        cbDest.setConverter(conv);
    }

    public void setRoute(Route r) {
        existing = r;
        if(r != null) {
            txtDistance.setText(String.valueOf(r.getDistance()));
            cbOrigin.getItems().stream().filter(s -> s.getStationId() == r.getOriginStationId()).findFirst().ifPresent(cbOrigin::setValue);
            cbDest.getItems().stream().filter(s -> s.getStationId() == r.getDestinationStationId()).findFirst().ifPresent(cbDest::setValue);
        }
    }

    @FXML
    private void handleSave() {
        try {
            double dist = Double.parseDouble(txtDistance.getText());
            Station o = cbOrigin.getValue();
            Station d = cbDest.getValue();

            if(dist <= 0) throw new Exception("Distance must be > 0");
            if(o == null || d == null) throw new Exception("Select both stations");
            if(o.getStationId() == d.getStationId()) throw new Exception("Stations cannot be the same");

            if (existing == null) {
                dao.insert(new Route(0, o.getStationId(), d.getStationId(), dist));
            } else {
                dao.update(new Route(existing.getRouteId(), o.getStationId(), d.getStationId(), dist));
            }
            ((Stage)txtDistance.getScene().getWindow()).close();
        } catch(Exception e) {
            AlertUtils.showError("Input Error", e.getMessage());
        }
    }
}