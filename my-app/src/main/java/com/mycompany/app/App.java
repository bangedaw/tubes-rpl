package com.mycompany.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.mycompany.app.Front.LoginRegisterApp;
import com.mycompany.app.Front.SaldoPage;

public class App extends Application {
    @Override
    public void start(Stage stage) {
        LoginRegisterApp login = new LoginRegisterApp();
        //SaldoPage saldo = new SaldoPage();
         Scene scene = login.getLoginScene(stage);
        //Scene scene = saldo.getSaldoScene(stage, "Pelanggan", "Drixy", "44");

        stage.setScene(scene);
        stage.setTitle("Login System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
