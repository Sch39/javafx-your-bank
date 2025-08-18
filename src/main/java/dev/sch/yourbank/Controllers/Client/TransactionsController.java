package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Models.Transaction;
import dev.sch.yourbank.Views.TransactionListviewCellFactory;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionsController implements Initializable {
    public ListView<Transaction> transactionListview;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        transactionListview.setItems(Model.getInstance().getAllTransactions());
        transactionListview.setCellFactory(c->new TransactionListviewCellFactory());
    }
}
