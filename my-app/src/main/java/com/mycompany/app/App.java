package com.mycompany.app;

import javafx.application.Application;
import javafx.scene.Scene;

import com.mycompany.app.Front.LoginRegisterApp;
import com.mycompany.app.Front.MainPage;
import com.mycompany.app.Front.FoodReview;

public class App {
        public static void main(String[] args) {
        // Application.launch(LoginRegisterApp.class, args); //buat jalanin LoginRegister
        //  Application.launch(MainPage.class,args); //buat jalanin MainPage
        Application.launch(FoodReview.class, args); // buat jalanin FoodReview
    }

}
