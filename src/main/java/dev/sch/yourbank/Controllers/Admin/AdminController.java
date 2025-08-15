package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Controllers.LoginController;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Utils.UIHelpers;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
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
    private LoginController loginController;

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

        loginController = Model.getInstance()
                .getViewFactory()
                .getController(LoginController.class);

        adminMenuController.setOnLogoutRequest(()->{
            if (loginController != null) {
                Label loginMessage = loginController
                        .loginMessageProperty();
                UIHelpers.showStatusWithDelay(loginMessage, "Successfully logout",
                        2.5,
                        label -> {
                            label.getStyleClass().remove("label-danger");
                            label.getStyleClass().add("label-success");
                        },
                        label -> {
                            label.getStyleClass().remove("label-success");
                        });
            }else {
                System.out.println("loginController is null");
            }
        });
    }

    public AdminMenuController getAdminMenuController() {
        return adminMenuController;
    }
}
