package dev.sch.yourbank.Controllers.Client;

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

public class ClientController implements Initializable {
    @FXML
    private BorderPane clientParent;
    @FXML
    private ScrollPane clientCenterContainer;
    @FXML
    private ClientMenuController clientMenuController;
    private LoginController loginController;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance()
                .getViewFactory()
                .getSelectedClientMenuProperty()
                .addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        clientCenterContainer.setContent(newValue);
                        newValue.requestFocus();
                    }else {
                        System.out.println("client center not selected");
                    }
                });
        loginController = Model.getInstance()
                        .getViewFactory()
                                .getController(LoginController.class);
        clientMenuController.setOnLogoutRequest(()->{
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
    public ClientMenuController getClientMenuController() {
        return clientMenuController;
    }
}
