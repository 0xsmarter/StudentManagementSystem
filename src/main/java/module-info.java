module com.studentmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.studentmanagementsystem to javafx.fxml;
    opens com.studentmanagementsystem.controller to javafx.fxml;
    exports com.studentmanagementsystem;
}