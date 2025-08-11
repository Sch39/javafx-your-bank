package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Client;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientListviewCellController implements Initializable {
    public Label fNameLbl;
    public Label lNameLbl;
    public Label pAddressLbl;
    public Label chAccLbl;
    public Label dateLbl;
    public Button deleteBtn;
    public Label svAccLbl;

    private final Client client;

    public ClientListviewCellController(Client client) {
        this.client = client;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
