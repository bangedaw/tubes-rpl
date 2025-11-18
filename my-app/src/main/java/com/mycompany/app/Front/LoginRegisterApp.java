package com.mycompany.app.Front;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import javafx.scene.control.ListCell;
import javafx.scene.paint.Color;

public class LoginRegisterApp extends Application {

    private Label loginTitle;
    private Label registerTitle;
    private VBox formBox;

    private static final String TITLE_ACTIVE  = "-fx-font-size: 32; -fx-font-weight: bold;";
    private static final String TITLE_INACTIVE = "-fx-font-size: 32;";

    @Override
    public void start(Stage stage) {
        // background
        StackPane root = new StackPane();
        String imageUrl = getClass().getResource("/MainBackground.jpg").toExternalForm();
        root.setStyle(
                "-fx-background-image: url('" + imageUrl + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-font-family: 'Century Gothic';"
        );

        VBox card = new VBox(45);
        card.setPadding(new Insets(40, 70, 40, 70));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 4);"
        );
        card.setMaxWidth(520);
        card.setMaxHeight(400);
        card.setTranslateX(300);

        // header
        loginTitle = new Label("Login");
        registerTitle = new Label("Register");

        loginTitle.setStyle(TITLE_ACTIVE);
        registerTitle.setStyle(TITLE_INACTIVE);

        loginTitle.setStyle(loginTitle.getStyle() + "-fx-cursor: hand;");
        registerTitle.setStyle(registerTitle.getStyle() + "-fx-cursor: hand;");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(150);
        header.getChildren().addAll(loginTitle, registerTitle);

        formBox = new VBox(40);
        formBox.setAlignment(Pos.TOP_LEFT);

        loginTitle.setOnMouseClicked(e -> showLoginForm());
        registerTitle.setOnMouseClicked(e -> showRegisterForm());

        showLoginForm();

        card.getChildren().addAll(header, formBox);

        root.getChildren().add(card);
        StackPane.setAlignment(card, Pos.CENTER);

        Scene scene = new Scene(root, 900, 700);
        stage.setTitle("Login / Register");
        stage.setScene(scene);
        stage.show();
    }

    //Login
    private void showLoginForm() {
        loginTitle.setStyle(TITLE_ACTIVE + "-fx-cursor: hand;");
        registerTitle.setStyle(TITLE_INACTIVE + "-fx-cursor: hand;");

        VBox usernameBox = createUnderlineField("Nama Pengguna");
        VBox passwordBox = createUnderlineField("Password");

        HBox forgotRow = new HBox();
        forgotRow.setAlignment(Pos.CENTER_RIGHT);
        Label forgotLabel = new Label("Lupa password?");
        forgotLabel.setStyle("-fx-font-size: 16;");
        forgotRow.getChildren().add(forgotLabel);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(170);
        loginButton.setPrefHeight(40);

        String normalStyle =
                "-fx-background-color: #00a9ff;" +   
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        String hoverStyle =
                "-fx-background-color: #00a2d3ff;" +   
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        loginButton.setStyle(normalStyle);
        loginButton.setOnMouseEntered(e -> loginButton.setStyle(hoverStyle));
        loginButton.setOnMouseExited(e -> loginButton.setStyle(normalStyle));


        VBox buttonBox = new VBox(loginButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        formBox.getChildren().setAll(
                usernameBox,
                passwordBox,
                forgotRow,
                buttonBox
        );
    }
    
    //Register
    private void showRegisterForm() {
        loginTitle.setStyle(TITLE_INACTIVE + "-fx-cursor: hand;");
        registerTitle.setStyle(TITLE_ACTIVE + "-fx-cursor: hand;");

        VBox usernameBox = createUnderlineField("Nama Pengguna");

        Label registerAsLabel = new Label("Register sebagai");
        registerAsLabel.setStyle("-fx-font-size: 17;");

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Pelanggan", "Penjual");
        roleCombo.setValue("Pelanggan");
        roleCombo.setPrefWidth(180);

        String normalComboStyle =
                "-fx-background-color: #00c853;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;" +
                "-fx-mark-color: white;";

        String hoverComboStyle =
                "-fx-background-color: #00b14aff;" +   
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;" +
                "-fx-mark-color: white;";

        roleCombo.setStyle(normalComboStyle);

        roleCombo.setCursor(Cursor.HAND);
        roleCombo.setOnMouseEntered(e -> roleCombo.setStyle(hoverComboStyle));
        roleCombo.setOnMouseExited(e -> roleCombo.setStyle(normalComboStyle));

        roleCombo.setButtonCell(new ListCell<String>() {
        @Override
        protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item);
                setTextFill(Color.WHITE);
        }
        });

        VBox registerAsBox = new VBox(8, registerAsLabel, roleCombo);
        registerAsBox.setAlignment(Pos.TOP_LEFT);

        VBox passwordBox = createUnderlineField("Password");

        HBox forgotRow = new HBox();
        forgotRow.setAlignment(Pos.CENTER_RIGHT);
        Label forgotLabel = new Label("Lupa password?");
        forgotLabel.setStyle("-fx-font-size: 16;");
        forgotRow.getChildren().add(forgotLabel);

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(170);
        registerButton.setPrefHeight(40);

        String normalStyle =
                "-fx-background-color: #00a9ff;" +   
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        String hoverStyle =
                "-fx-background-color: #00a2d3ff;" +   
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        registerButton.setStyle(normalStyle);
        registerButton.setOnMouseEntered(e -> registerButton.setStyle(hoverStyle));
        registerButton.setOnMouseExited(e -> registerButton.setStyle(normalStyle));
        VBox buttonBox = new VBox(registerButton);

        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        formBox.getChildren().setAll(
                usernameBox,
                registerAsBox,
                passwordBox,
                forgotRow,
                buttonBox
        );
    }

    // Helper untuk field dengan garis bawah
    private VBox createUnderlineField(String labelText) {
        Label label = new Label(labelText);
        label.setStyle("-fx-font-size: 17;");

        TextField field = new TextField();
        field.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent transparent #555555 transparent;" +
                "-fx-border-width: 0 0 1 0;" +
                "-fx-padding: 5 0 5 0;" +
                "-fx-font-size: 17;"
        );

        return new VBox(5, label, field);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
