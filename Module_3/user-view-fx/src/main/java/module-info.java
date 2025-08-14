module org.practice {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;
    requires javafx.base;

    opens org.practice to javafx.fxml;
    exports org.practice;
}
