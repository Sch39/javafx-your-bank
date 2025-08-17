package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Client;
import dev.sch.yourbank.Utils.CurrencyFormatter;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class DepositClientListviewCellController implements Initializable {
    public Label fNameLbl;
    public Label lNameLbl;
    public Label pAddressLbl;
    public Label chAccLbl;
    public Label svAccLbl;
    public CheckBox chAccCheckBox;
    public CheckBox svAccCheckBox;

    private final Client client;
    private final DepositController depositController;

    public DepositClientListviewCellController(Client client,  DepositController depositController) {
        this.client = client;
        this.depositController = depositController;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        fNameLbl.textProperty().bind(client.fNameProperty());
        lNameLbl.textProperty().bind(client.lNameProperty());
        pAddressLbl.textProperty().bind(client.payeeAddressProperty());
        chAccLbl.textProperty().bind(CurrencyFormatter.asRupiah(client.checkingAccountProperty().get().balanceProperty()));
        svAccLbl.textProperty().bind(CurrencyFormatter.asRupiah(client.savingAccountProperty().get().balanceProperty()));

        chAccCheckBox.setOnAction(event -> {
            if(chAccCheckBox.isSelected()) {
                depositController.depositChoiceBox.setValue(DepositController.AccountDepositType.CHECKING);
                svAccCheckBox.setSelected(false);
            }
        });
        svAccCheckBox.setOnAction(event -> {
            if(svAccCheckBox.isSelected()) {
                depositController.depositChoiceBox.setValue(DepositController.AccountDepositType.SAVING);
                chAccCheckBox.setSelected(false);
            }
        });
    }
}
