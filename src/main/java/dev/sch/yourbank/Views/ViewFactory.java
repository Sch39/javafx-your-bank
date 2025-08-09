package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Controllers.Client.DashboardController;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Consumer;

public class ViewFactory {
    private AnchorPane dashboardView;
    private AnchorPane transactionView;

    private ObjectProperty<AnchorPane> selecteClientMenu = new SimpleObjectProperty<>();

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
        };
        this.selecteClientMenu.set(result);
    }

    public ObjectProperty<AnchorPane> getSelectedClientMenuProperty() {
        return this.selecteClientMenu;
    }

    public enum ClientMenuItem {
        DASHBOARD,
        TRANSACTIONS;
    }
}
