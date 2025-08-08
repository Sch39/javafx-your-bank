package dev.sch.yourbank.Views;

import dev.sch.yourbank.Controllers.Client.ClientController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ViewFactory {
    private AnchorPane dashboardView;

    public AnchorPane getDashboardView() {
        if (dashboardView == null) {
            try{
                dashboardView = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/Fxml/Client/Dashboard.fxml")));
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return dashboardView;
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
}
