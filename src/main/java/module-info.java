module org.example.solcelleprojekt {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.example.solcelleprojekt to javafx.fxml;
    exports org.example.solcelleprojekt;
}