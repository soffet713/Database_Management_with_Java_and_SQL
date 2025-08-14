module org.javagui {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.base;
    requires transitive javafx.graphics;

    opens org.javagui to javafx.fxml;
    exports org.javagui;
}
