package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Admin.AdminController;
import dev.sch.yourbank.Controllers.Client.ClientController;
import dev.sch.yourbank.Controllers.SplashController;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.util.Objects;

public class ViewFactory {
//    client
    private AnchorPane dashboardView;
    private AnchorPane transactionView;
    private AnchorPane accountView;
    private final ObjectProperty<AnchorPane> selectedClientMenu = new SimpleObjectProperty<>();

//    admin
    private AnchorPane createClientView;
    private AnchorPane clientsView;
    private AnchorPane depositView;
    private final ObjectProperty<AnchorPane> selectedAdminMenu = new SimpleObjectProperty<>();

    private Stage primaryStage;

    public ViewFactory() {
    }

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /*
    Splash Screen
     */
    public void showSplashScreen(Stage stage){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Splash.fxml"));
        SplashController  splashController = new SplashController();
        loader.setController(splashController);
        try {
            Scene scene = new Scene(loader.load());
            stage.initStyle(StageStyle.UNDECORATED);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
            splashController.playSplash(stage, this::showLoginWindow);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*
    Client Section
     */
    public void showClientWindow() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Client/Client.fxml"));
        ClientController controller = new ClientController();
        loader.setController(controller);

        createStage(loader, "Client");
    }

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
        createStage(loader, "Login Form");
    }

    public void setSelectedClientMenu(ClientMenuItem menuItem) {
        AnchorPane result = switch (menuItem) {
            case TRANSACTIONS ->  getTransactionView();
            case ACCOUNTS ->  getAccountView();
            case PROFILE -> null;
            case LOGOUT -> null;
            default ->  getDashboardView();
        };
        this.selectedClientMenu.set(result);
    }

    public ObjectProperty<AnchorPane> getSelectedClientMenuProperty() {
        return this.selectedClientMenu;
    }

    public enum ClientMenuItem {
        DASHBOARD,
        TRANSACTIONS,
        ACCOUNTS,
        PROFILE,
        LOGOUT;
    }

    /*
    Admin Section
     */
    public void showAdminWindow() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/Admin.fxml"));
        AdminController controller = new AdminController();
        loader.setController(controller);

        createStage(loader, "Admin");
    }

    public AnchorPane getCreateClientView() {
        if (createClientView == null) {
            try {
                createClientView = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/CreateClient.fxml")).load();
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        return createClientView;
    }

    public AnchorPane getClientsView() {
        if (clientsView == null) {
            try {
                clientsView = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/Clients.fxml")).load();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return clientsView;
    }
    public AnchorPane getDepositView() {
        if (depositView == null) {
            try {
                depositView = new FXMLLoader(getClass().getResource("/dev/sch/yourbank/Fxml/Admin/Deposit.fxml")).load();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        return depositView;
    }

    public void setSelectedAdminMenu(AdminMenuItem menuItem) {
        AnchorPane result = switch (menuItem){
            case LIST_CLIENTS -> getClientsView();
            case DEPOSIT -> getDepositView();
            case LOGOUT ->  null;
            default -> getCreateClientView();
        };
        this.selectedAdminMenu.set(result);
    }

    public ObjectProperty<AnchorPane>  getSelectedAdminMenuProperty() {
        return this.selectedAdminMenu;
    }

    public enum AdminMenuItem {
        CREATE_CLIENT,
        LIST_CLIENTS,
        DEPOSIT,
        LOGOUT
    }
    /*
    Utils Section
     */
    private void createStage(FXMLLoader loader, String title) {
        if (primaryStage == null) {
            primaryStage = new Stage();
        }
        Scene scene = null;
        try {
            scene = new Scene(loader.load());
        } catch (IOException e) {
            e.printStackTrace();
        }catch (Exception e){
            e.printStackTrace();
        }
        primaryStage.getIcons().clear();
        primaryStage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/dev/sch/yourbank/Images/app-icon.png"))));
        primaryStage.setScene(scene);
        primaryStage.setTitle(title);
        primaryStage.centerOnScreen();
        primaryStage.show();

    }

    public void closeStage(Stage stage) {
        stage.close();
    }
}
