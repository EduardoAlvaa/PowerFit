module cl.duoc.gimnasio_powerfit {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    opens cl.duoc.gimnasio_powerfit to javafx.fxml;
    exports cl.duoc.gimnasio_powerfit;
    exports cl.duoc.gimnasio_powerfit.controller;
    opens cl.duoc.gimnasio_powerfit.controller to javafx.fxml;
}