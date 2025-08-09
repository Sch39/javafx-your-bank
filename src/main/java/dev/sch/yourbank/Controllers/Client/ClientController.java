package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {
    @FXML
    private BorderPane clientParent;

    @FXML
    private Button welcomeButton;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        Model.getInstance()
                .getViewFactory()
                .getSelectedClientMenuProperty()
                .addListener((observable, oldValue, newValue) -> {
                    clientParent.setCenter(newValue);
                });
    }
}
