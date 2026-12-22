package my_app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import my_app.screens.HomeScreen2;

public class App2 extends Application {

    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;

        var vb = new VBox();

        HomeScreen2 menuBar = new HomeScreen2();

        var layout = new Scene(menuBar, 1366, 768);

        menuBar.installAccelators(layout);

        primaryStage.setScene(layout);

        primaryStage.setFullScreen(true);

        primaryStage.setResizable(true);

        primaryStage.setTitle("App-Test-My-Interface");

        primaryStage.show();
    }
}
