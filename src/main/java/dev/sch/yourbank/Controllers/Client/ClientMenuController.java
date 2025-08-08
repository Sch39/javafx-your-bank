package dev.sch.yourbank.Controllers.Client;

import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;

import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.ResourceBundle;

public class ClientMenuController implements Initializable {
    public Button dashboardItem;
    public Button transactionItem;
    public Button accountItem;
    public Button profileItem;
    public Button logoutItem;

    private List<Button> menuButtons;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        menuButtons = Arrays.asList(dashboardItem, transactionItem, accountItem, profileItem, logoutItem);

        menuButtons.forEach(b -> b.setMaxWidth(Double.MAX_VALUE));

        menuButtons.forEach(b -> b.setOnAction(evt -> {
            select(b);
            System.out.println("nav to: "+b.getId());
        }));

        Platform.runLater(() -> select(dashboardItem));
    }

    private void select(Button selected) {
        for (Button b : menuButtons) {
            b.getStyleClass().remove("selected");
        }
        if (!selected.getStyleClass().contains("selected")) {
            selected.getStyleClass().add("selected");
        }
    }
}
