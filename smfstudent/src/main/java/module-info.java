module junhui.seven {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;
    requires javafx.graphics;

    opens junhui.seven to javafx.fxml;
    exports junhui.seven;
}
