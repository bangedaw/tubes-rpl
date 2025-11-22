package com.mycompany.app;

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
    private dummyDataCreator dummyDataCreator = new dummyDataCreator();

    // sekarang initDummy mengembalikan Bahan yg dibuat, biar bisa dipakai ke FoodInspectionPage
    // public Bahan initDummy() {
    //     Bahan bahan = bahanDAO.createBahan(
    //         1,                  // idPenjual
    //         "Krisbar",                // namaPenjual
    //         "Mie Ayam",         // namaBahan
    //         5,                  // stok
    //         10000,              // harga
    //         "/Bahan/mi2.jpg",   // imagePath
    //         6                   // viewBahan
    //     );
    //     return bahan;
    // }

    public App() {
        this.TransaksiPesananDAO = new TransaksiPesananDAO();
        this.BahanDAO = new BahanDAO();
    }

    @Override
    public void start(Stage stage) {
        LoginRegisterApp login = new LoginRegisterApp();
        //FoodInspectionPage food = new FoodInspectionPage();
        // Scene scene = login.getLoginScene(stage);

        // pakai dummy bahan untuk testing FoodInspectionPage
        // Bahan dummyBahan = initDummy();

        // method ini sesuai dengan signaturenya:
        // public static Scene getFoodInspectionScene(Stage stage, Bahan bahan, Scene previousScene)
        Scene scene = login.getLoginScene(stage);

        stage.setScene(scene);
        stage.setTitle("Login System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
