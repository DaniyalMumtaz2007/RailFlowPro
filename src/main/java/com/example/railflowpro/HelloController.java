package com.example.railflowpro;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.util.Duration;
import java.io.IOException;

public class HelloController {

    @FXML private AnchorPane contentArea; // Ensure this fx:id exists in your dashboard FXML

    private void loadView(String fxmlFile) {
        try {
            // 1. Point to your views folder correctly
            FXMLLoader loader = new FXMLLoader(getClass().getResource("views/" + fxmlFile));

            // 2. Load the node once
            Node node = loader.load();

            // 3. Apply the dynamic animations we discussed
            animateView(node);

            // 4. Anchor it so it fills the screen properly
            AnchorPane.setTopAnchor(node, 0.0);
            AnchorPane.setBottomAnchor(node, 0.0);
            AnchorPane.setLeftAnchor(node, 0.0);
            AnchorPane.setRightAnchor(node, 0.0);

            // 5. Clear old view and set the new one
            contentArea.getChildren().setAll(node);

        } catch (IOException e) {
            System.err.println("Could not load FXML: " + fxmlFile);
            e.printStackTrace();
        }
    }

    private void animateView(Node view) {
        // Fade in from transparent
        FadeTransition ft = new FadeTransition(Duration.millis(400), view);
        ft.setFromValue(0.0);
        ft.setToValue(1.0);

        // Slide in slightly from the right (X=20 to X=0)
        TranslateTransition tt = new TranslateTransition(Duration.millis(400), view);
        tt.setFromX(20);
        tt.setToX(0);

        // Run both at the same time
        ParallelTransition pt = new ParallelTransition(ft, tt);
        pt.play();
    }

    // --- Button Event Handlers ---
    @FXML void onStationsClick() { loadView("stations-view.fxml"); }
    @FXML void onDriversClick() { loadView("drivers-view.fxml"); }
    @FXML void onRoutesClick() { loadView("routes-view.fxml"); }
    @FXML void onTrainUnitsClick() { loadView("trainunits-view.fxml"); }
    @FXML void onTrainModelsClick() { loadView("trainmodels-view.fxml"); }
    @FXML void onSpecializationsClick() { loadView("specialization-view.fxml"); }
    @FXML void onMaintenanceStaffClick() { loadView("maintenancestaff-view.fxml"); }
    @FXML void onMaintenanceTeamClick() { loadView("maintenanceteam-view.fxml"); }
    @FXML void onDutyAssignmentsClick() { loadView("dutyassignments-view.fxml"); }
    @FXML void onMaintenanceRecordsClick() { loadView("maintenancerecords-view.fxml"); }
    @FXML void onSchedulesClick() { loadView("schedules-view.fxml"); }
}