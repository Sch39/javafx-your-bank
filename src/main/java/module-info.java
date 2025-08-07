module dev.sch.yourbank {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;

    opens dev.sch.yourbank to javafx.fxml;
    exports dev.sch.yourbank;
}