module com.example.practicdsharov {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    requires java.desktop;

    opens com.example.practicdsharov to javafx.fxml;
    exports com.example.practicdsharov;

    opens com.example.practicdsharov.Controller to javafx.fxml;
    exports com.example.practicdsharov.Controller;

    opens com.example.practicdsharov.Controller.Admin to javafx.fxml;

    opens com.example.practicdsharov.Entities to javafx.base;
    opens com.example.practicdsharov.Controller.Admin.ModalControllers to javafx.fxml;

    opens com.example.practicdsharov.Controller.Teacher to javafx.fxml;

    opens com.example.practicdsharov.Controller.Student to javafx.fxml;
}
