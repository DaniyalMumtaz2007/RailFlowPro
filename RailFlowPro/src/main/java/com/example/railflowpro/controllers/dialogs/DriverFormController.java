package com.example.railflowpro.controllers.dialogs;
import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
public class DriverFormController {
    // 1. Remove txtId from here
    @FXML
    private TextField txtName, txtLicense;
    @FXML
    private ComboBox<String> cbMedical;

    private DriverDAO dao = new DriverDAO();
    private Driver existing;

    @FXML
    public void initialize() {
        cbMedical.getItems().addAll("Fit", "Unfit");
    }

    public void setDriver(Driver d) {
        existing = d;
        if (d != null) {
            // 2. Remove the txtId.setText line
            txtName.setText(d.getName());
            txtLicense.setText(d.getLicenseNumber());
            cbMedical.setValue(d.getMedicalStatus());
        }
    }

    @FXML
    private void handleSave() {
        try {
            if (cbMedical.getValue() == null || txtName.getText().isEmpty()) {
                throw new Exception("Please fill in all required fields.");
            }

            if (existing == null) {
                // ADD MODE: Pass '0' - the DAO/Database will ignore this and auto-increment
                Driver newDriver = new Driver(0, txtName.getText(), txtLicense.getText(), cbMedical.getValue());
                dao.insert(newDriver);
            } else {
                // UPDATE MODE: Use the ID from the 'existing' object we stored earlier
                Driver updatedDriver = new Driver(existing.getDriverId(), txtName.getText(), txtLicense.getText(), cbMedical.getValue());
                dao.update(updatedDriver);
            }

            ((Stage) txtName.getScene().getWindow()).close();
        } catch (Exception e) {
            AlertUtils.showError("Operation Failed", e.getMessage());
        }
    }
}