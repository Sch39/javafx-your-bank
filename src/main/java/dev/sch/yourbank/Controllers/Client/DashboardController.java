package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Models.Transaction;
import dev.sch.yourbank.Utils.CurrencyFormatter;
import dev.sch.yourbank.Views.TransactionListviewCellFactory;
import javafx.beans.binding.Bindings;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.text.Text;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {
    public Label dateLabel;
    public Label checkingAccNumber;
    public Label checkingBalance;
    public Label savingsAccNumber;
    public Label savingsBalance;
    public Label incomeLabel;
    public Label expensesLabel;
    public ListView<Transaction> transactionListView;
    public TextField payeeAddressField;
    public TextField amountField;
    public TextArea messageArea;
    public Button sendMoneyButton;
    public Text welcomeText;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        bind();
    }

    public void bind() {
        dateLabel.setText("Today, " + LocalDate.now());

        // Checking Account
        checkingAccNumber.textProperty().bind(
                Bindings.selectString(Model.getInstance().clientProperty(), "checkingAccount", "accountNumber")
        );
        checkingBalance.textProperty().bind(
                CurrencyFormatter.asRupiah(
                        Bindings.select(Model.getInstance().clientProperty(), "checkingAccount", "balance")
                )
        );

        // Saving Account
        savingsAccNumber.textProperty().bind(
                Bindings.selectString(Model.getInstance().clientProperty(), "savingAccount", "accountNumber")
        );
        savingsBalance.textProperty().bind(
                CurrencyFormatter.asRupiah(
                        Bindings.select(Model.getInstance().clientProperty(), "savingAccount", "balance")
                )
        );

        // Welcome text
        welcomeText.textProperty().bind(
                Bindings.concat("Hi, ").concat(
                        Bindings.selectString(Model.getInstance().clientProperty(), "fName")
                )
        );

        transactionListView.setItems(Model.getInstance().getLatestTransactions());
        transactionListView.setCellFactory(c->new TransactionListviewCellFactory());
    }

}
