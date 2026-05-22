package com.example.railflowpro.controllers;
import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.MaintenanceStaffFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
public class MaintenanceStaffController {
    @FXML private TableView<MaintenanceStaff> maintenanceStaffTable;
    @FXML private TableColumn<MaintenanceStaff, Integer> colStaffId, colSpecializationId;
    @FXML private TableColumn<MaintenanceStaff, String> colName, colSpecializationName, colCertificationLevel;
    private MaintenanceStaffDAO dao = new MaintenanceStaffDAO();
    @FXML public void initialize() {
        colStaffId.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSpecializationId.setCellValueFactory(new PropertyValueFactory<>("specializationId"));
        colSpecializationName.setCellValueFactory(new PropertyValueFactory<>("specializationName"));
        colCertificationLevel.setCellValueFactory(new PropertyValueFactory<>("certificationLevel"));
        refreshTable();
    }
    public void refreshTable() { maintenanceStaffTable.setItems(FXCollections.observableArrayList(dao.getAll())); }
    @FXML private void handleAdd() { openForm(null); }
    @FXML private void handleUpdate() {
        MaintenanceStaff s = maintenanceStaffTable.getSelectionModel().getSelectedItem();
        if(s != null) openForm(s); else AlertUtils.showError("Selection Error", "Please select a record.");
    }
    @FXML private void handleRemove() {
        MaintenanceStaff s = maintenanceStaffTable.getSelectionModel().getSelectedItem();
        if(s != null) { dao.delete(s.getStaffId()); refreshTable(); }
    }
    private void openForm(MaintenanceStaff s) {
        try {
            FXMLLoader l = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/maintenancestaff-form.fxml"));
            Stage st = new Stage(); st.setScene(new Scene(l.load()));
            ((MaintenanceStaffFormController)l.getController()).setStaff(s);
            st.showAndWait(); refreshTable();
        } catch(Exception e) { e.printStackTrace(); }
    }
}