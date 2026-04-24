module com.example.productivity_tracker_for_entrepreneurs {

    requires javafx.controls;
    requires javafx.fxml;

    // 🔥 TRÈS IMPORTANT
    opens com.example.productivity_tracker_for_entrepreneurs.controller to javafx.fxml;

    exports com.example.productivity_tracker_for_entrepreneurs;
}