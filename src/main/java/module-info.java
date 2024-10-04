module com.etslab.creditcardformapplication {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens com.etslab.creditcardformapplication to javafx.fxml;
    exports com.etslab.creditcardformapplication;
    exports com.etslab.creditcardformapplication.Implementation;
    opens com.etslab.creditcardformapplication.Implementation to javafx.fxml;
}