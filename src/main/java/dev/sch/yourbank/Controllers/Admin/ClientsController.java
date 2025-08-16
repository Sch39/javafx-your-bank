package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Models.Client;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.ClientListviewCellFactory;
import javafx.fxml.Initializable;
import javafx.scene.control.ListView;

import java.net.URL;
import java.util.ResourceBundle;

public class ClientsController implements Initializable {
    public ListView<Client> clientsListView;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        initData();
        clientsListView.setItems(Model.getInstance().getClients());
        Model.getInstance().getClients().forEach(client -> {
            System.out.println("saving client " + client.savingAccountProperty().get());
            System.out.println("checking client " + client.checkingAccountProperty().get());
        });
        clientsListView.setCellFactory(c->new ClientListviewCellFactory());
    }

    private void initData(){
            Model.getInstance().refreshClients();
    }
}
