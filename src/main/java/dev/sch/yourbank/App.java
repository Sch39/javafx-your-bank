package dev.sch.yourbank;

import dev.sch.yourbank.Models.Model;
import dev.sch.yourbank.Utils.AppExecutors;
import dev.sch.yourbank.Utils.DatabaseManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Model.getInstance().getViewFactory().setPrimaryStage(new Stage());
//        Model.getInstance().getViewFactory().showLoginWindow();
        Model.getInstance()
                .getViewFactory()
                .showSplashScreen(primaryStage);

    }

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void stop() throws Exception {
        System.out.println("shutting down application");
        AppExecutors.setDBShutdownCallback(()->{
            System.out.println("closing db connection");
            DatabaseManager.closeConnection();
        });
        AppExecutors.shutdownDBExecutor();
        super.stop();
    }
}
