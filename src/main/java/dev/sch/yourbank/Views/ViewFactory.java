package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Client.ClientController;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ViewFactory {
    private AnchorPane dashboardView;
    private AnchorPane transactionView;
    private AnchorPane accountView;

    private final ObjectProperty<AnchorPane> selectedClientMenu = new SimpleObjectProperty<>();

    public AnchorPane getDashboardView() {
        if (dashboardView == null) {
            try{
                dashboardView = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/dev/sch/yourbank/Fxml/Client/Dashboard.fxml")));
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return dashboardView;
    }

    public AnchorPane getTransactionView() {
        if (transactionView == null) {
            try {
                transactionView = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Client/Transactions.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        return transactionView;
    }
    public AnchorPane getAccountView() {
        if (accountView == null) {
            try {
                accountView = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Client/Accounts.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        return accountView;
    }

    public void showLoginWindow() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Login.fxml"));
        createStage(loader);
    }

    public void showClientWindow() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Client/Client.fxml"));
        ClientController controller = new ClientController();
        loader.setController(controller);

        createStage(loader);
    }

    private void createStage(FXMLLoader loader) {
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }catch (Exception e){
            e.printStackTrace();
        }
        Stage stage = new Stage();
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();

    }

    public void closeStage(Stage stage) {
        stage.close();
    }

    public void setSelectedClientMenu(ClientMenuItem menuItem) {
        AnchorPane result = switch (menuItem) {
            case DASHBOARD -> getDashboardView();
            case TRANSACTIONS ->  getTransactionView();
            case ACCOUNTS ->  getAccountView();
        };
        this.selectedClientMenu.set(result);
    }

    public ObjectProperty<AnchorPane> getSelectedClientMenuProperty() {
        return this.selectedClientMenu;
    }

    public enum ClientMenuItem {
        DASHBOARD,
        TRANSACTIONS,
        ACCOUNTS;
    }
}
