package com.example.railflowpro.controllers.dialogs;
import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
public class DriverFormController {
    @FXML
    private TextField txtId, txtName, txtLicense;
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
            txtId.setText(String.valueOf(d.getDriverId()));
            txtId.setDisable(true);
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
                // ADD MODE: The '0' is a placeholder.
                // The DAO insert SQL should skip the ID column entirely.
                Driver newDriver = new Driver(0, txtName.getText(), txtLicense.getText(), cbMedical.getValue());
                dao.insert(newDriver);
            } else {
                // UPDATE MODE: Use the existing driver's actual ID
                Driver updatedDriver = new Driver(existing.getDriverId(), txtName.getText(), txtLicense.getText(), cbMedical.getValue());
                dao.update(updatedDriver);
            }

            ((Stage) txtName.getScene().getWindow()).close();

        } catch (Exception e) {
            AlertUtils.showError("Operation Failed", e.getMessage());
        }
    }
}