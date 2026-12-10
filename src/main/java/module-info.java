
    module cl.duoc.estudiomusicalvyl_sound {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.estudiomusicalvyl_sound to javafx.fxml;
    opens cl.duoc.estudiomusicalvyl_sound.controller to javafx.fxml;
    opens cl.duoc.estudiomusicalvyl_sound.model to javafx.base;

    exports cl.duoc.estudiomusicalvyl_sound;
}
