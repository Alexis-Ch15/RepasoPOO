module org.example.repasop {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens org.example.repasop to javafx.fxml;
    exports org.example.repasop;
}