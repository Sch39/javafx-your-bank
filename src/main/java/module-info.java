module dev.sch.yourbank {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens dev.sch.yourbank to javafx.fxml;
    opens dev.sch.yourbank.Controllers.Client to javafx.fxml;

    exports dev.sch.yourbank;
    exports dev.sch.yourbank.Controllers.Client;
}