package com.mycompany.app.Front;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class HomePage {

    /**
     * @param stage       stage utama
     * @param userType    "Pelanggan" atau "Penjual" (atau lainnya)
     * @param usernameStr nama user yang ditampilkan di navbar
     * @param idStr       id user (bisa kosong kalau nggak perlu)
     */
    public Scene getHomeScene(Stage stage, String userType, String usernameStr, String idStr) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #333333;");

        HBox navbar = new HBox();
        navbar.setPadding(new Insets(10, 40, 10, 40));
        navbar.setSpacing(40);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #1f7a3b;");

        Image logoImg = new Image(
                getClass().getResource("/Logo.png").toExternalForm()
        );

        ImageView logo = new ImageView(logoImg);
        logo.setFitHeight(50);
        logo.setPreserveRatio(true);

        Font firstFont = Font.font("Segoe Script", 30);
        Font secondFont = Font.font("Georgia", FontWeight.BOLD, 30);

        Label logoSecond = new Label("Second ");
        logoSecond.setTextFill(Color.WHITE);
        logoSecond.setFont(firstFont);

        Label logoBite = new Label("Bite");
        logoBite.setTextFill(Color.WHITE);
        logoBite.setFont(secondFont);
        HBox logoTitle = new HBox(2, logoSecond, logoBite);
        logoTitle.setAlignment(Pos.CENTER_LEFT);

        HBox leftBox = new HBox(10, logo, logoTitle);
        leftBox.setAlignment(Pos.CENTER_LEFT);

        Label homeLabel = new Label("Home");
        homeLabel.setTextFill(Color.WHITE);
        homeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        homeLabel.setStyle("-fx-underline: true;");

        Label riwayatLabel = new Label("Data Pesanan");
        riwayatLabel.setTextFill(Color.WHITE);
        riwayatLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        HBox menuBox = new HBox(30, homeLabel, riwayatLabel, saldoLabel);
        menuBox.setAlignment(Pos.CENTER);

        Label username = new Label(usernameStr);
        username.setTextFill(Color.WHITE);
        username.setFont(Font.font("Century Gothic", 25));

        CircleIcon userIcon = new CircleIcon(35);
        userIcon.setCursor(Cursor.HAND);

        HBox rightBox = new HBox(10, username, userIcon);
        rightBox.setAlignment(Pos.CENTER_RIGHT);

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        navbar.getChildren().addAll(leftBox, leftSpacer, menuBox, rightSpacer, rightBox);

        homeLabel.setCursor(Cursor.DEFAULT);
        riwayatLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);

        saldoLabel.setOnMouseClicked(e -> {
            SaldoPage saldoPage = new SaldoPage();
            stage.setScene(saldoPage.getSaldoScene(stage, userType, usernameStr, idStr));
        });

        Popup profilePopup = createProfilePopup(stage, usernameStr, idStr, userType);

        userIcon.setOnMouseClicked(e -> {
            if (profilePopup.isShowing()) {
                profilePopup.hide();
            } else {
                Bounds b = userIcon.localToScreen(userIcon.getBoundsInLocal());
                double popupWidth = 260;
                double x = b.getMinX() + b.getWidth() / 2 - popupWidth / 2;
                double y = b.getMaxY() + 5;
                profilePopup.show(stage, x, y);
            }
        });

        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(20, 25, 25, 25));
        centerBox.setStyle("-fx-background-color: #f2f2f2;");
        centerBox.setAlignment(Pos.TOP_CENTER);

        StackPane bannerStack = new StackPane();

        HBox banner = new HBox();
        banner.setPrefHeight(350);

        StackPane leftBanner = new StackPane();
        String imageUrl1 = getClass().getResource("/ads/1_1.jpg").toExternalForm();
        leftBanner.setStyle(
                "-fx-background-image: url('" + imageUrl1 + "');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center center;"
        );
        HBox.setHgrow(leftBanner, Priority.ALWAYS);

        Rectangle maskLeft = new Rectangle();
        maskLeft.widthProperty().bind(leftBanner.widthProperty());
        maskLeft.heightProperty().bind(leftBanner.heightProperty());
        maskLeft.setFill(new LinearGradient(
                0, 0, 1, 0,
                true, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.rgb(0, 0, 0, 0.45)),
                new Stop(0.6, Color.TRANSPARENT)
        ));
        leftBanner.getChildren().add(maskLeft);

        StackPane rightBanner = new StackPane();
        String imageUrl2 = getClass().getResource("/ads/1_2.jpg").toExternalForm();
        rightBanner.setStyle(
                "-fx-background-image: url('" + imageUrl2 + "');" +
                        "-fx-background-size: cover;" +
                        "-fx-background-position: center center;"
        );
        HBox.setHgrow(rightBanner, Priority.ALWAYS);

        Rectangle maskRight = new Rectangle();
        maskRight.widthProperty().bind(rightBanner.widthProperty());
        maskRight.heightProperty().bind(rightBanner.heightProperty());
        maskRight.setFill(new LinearGradient(
                1, 0, 0, 0,
                true, CycleMethod.NO_CYCLE,
                new Stop(0.0, Color.rgb(0, 0, 0, 0.45)),
                new Stop(0.6, Color.TRANSPARENT)
        ));
        rightBanner.getChildren().add(maskRight);

        banner.getChildren().addAll(leftBanner, rightBanner);

        Image imgPrev = new Image(getClass().getResourceAsStream("/leftArrow.png"));
        ImageView ivPrev = new ImageView(imgPrev);
        ivPrev.setFitWidth(20);
        ivPrev.setFitHeight(20);
        Button btnPrev = new Button();
        btnPrev.setGraphic(ivPrev);
        btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: white;");
        btnPrev.setPrefSize(36, 36);
        btnPrev.setOnMouseEntered(e ->
                btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: #e6e6e6;")
        );
        btnPrev.setOnMouseExited(e ->
                btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: white;")
        );

        Image imgNext = new Image(getClass().getResourceAsStream("/rightArrow.png"));
        ImageView ivNext = new ImageView(imgNext);
        ivNext.setFitWidth(20);
        ivNext.setFitHeight(20);
        Button btnNext = new Button();
        btnNext.setGraphic(ivNext);
        btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: white;");
        btnNext.setPrefSize(36, 36);
        btnNext.setOnMouseEntered(e ->
                btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: #e6e6e6;")
        );
        btnNext.setOnMouseExited(e ->
                btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: white;")
        );

        StackPane.setAlignment(btnPrev, Pos.CENTER_LEFT);
        StackPane.setMargin(btnPrev, new Insets(0, 0, 0, 10));
        StackPane.setAlignment(btnNext, Pos.CENTER_RIGHT);
        StackPane.setMargin(btnNext, new Insets(0, 10, 0, 0));

        bannerStack.getChildren().addAll(banner, btnPrev, btnNext);

        HBox searchBox = new HBox();
        searchBox.setPadding(new Insets(15, 0, 10, 0));
        searchBox.setAlignment(Pos.CENTER);

        Image imgSearch = new Image(getClass().getResourceAsStream("/search.png"));
        ImageView ivSearch = new ImageView(imgSearch);
        ivSearch.setFitWidth(22);
        ivSearch.setFitHeight(22);

        TextField searchField = new TextField();
        searchField.setPromptText("Cari restoran atau makanan");
        searchField.setPrefHeight(45);
        searchField.setPrefWidth(450);
        searchField.setStyle(
                "-fx-background-radius: 18;" +
                        "-fx-border-radius: 18;" +
                        "-fx-background-color: white;" +
                        "-fx-border-color: #dddddd;" +
                        "-fx-font-size: 20;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-padding: 0 0 0 35;"
        );

        StackPane searchStack = new StackPane(searchField);
        StackPane.setAlignment(ivSearch, Pos.CENTER_LEFT);
        StackPane.setMargin(ivSearch, new Insets(0, 0, 0, 10));
        searchStack.getChildren().add(ivSearch);
        searchBox.getChildren().add(searchStack);

        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(25);
        grid.setPadding(new Insets(5, 0, 0, 0));
        grid.setAlignment(Pos.TOP_CENTER);

        addFoodCard(grid, 0, 0, "Nasi Ayam Geprek", "Bandung House");
        addFoodCard(grid, 1, 0, "Pecel Lele Nikmat", "Krispar");
        addFoodCard(grid, 2, 0, "Kue Tar", "Meranto");
        addFoodCard(grid, 3, 0, "Nasi Goreng Seafood", "Red Jaya");

        addFoodCard(grid, 0, 1, "Pecel Lele", "Krispar");
        addFoodCard(grid, 1, 1, "Nasi Ayam Geprek", "Bandung House");
        addFoodCard(grid, 2, 1, "Nasi Goreng Seafood", "Red Jaya");
        addFoodCard(grid, 3, 1, "Kue Tar", "Meranto");

        centerBox.getChildren().addAll(bannerStack, searchBox, grid);

        ScrollPane scrollPane = new ScrollPane(centerBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");

        root.setTop(navbar);
        root.setCenter(scrollPane);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    /**
     * Popup profile:
     * - Kalau userType "Pelanggan" → username, id, Logout
     * - Selain itu (Penjual) → Profile, Logout
     */
    private Popup createProfilePopup(Stage stage,
                                     String usernameText,
                                     String idText,
                                     String userType) {
        Popup popup = new Popup();
        boolean isPelanggan = "Pelanggan".equalsIgnoreCase(userType);

        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20, 40, 20, 40));
        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 4);"
        );

        if (isPelanggan) {
            Label nameLabel = new Label(usernameText);
            nameLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 22));

            Label idLabel = new Label(idText);
            idLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

            Label logoutLabel = new Label("Logout");
            logoutLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 20));
            logoutLabel.setStyle("-fx-text-fill: #ff0000ff;");
            logoutLabel.setOnMouseEntered(e ->
                    logoutLabel.setStyle("-fx-text-fill: #cc0000;")
            );
            logoutLabel.setOnMouseExited(e ->
                    logoutLabel.setStyle("-fx-text-fill: #ff0000ff;")
            );
            logoutLabel.setOnMouseClicked(e -> {
                popup.hide();
                LoginRegisterApp login = new LoginRegisterApp();
                stage.setScene(login.getLoginScene(stage));
            });

            box.getChildren().addAll(nameLabel, idLabel, logoutLabel);
        } else {
            Label profileLabel = new Label("Profile");
            profileLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 20));
            profileLabel.setTextFill(Color.BLACK);

            profileLabel.setOnMouseClicked(e -> {
                popup.hide();
            });

            Label logoutLabel = new Label("Logout");
            logoutLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 20));
            logoutLabel.setTextFill(Color.RED);
            logoutLabel.setOnMouseClicked(e -> {
                popup.hide();
                LoginRegisterApp login = new LoginRegisterApp();
                stage.setScene(login.getLoginScene(stage));
            });

            box.getChildren().addAll(profileLabel, logoutLabel);
        }

        box.setOnMouseClicked(e -> e.consume());
        popup.getContent().add(box);
        popup.setAutoHide(true);

        return popup;
    }

    private void addFoodCard(GridPane grid, int col, int row,
                             String title, String restaurant) {

        VBox card = new VBox(8);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);"
        );
        card.setPrefSize(350, 350);

        Rectangle imgPlaceholder = new Rectangle(350, 350);
        imgPlaceholder.setArcWidth(8);
        imgPlaceholder.setArcHeight(8);
        imgPlaceholder.setFill(Color.LIGHTGRAY);

        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 17));

        Label restoLbl = new Label(restaurant);
        restoLbl.setFont(Font.font("Century Gothic", 15));
        restoLbl.setTextFill(Color.GRAY);

        card.getChildren().addAll(imgPlaceholder, titleLbl, restoLbl);

        grid.add(card, col, row);
    }

    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {

            Image userImg = new Image(
                    HomePage.class.getResource("/User.jpg").toExternalForm()
            );

            ImageView avatar = new ImageView(userImg);
            avatar.setPreserveRatio(true);
            avatar.setFitHeight(size);
            avatar.setFitWidth(size);

            ColorAdjust normal = new ColorAdjust();
            normal.setBrightness(0);

            ColorAdjust darker = new ColorAdjust();
            darker.setBrightness(-0.10);
            avatar.setEffect(normal);

            avatar.setOnMouseEntered(e -> avatar.setEffect(darker));
            avatar.setOnMouseExited(e -> avatar.setEffect(normal));

            getChildren().add(avatar);
            setAlignment(Pos.CENTER);
        }
    }
}
