package com.example.railflowpro.controllers;
import com.example.data.*;
import com.example.railflowpro.controllers.dialogs.SpecializationFormController;
import com.example.railflowpro.utils.AlertUtils;
import javafx.collections.FXCollections;
import javafx.fxml.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
public class SpecializationController {
    @FXML private TableView<Specialization> specializationTable;
    @FXML private TableColumn<Specialization, Integer> colSpecializationId;
    @FXML private TableColumn<Specialization, String> colSpecializationName, colSalaryGrade;
    private SpecializationDAO dao = new SpecializationDAO();
    @FXML public void initialize() {
        colSpecializationId.setCellValueFactory(new PropertyValueFactory<>("specializationId"));
        colSpecializationName.setCellValueFactory(new PropertyValueFactory<>("specializationName"));
        colSalaryGrade.setCellValueFactory(new PropertyValueFactory<>("salaryGrade"));
        refreshTable();
    }
    public void refreshTable() { specializationTable.setItems(FXCollections.observableArrayList(dao.getAll())); }
    @FXML private void handleAdd() { openForm(null); }
    @FXML private void handleUpdate() {
        Specialization s = specializationTable.getSelectionModel().getSelectedItem();
        if(s != null) openForm(s); else AlertUtils.showError("Selection Error", "Please select a record.");
    }
    @FXML private void handleRemove() {
        Specialization s = specializationTable.getSelectionModel().getSelectedItem();
        if(s != null) { dao.delete(s.getSpecializationId()); refreshTable(); }
    }
    private void openForm(Specialization s) {
        try {
            FXMLLoader l = new FXMLLoader(getClass().getResource("/com/example/railflowpro/ui/specialization-form.fxml"));
            Stage st = new Stage(); st.setScene(new Scene(l.load()));
            ((SpecializationFormController)l.getController()).setSpecialization(s);
            st.showAndWait(); refreshTable();
        } catch(Exception e) { e.printStackTrace(); }
    }
}