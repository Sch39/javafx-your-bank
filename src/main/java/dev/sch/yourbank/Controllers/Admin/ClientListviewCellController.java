package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Client;
import dev.sch.yourbank.Utils.CurrencyFormatter;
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
    public Label svAccLbl;
    public Label dateLbl;
    public Button deleteBtn;

    private final Client client;

    public ClientListviewCellController(Client client) {
        this.client = client;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fNameLbl.textProperty().bind(client.fNameProperty());
        lNameLbl.textProperty().bind(client.lNameProperty());
        pAddressLbl.textProperty().bind(client.payeeAddressProperty());
        chAccLbl.textProperty().bind(CurrencyFormatter.asRupiah(client.checkingAccountProperty().get().balanceProperty()));
        svAccLbl.textProperty().bind(CurrencyFormatter.asRupiah(client.checkingAccountProperty().get().balanceProperty()));
        dateLbl.textProperty().bind(client.dateCreatedProperty().asString());
    }
}
