package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Admin.ClientListviewCellController;
import dev.sch.yourbank.Controllers.Admin.DepositClientListviewCellController;
import dev.sch.yourbank.Controllers.Admin.DepositController;
import dev.sch.yourbank.Models.Client;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;

import java.io.IOException;

public class DepositClientListviewCellFactory extends ListCell<Client> {
    private final DepositController depositController;
    public  DepositClientListviewCellFactory(DepositController depositController) {
        this.depositController = depositController;
    }
    @Override
    protected void updateItem(Client client, boolean empty) {
        super.updateItem(client, empty);

        if (empty){
            setText(null);
            setGraphic(null);
        }else {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/DepositClientListviewCell.fxml"));
            DepositClientListviewCellController controller = new DepositClientListviewCellController(client, depositController);

            fxmlLoader.setController(controller);
            setText(null);
            try {
                setGraphic(fxmlLoader.load());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
