package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;

public class TrainUnitFormController {
    // 1. Change TextField to DatePicker and match the fx:id from your FXML
    @FXML private DatePicker dpCommission;
    @FXML private ComboBox<String> cbModelId, cbStatus;

    private final TrainUnitDAO dao = new TrainUnitDAO();
    private TrainUnit existing;

    public void setEntity(TrainUnit tu) {
        this.existing = tu;
        if (tu != null) {
            cbModelId.setValue(tu.getModelId());
            cbStatus.setValue(tu.getStatus());

            // 2. Convert String from DB to LocalDate for the DatePicker
            if (tu.getCommissionDate() != null && !tu.getCommissionDate().isEmpty()) {
                dpCommission.setValue(LocalDate.parse(tu.getCommissionDate()));
            }
        }
    }

    @FXML
    private void handleSave() {
        try {
            // 3. Get value from DatePicker
            String dateStr = (dpCommission.getValue() != null)
                    ? dpCommission.getValue().toString()
                    : "";

            TrainUnit tu = new TrainUnit(
                    existing == null ? 0 : existing.getSerialNumber(),
                    cbModelId.getValue(),
                    cbStatus.getValue(),
                    dateStr
            );

            boolean success = (existing == null) ? dao.insert(tu) : dao.update(tu);
            if (success) ((Stage) dpCommission.getScene().getWindow()).close();
        } catch (Exception e) {
            AlertUtils.showError("Input Error", "Please ensure all fields are filled.");
        }
    }
}