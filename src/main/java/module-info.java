module dev.sch.yourbank {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
//    ikon-li
    requires org.kordamp.ikonli.core;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.ikonli.fontawesome6;
    requires jbcrypt;

    opens dev.sch.yourbank to javafx.fxml;
    opens dev.sch.yourbank.Controllers to javafx.fxml;
    opens dev.sch.yourbank.Controllers.Client to javafx.fxml;
    opens dev.sch.yourbank.Controllers.Admin to javafx.fxml;
    opens dev.sch.yourbank.components to javafx.fxml;

    exports dev.sch.yourbank;
    exports dev.sch.yourbank.Controllers;
    exports dev.sch.yourbank.Controllers.Client;
    exports dev.sch.yourbank.Controllers.Admin;
    exports dev.sch.yourbank.Models;
    exports dev.sch.yourbank.Views;
    exports dev.sch.yourbank.components;
}