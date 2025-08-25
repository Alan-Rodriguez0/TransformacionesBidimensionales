module com.jeduardsystems.transformacionesbidimensionales {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.jeduardsystems.transformacionesbidimensionales to javafx.fxml;
    exports com.jeduardsystems.transformacionesbidimensionales;
}