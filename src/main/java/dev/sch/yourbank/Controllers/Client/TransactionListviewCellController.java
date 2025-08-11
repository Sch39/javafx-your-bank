package dev.sch.yourbank.Controllers.Client;

import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import org.kordamp.ikonli.javafx.FontIcon;

import java.net.URL;
import java.util.ResourceBundle;

public class TransactionListviewCellController implements Initializable {
    public FontIcon transactionIcon;
    public Label dateLabel;
    public Label senderLabel;
    public Label receiverLabel;
    public Label amountLabel;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
