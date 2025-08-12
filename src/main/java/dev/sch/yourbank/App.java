package dev.sch.yourbank;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Utils.DatabaseManager;
import dev.sch.yourbank.Views.ViewFactory;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.kordamp.bootstrapfx.BootstrapFX;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Model.getInstance().getViewFactory().setPrimaryStage(primaryStage);
        Model.getInstance().getViewFactory().showLoginWindow();

    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void stop() throws Exception {
        DatabaseManager.closeConnection();
        super.stop();
    }
}
