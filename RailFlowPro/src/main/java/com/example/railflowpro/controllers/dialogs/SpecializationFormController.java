package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class SpecializationFormController {
    @FXML private TextField txtName; // Removed txtId as it's Auto-Increment
    @FXML private ComboBox<String> cbGrade;

    private SpecializationDAO dao = new SpecializationDAO();
    private Specialization existing;

    @FXML
    public void initialize() {
        cbGrade.getItems().addAll("BPS-5","BPS-10","BPS-11","BPS-12","BPS-14","BPS-16");
    }

    public void setSpecialization(Specialization s) {
        existing = s;
        if(s != null) {
            txtName.setText(s.getSpecializationName());
            cbGrade.setValue(s.getSalaryGrade());
        }
    }

    @FXML
    private void handleSave() {
        try {
            if(cbGrade.getValue() == null || txtName.getText().isEmpty())
                throw new Exception("Please fill all fields");

            if(existing == null) {
                // Add Mode: ID is 0, DB handles Auto-Increment
                dao.insert(new Specialization(0, txtName.getText(), cbGrade.getValue()));
            } else {
                // Update Mode: Use existing ID
                dao.update(new Specialization(existing.getSpecializationId(), txtName.getText(), cbGrade.getValue()));
            }
            ((Stage)txtName.getScene().getWindow()).close();
        } catch(Exception e) {
            AlertUtils.showError("Input Error", e.getMessage());
        }
    }
}