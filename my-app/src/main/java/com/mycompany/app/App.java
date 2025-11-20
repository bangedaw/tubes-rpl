package com.mycompany.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.mycompany.app.Front.LoginRegisterApp;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        LoginRegisterApp login = new LoginRegisterApp();
        Scene scene = login.getLoginScene(stage);

        stage.setScene(scene);
        stage.setTitle("Login System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
