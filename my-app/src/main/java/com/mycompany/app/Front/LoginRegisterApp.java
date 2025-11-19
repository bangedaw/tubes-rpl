package com.mycompany.app.Front;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginRegisterApp {

    public Scene getLoginScene(Stage stage) {
        StackPane root = new StackPane();
        VBox card = new VBox(45);
        card.setPadding(new Insets(40, 70, 40, 70));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle("-fx-background-color: white;");

        Button loginButton = new Button("Login");
        loginButton.setOnAction(e -> {
            // Simulate login process (can be expanded later)
            HomePage homePage = new HomePage();
            Scene homeScene = homePage.getHomeScene(stage);
            stage.setScene(homeScene);  // Switch to HomePage
        });

        card.getChildren().addAll(loginButton);

        root.getChildren().add(card);
        Scene scene = new Scene(root, 900, 700);
        return scene;
    }

    public static void main(String[] args) {
        // Start the app manually from `App.java`
    }
}
