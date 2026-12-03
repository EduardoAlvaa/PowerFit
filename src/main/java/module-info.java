module cl.duoc.powerfit_examen {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    opens cl.duoc.powerfit_examen to javafx.fxml;
    exports cl.duoc.powerfit_examen;
    exports cl.duoc.powerfit_examen.controller;
    opens cl.duoc.powerfit_examen.controller to javafx.fxml;
}