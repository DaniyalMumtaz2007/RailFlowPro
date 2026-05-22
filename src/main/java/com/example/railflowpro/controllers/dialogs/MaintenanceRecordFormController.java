package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class MaintenanceRecordFormController {
    @FXML private ComboBox<Integer> cbSerialNumber;
    @FXML private TextField txtDate, txtDuration, txtCost;
    private MaintenanceRecordDAO dao = new MaintenanceRecordDAO();

    @FXML
    public void initialize() {
        // Mocking TrainUnit list - replace with new TrainUnitDAO().getAll() if available
        // cbSerialNumber.getItems().addAll(trainUnitIds);
    }

    @FXML
    private void handleSave() {
        try {
            MaintenanceRecord record = new MaintenanceRecord(
                    0, // ID handled by DB
                    cbSerialNumber.getValue(),
                    txtDate.getText(),
                    Double.parseDouble(txtDuration.getText()),
                    Double.parseDouble(txtCost.getText())
            );
            dao.insert(record);
            closeStage();
        } catch (Exception e) {
            AlertUtils.showError("Input Error", "Please verify all fields are correct.");
        }
    }

    @FXML private void handleCancel() { closeStage(); }
    private void closeStage() { ((Stage) txtDate.getScene().getWindow()).close(); }
}