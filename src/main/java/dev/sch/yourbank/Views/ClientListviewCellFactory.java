package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Admin.ClientListviewCellController;
import dev.sch.yourbank.Models.Client;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.ListCell;

import java.io.IOException;

public class ClientListviewCellFactory  extends ListCell<Client> {
    @Override
    protected void updateItem(Client client, boolean empty) {
        super.updateItem(client, empty);

        if (empty){
            setText(null);
            setGraphic(null);
        }else {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/ClientListviewCell.fxml"));
            ClientListviewCellController controller = new ClientListviewCellController(client);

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
