package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Model;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class AdminController implements Initializable {
    private BorderPane adminParent;
    @FXML
    private ScrollPane adminCenterContainer;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance()
                .getViewFactory()
                .getSelectedAdminMenuProperty()
                .addListener((observable, oldValue, newValue) -> {
                    adminCenterContainer.setContent(newValue);
                    System.out.println("Admin Menu selected: "+newValue.getId());
                });
    }
}
