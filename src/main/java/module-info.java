module com.espoch.arbolgeneral {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;

    opens ec.edu.espoch.ejemploarbolbinario to javafx.fxml;

    exports ec.edu.espoch.ejemploarbolbinario;
}
