package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Client.TransactionListviewCellController;
import dev.sch.yourbank.Models.Transaction;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;

public class TransactionListviewCellFactory extends ListCell<Transaction> {
    @Override
    protected void updateItem(Transaction transaction, boolean empty) {
        super.updateItem(transaction, empty);
        if(empty){
            setText(null);
            setGraphic(null);
        }else {
            FXMLLoader  fxmlLoader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Client/TransactionListviewCell.fxml"));
            TransactionListviewCellController cellController = new TransactionListviewCellController(transaction);

            fxmlLoader.setController(cellController);

            setText(null);
            try {
                setGraphic(fxmlLoader.load());
            }catch (Exception e){
                e.printStackTrace();
            }
        }
    }
}
