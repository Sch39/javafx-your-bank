package dev.sch.yourbank.Controllers.Admin;

import dev.sch.yourbank.Controllers.LoginController;
import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Views.ViewFactory;
import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

public class AdminMenuController implements Initializable {
    public Button createClientItem;
    public Button clientsItem;
    public Button depositItem;
    public Button logoutItem;

    List<Button> menuButtons;
    private Runnable onLogoutRequest;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        menuButtons = Arrays.asList(
                createClientItem,
                clientsItem,
                depositItem,
                logoutItem
        );

        menuButtons.forEach(button -> button.setMaxWidth(Double.MAX_VALUE));
        setupMenuEvents();
//        Platform.runLater(()->selectMenu(createClientItem, ViewFactory.AdminMenuItem.CREATE_CLIENT));
    }

    private void setupMenuEvents() {
        createClientItem.setOnAction(event -> selectMenu(createClientItem, ViewFactory.AdminMenuItem.CREATE_CLIENT));
        clientsItem.setOnAction(event -> {
            Model.getInstance()
                            .refreshClients();
            selectMenu(clientsItem, ViewFactory.AdminMenuItem.LIST_CLIENTS);
        });
        depositItem.setOnAction(event -> selectMenu(depositItem, ViewFactory.AdminMenuItem.DEPOSIT));
        logoutItem.setOnAction(event -> {
            selectMenu(logoutItem, ViewFactory.AdminMenuItem.LOGOUT);
            onLogout();
            if (onLogoutRequest != null) {
                onLogoutRequest.run();
            }
        });
    }

    private void selectMenu(Button selectedButton, ViewFactory.AdminMenuItem menuItem) {
        menuButtons.forEach(b -> {
            if(b!=selectedButton) {
                b.getStyleClass().remove("selected");
            }
        });

        if (!selectedButton.getStyleClass().contains("selected")) {
            Platform.runLater(() -> {
                selectedButton.getStyleClass().add("selected");

            });
        }
        Model.getInstance().getViewFactory().setSelectedAdminMenu(menuItem);
        System.out.println("Navigating to: "+menuItem);
    }

    public void highlightAndSelectMenu(ViewFactory.AdminMenuItem menuItem) {
        Button targetButton = switch (menuItem){
            case CREATE_CLIENT ->  createClientItem;
            case DEPOSIT ->   depositItem;
            case LOGOUT ->  logoutItem;
            case LIST_CLIENTS ->  clientsItem;
            default -> null;
        };

        if (targetButton != null) {
            selectMenu(targetButton, menuItem);
        }
    }

    private void onLogout(){
        Model.getInstance()
                .clearAdminLoginSession();
        Model.getInstance()
                .getViewFactory()
                .switchScene(LoginController.class);
    }

    public void setOnLogoutRequest(Runnable onLogoutRequest) {
        this.onLogoutRequest = onLogoutRequest;
    }
}
