package com.example.railflowpro.controllers.dialogs;

import com.example.data.*;
import com.example.railflowpro.utils.AlertUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

public class DutyAssignmentFormController {
    @FXML private ComboBox<Schedule> cbSchedule;
    @FXML private ComboBox<Driver> cbDriver;
    @FXML private ComboBox<String> cbShift;

    private final DutyAssignmentDAO dao = new DutyAssignmentDAO();
    private DutyAssignment existing;

    @FXML
    public void initialize() {
        cbShift.getItems().addAll("Morning", "Evening", "Night");
        cbSchedule.getItems().addAll(new ScheduleDAO().getAll());
        cbDriver.getItems().addAll(new DriverDAO().getAll());

        cbSchedule.setConverter(new StringConverter<>() {
            public String toString(Schedule s) { return s == null ? "" : "Sch #" + s.getScheduleId() + " (" + s.getOriginStationName() + ")"; }
            public Schedule fromString(String s) { return null; }
        });

        cbDriver.setConverter(new StringConverter<>() {
            public String toString(Driver d) { return d == null ? "" : d.getName() + " (ID: " + d.getDriverId() + ")"; }
            public Driver fromString(String s) { return null; }
        });
    }

    public void setEntity(DutyAssignment da) {
        this.existing = da;
        if (da != null) {
            cbShift.setValue(da.getShiftType());
            cbSchedule.getItems().stream().filter(s -> s.getScheduleId() == da.getScheduleId()).findFirst().ifPresent(cbSchedule::setValue);
            cbDriver.getItems().stream().filter(d -> d.getDriverId() == da.getDriverId()).findFirst().ifPresent(cbDriver::setValue);
        }
    }

    @FXML
    private void handleSave() {
        try {
            DutyAssignment da = new DutyAssignment(cbSchedule.getValue().getScheduleId(), cbDriver.getValue().getDriverId(), cbShift.getValue());
            boolean success = (existing == null) ? dao.insert(da) : dao.update(da, existing.getScheduleId(), existing.getDriverId());

            if (success) ((Stage) cbShift.getScene().getWindow()).close();
            else AlertUtils.showError("DB Error", "Failed to save duty. Check for duplicates.");
        } catch (Exception e) { AlertUtils.showError("Input Error", "Please fill all fields."); }
    }
}