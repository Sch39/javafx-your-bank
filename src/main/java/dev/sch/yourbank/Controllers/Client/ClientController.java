package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.ViewFactory;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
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
    }
    public ClientMenuController getClientMenuController() {
        return clientMenuController;
    }
}
