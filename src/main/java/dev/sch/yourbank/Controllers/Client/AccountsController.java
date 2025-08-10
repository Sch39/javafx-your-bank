package dev.sch.yourbank.Controllers.Client;

import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class AccountsController implements Initializable {
    public Label checkingAccountNumber;
    public Label checkingTransactionLimit;
    public Label checkingDateCreated;
    public Label checkingBalance;
    public Label savingsAccountNumber;
    public Label savingsWithdrawalLimit;
    public Label savingsDateCreated;
    public Label savingsBalance;
    public TextField transferToSavingsAmount;
    public Button btnTransferToSavings;
    public TextField transferToCheckingAmount;
    public Button btnTransferToChecking;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
