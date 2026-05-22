package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class TrainUnitFormController {
    @FXML private TextField txtSerial, txtDate;
    @FXML private ComboBox<String> cbModelId, cbStatus;

    private final TrainUnitDAO dao = new TrainUnitDAO();
    private TrainUnit existing;

    @FXML
    public void initialize() {
        cbStatus.getItems().addAll("Active", "Repair", "Retired");
        // Populate Model IDs from database
        new TrainModelDAO().getAll().forEach(m -> cbModelId.getItems().add(m.getModelId()));
    }

    public void setEntity(TrainUnit tu) {
        this.existing = tu;
        if (tu != null) {
            txtSerial.setText(String.valueOf(tu.getSerialNumber()));
            txtSerial.setDisable(true);
            cbModelId.setValue(tu.getModelId());
            cbStatus.setValue(tu.getStatus());
            txtDate.setText(tu.getCommissionDate());
        }
    }

    @FXML
    private void handleSave() {
        try {
            TrainUnit tu = new TrainUnit(
                    existing == null ? 0 : Integer.parseInt(txtSerial.getText()),
                    cbModelId.getValue(),
                    cbStatus.getValue(),
                    txtDate.getText()
            );

            boolean success = (existing == null) ? dao.insert(tu) : dao.update(tu);
            if (success) ((Stage) txtDate.getScene().getWindow()).close();
            else AlertUtils.showError("DB Error", "Failed to save train unit.");
        } catch (Exception e) {
            AlertUtils.showError("Input Error", "Check your inputs. Date format: YYYY-MM-DD");
        }
    }
}