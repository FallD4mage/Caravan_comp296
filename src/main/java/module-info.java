module comp296.caravan {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.graphics;

    opens comp296.caravan.GraphicObject to javafx.fxml;
    exports comp296.caravan;
}
