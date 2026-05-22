package com.example.railflowpro.controllers.dialogs;

import com.example.data.TrainModel;
import com.example.data.TrainModelDAO;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class TrainModelFormController {
    @FXML private TextField txtId, txtManufacturer, txtFuel, txtSpeed;
    @FXML private ComboBox<String> cbEngine;

    private final TrainModelDAO dao = new TrainModelDAO();
    private TrainModel existing;

    @FXML
    public void initialize() {
        cbEngine.getItems().addAll("Diesel", "Electric", "Hybrid", "Steam");
    }

    public void setEntity(TrainModel tm) {
        this.existing = tm;
        if (tm != null) {
            txtId.setText(tm.getModelId());
            txtId.setDisable(true); // ID is primary key and formatted
            txtManufacturer.setText(tm.getManufacturer());
            cbEngine.setValue(tm.getEngineType());
            txtFuel.setText(String.valueOf(tm.getFuelCapacity()));
            txtSpeed.setText(String.valueOf(tm.getMaxSpeed()));
        }
    }

    @FXML
    private void handleSave() {
        try {
            String id = txtId.getText();
            // Basic validation for the ID format required by DDL
            if (!id.matches("^[A-Z]{3}-[0-9]{3}-[0-9]{4}$")) {
                throw new Exception("ID must follow format: AAA-000-0000");
            }

            TrainModel tm = new TrainModel(
                    id,
                    txtManufacturer.getText(),
                    cbEngine.getValue(),
                    Double.parseDouble(txtFuel.getText()),
                    Double.parseDouble(txtSpeed.getText())
            );

            boolean success = (existing == null) ? dao.insert(tm) : dao.update(tm);
            if (success) ((Stage) txtId.getScene().getWindow()).close();
            else AlertUtils.showError("DB Error", "Failed to save model.");
        } catch (NumberFormatException e) {
            AlertUtils.showError("Input Error", "Fuel and Speed must be numeric.");
        } catch (Exception e) {
            AlertUtils.showError("Input Error", e.getMessage());
        }
    }
}