module com.example.railflowpro {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;
    requires org.controlsfx.controls;

    // 1. For the main App and HelloController
    opens com.example.railflowpro to javafx.fxml;
    exports com.example.railflowpro;

    // 2. For your DAOs and Models (Image 1 shows they are here)
    // THIS IS CRITICAL: TableView needs to "open" this to see your data
    opens com.example.data to javafx.base, javafx.fxml;
    exports com.example.data;

    // 3. For your Main View Controllers
    opens com.example.railflowpro.controllers to javafx.fxml;
    exports com.example.railflowpro.controllers;

    // 4. For your Add/Update Dialog Controllers
    opens com.example.railflowpro.controllers.dialogs to javafx.fxml;
    exports com.example.railflowpro.controllers.dialogs;

    // 5. For the models folder (plural)
    // If Station.java is the only file here, make sure Step 1 is done!
    opens com.example.railflowpro.models to javafx.base, javafx.fxml;
    exports com.example.railflowpro.models;

    // 6. For Utils
    opens com.example.railflowpro.utils to javafx.fxml;
    exports com.example.railflowpro.utils;
}