package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class MaintenanceStaffFormController {
    @FXML private TextField txtName;
    @FXML private ComboBox<Specialization> cbSpec;
    @FXML private ComboBox<String> cbCert;

    private MaintenanceStaffDAO dao = new MaintenanceStaffDAO();
    private MaintenanceStaff existing;

    @FXML
    public void initialize() {
        cbSpec.getItems().addAll(new SpecializationDAO().getAll());
        cbSpec.setConverter(new StringConverter<Specialization>() {
            public String toString(Specialization s) { return s == null ? "" : s.getSpecializationName(); }
            public Specialization fromString(String st) { return null; }
        });
        cbCert.getItems().addAll("Basic", "Intermediate", "Advanced");
    }

    public void setStaff(MaintenanceStaff ms) {
        existing = ms;
        if(ms != null) {
            txtName.setText(ms.getName());
            cbSpec.getItems().stream()
                    .filter(s -> s.getSpecializationId() == ms.getSpecializationId())
                    .findFirst().ifPresent(cbSpec::setValue);
            cbCert.setValue(ms.getCertificationLevel());
        }
    }

    @FXML
    private void handleSave() {
        try {
            if(cbSpec.getValue() == null || cbCert.getValue() == null || txtName.getText().isEmpty())
                throw new Exception("Fill all fields");

            int specId = cbSpec.getValue().getSpecializationId();

            if(existing == null) {
                dao.insert(new MaintenanceStaff(0, txtName.getText(), specId, cbCert.getValue()));
            } else {
                dao.update(new MaintenanceStaff(existing.getStaffId(), txtName.getText(), specId, cbCert.getValue()));
            }
            ((Stage)txtName.getScene().getWindow()).close();
        } catch(Exception e) {
            AlertUtils.showError("Input Error", e.getMessage());
        }
    }
}