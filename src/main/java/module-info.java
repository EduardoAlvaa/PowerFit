module cl.duoc.gimnasio_powerfit {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;

    opens cl.duoc.gimnasio_powerfit to javafx.fxml;
    opens cl.duoc.gimnasio_powerfit.controller to javafx.fxml;
    opens cl.duoc.gimnasio_powerfit.model to javafx.base, javafx.fxml;

    exports cl.duoc.gimnasio_powerfit;
    exports cl.duoc.gimnasio_powerfit.controller;
    exports cl.duoc.gimnasio_powerfit.model;
    exports cl.duoc.gimnasio_powerfit.repository;
    exports cl.duoc.gimnasio_powerfit.dao;
    exports cl.duoc.gimnasio_powerfit.utils;
}