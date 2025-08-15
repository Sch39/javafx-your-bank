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
    @FXML
    private AdminMenuController adminMenuController;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance()
                .getViewFactory()
                .getSelectedAdminMenuProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        adminCenterContainer.setContent(newValue);
                        newValue.requestFocus();
                    }else {
                        System.out.println("admin center not selected");
                    }
                });
    }

    public AdminMenuController getAdminMenuController() {
        return adminMenuController;
    }
}
