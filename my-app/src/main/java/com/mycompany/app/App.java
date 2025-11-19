package com.mycompany.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.mycompany.app.Front.LoginRegisterApp;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        LoginRegisterApp loginApp = new LoginRegisterApp();
        Scene loginScene = loginApp.getLoginScene(primaryStage);  // Get login scene
        primaryStage.setTitle("Login / Register");
        primaryStage.setScene(loginScene);

        // Set fixed size for the stage
        primaryStage.setWidth(900);
        primaryStage.setHeight(700);
        
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
