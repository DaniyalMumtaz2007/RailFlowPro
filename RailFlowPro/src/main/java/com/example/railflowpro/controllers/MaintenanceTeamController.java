package com.example.railflowpro.controllers;

import com.example.data.MaintenanceTeam;
import com.example.data.MaintenanceTeamDAO;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import java.util.List;

public class MaintenanceTeamController {

    @FXML private TableView<MaintenanceTeam> maintenanceTeamTable;
    @FXML private TableColumn<MaintenanceTeam, Integer> colRecordId;
    @FXML private TableColumn<MaintenanceTeam, Integer> colStaffId;
    @FXML private TableColumn<MaintenanceTeam, String> colStaffName;
    @FXML private TableColumn<MaintenanceTeam, String> colRole;

    @FXML private Button btnAdd;
    @FXML private Button btnRemove;

    private MaintenanceTeamDAO maintenanceTeamDao = new MaintenanceTeamDAO();

    @FXML
    public void initialize() {
        colRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        colStaffId.setCellValueFactory(new PropertyValueFactory<>("staffId"));
        colStaffName.setCellValueFactory(new PropertyValueFactory<>("staffName"));
        colRole.setCellValueFactory(new PropertyValueFactory<>("role"));

        refreshTable();
    }

    public void refreshTable() {
        List<MaintenanceTeam> teams = maintenanceTeamDao.getAll();
        ObservableList<MaintenanceTeam> data = FXCollections.observableArrayList(teams);
        maintenanceTeamTable.setItems(data);
    }

    @FXML
    private void handleAdd() {
        System.out.println("Add button clicked");
    }

    @FXML
    private void handleRemove() {
        MaintenanceTeam selected = maintenanceTeamTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            maintenanceTeamDao.delete(selected.getRecordId(), selected.getStaffId());
            refreshTable();
        } else {
            System.out.println("No team record selected for deletion.");
        }
    }
}
