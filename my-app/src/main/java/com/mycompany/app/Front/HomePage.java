package com.mycompany.app.Front;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HomePage {

    public Scene getHomeScene(Stage stage) {
        VBox root = new VBox();
        root.setAlignment(Pos.CENTER);
        root.setSpacing(20);
        root.setPadding(new Insets(20));

        Button backButton = new Button("Back to Login");
        backButton.setOnAction(e -> {
            LoginRegisterApp loginApp = new LoginRegisterApp();
            Scene loginScene = loginApp.getLoginScene(stage);  // Return to Login Page
            stage.setScene(loginScene);
        });

        root.getChildren().addAll(backButton);

        Scene scene = new Scene(root, 900, 700); // Ensure fixed size for home page
        return scene;
    }
}
