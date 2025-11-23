package com.mycompany.app;

import com.mycompany.app.Front.ProfilPenjualPage;
import com.mycompany.app.Front.UlasanPelanggan;
// import com.mycompany.app.Front.LoginRegisterApp;
// import com.mycompany.app.Front.SaldoPage;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.mycompany.app.Back.DAO.Bahan;
import com.mycompany.app.Back.DAO.BahanDAO;
import com.mycompany.app.Back.DAO.TransaksiPesananDAO;
import com.mycompany.app.Back.Logic.dummyDataCreator;
import com.mycompany.app.Front.LoginRegisterApp;
import com.mycompany.app.Front.SaldoPage;
import com.mycompany.app.Front.FoodInspectionPage;
import com.mycompany.app.Front.HomePage;

public class App extends Application {
    public static int  userID;
    public static int  userType;
    private TransaksiPesananDAO TransaksiPesananDAO;
    private BahanDAO BahanDAO;
    private BahanDAO bahanDAO = new BahanDAO();
    // private dummyDataCreator dummyDataCreator = new dummyDataCreator();

    public App() {
        this.TransaksiPesananDAO = new TransaksiPesananDAO();
        this.BahanDAO = new BahanDAO();
    }

    @Override
    public void start(Stage stage) {
        LoginRegisterApp login = new LoginRegisterApp();
        //FoodInspectionPage food = new FoodInspectionPage();
        // Scene scene = login.getLoginScene(stage);

        // Bahan dummyBahan = initDummy();

        // public static Scene getFoodInspectionScene(Stage stage, Bahan bahan, Scene previousScene)
        Scene scene = login.getLoginScene(stage);


        // UlasanPelanggan ulasan = new UlasanPelanggan();
        // Scene scene = ulasan.getUlasanScene(stage, "Penjual", "NamaTokoMu", "44");


        stage.setScene(scene);
        stage.setTitle("Login System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
