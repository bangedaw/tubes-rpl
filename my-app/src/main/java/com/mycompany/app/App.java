package com.mycompany.app;

import com.mycompany.app.Front.ProfilPenjualPage;
import com.mycompany.app.Front.UlasanPelanggan;
// import com.mycompany.app.Front.LoginRegisterApp;
// import com.mycompany.app.Front.SaldoPage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class App extends Application {
    @Override
    public void start(Stage stage) {
        // LoginRegisterApp login = new LoginRegisterApp();
        //SaldoPage saldo = new SaldoPage();
        //  Scene scene = login.getLoginScene(stage);
        //Scene scene = saldo.getSaldoScene(stage, "Pelanggan", "Drixy", "44");

        ProfilPenjualPage profil = new ProfilPenjualPage();
        Scene scene = profil.getProfilScene(stage, "Penjual", "NamaTokoMu", "44");


        // UlasanPelanggan ulasan = new UlasanPelanggan();
        // Scene scene = ulasan.getUlasanScene(stage, "Penjual", "NamaTokoMu", "44");


        stage.setScene(scene);
        stage.setTitle("Tampilan Penjual");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
