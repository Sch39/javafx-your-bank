package dev.sch.yourbank.Controllers.Client;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Models.Transaction;
import dev.sch.yourbank.Utils.CurrencyFormatter;
import javafx.beans.binding.Bindings;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.kordamp.ikonli.javafx.FontIcon;

import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;

public class TransactionListviewCellController implements Initializable {
    public FontIcon transactionIcon;
    public Label dateLabel;
    public Label senderLabel;
    public Label receiverLabel;
    public Label amountLabel;
    public AnchorPane transactionCell;

    private final Transaction transaction;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd MMM yyyy, HH:mm", Locale.of("id", "ID"));

   public TransactionListviewCellController(Transaction transaction) {
        this.transaction = transaction;
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        dateLabel.textProperty().bind(
                Bindings.createStringBinding(
                        () -> {
                            LocalDateTime date = transaction.getDateProperty().get();
                            return (date != null) ? date.format(DATE_FORMATTER) : "";
                        },
                        transaction.getDateProperty()
                )
        );
       senderLabel.textProperty().bind(transaction.getSenderProperty());
       receiverLabel.textProperty().bind(transaction.getReceiverProperty());

        String currentPayee = Model.getInstance().getClient().payeeAddressProperty().get();

        if (transaction.getSenderProperty().get().equals(currentPayee)) {
            amountLabel.textProperty().bind(Bindings.concat("-").concat(CurrencyFormatter.asRupiah(transaction.getAmountProperty())));

            transactionIcon.setIconLiteral("fas-arrow-up");
            transactionCell.getStyleClass().clear();
            transactionCell.getStyleClass().addAll("transaction-cell", "debit");
        }
        else if (transaction.getReceiverProperty().get().equals(currentPayee)) {
            amountLabel.textProperty().bind(Bindings.concat("+").concat(CurrencyFormatter.asRupiah(transaction.getAmountProperty())));

            transactionIcon.setIconLiteral("fas-arrow-down");
            transactionCell.getStyleClass().addAll("transaction-cell", "credit");

        }
    }
}
