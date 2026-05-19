module com.mycompany.labtask6 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.labtask6 to javafx.fxml;
    exports com.mycompany.labtask6;
}
