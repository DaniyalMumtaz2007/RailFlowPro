package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class StationFormController {
    @FXML private TextField txtId, txtName, txtCity, txtPlatforms;
    private final StationDAO dao = new StationDAO();
    private Station existing;

    public void setEntity(Station s) {
        this.existing = s;
        if (s != null) {
            txtId.setText(String.valueOf(s.getStationId()));
            txtName.setText(s.getStationName());
            txtCity.setText(s.getCity());
            txtPlatforms.setText(String.valueOf(s.getPlatforms()));
            txtId.setDisable(true);
        }
    }

    @FXML
    private void handleSave() {
        try {
            Station s = new Station(
                    existing == null ? 0 : Integer.parseInt(txtId.getText()),
                    txtName.getText(),
                    txtCity.getText(),
                    Integer.parseInt(txtPlatforms.getText())
            );
            boolean success = (existing == null) ? dao.insert(s) : dao.update(s);
            if (success) ((Stage) txtName.getScene().getWindow()).close();
        } catch (Exception e) { AlertUtils.showError("Input Error", "Check fields."); }
    }
}