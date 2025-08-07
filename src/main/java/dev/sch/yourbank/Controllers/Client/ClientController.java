package dev.sch.yourbank.Controllers.Client;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientController implements Initializable {
    @FXML
    private Label welcomeText;

    @FXML
    private Button welcomeButton;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        welcomeButton.getStyleClass().setAll("btn-lg", "btn-success");
    }
}
