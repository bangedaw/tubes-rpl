package com.mycompany.app.Front;
import java.util.List;

import com.mycompany.app.Back.DAO.TransaksiPesanan;
import com.mycompany.app.Back.Logic.TransaksiController;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class SaldoPage {

    public Scene getSaldoScene(Stage stage, String userType, String usernameStr, String userIdStr) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f5f7;");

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
        homeLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label dataTransaksiLabel = new Label("Data Pesanan");
        dataTransaksiLabel.setTextFill(Color.WHITE);
        dataTransaksiLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        saldoLabel.setStyle("-fx-underline: true;");

        HBox menuBox = new HBox(30, homeLabel, dataTransaksiLabel, saldoLabel);
        menuBox.setAlignment(Pos.CENTER);

        Label usernameLabel = new Label(usernameStr != null ? usernameStr : "username");
        usernameLabel.setTextFill(Color.WHITE);
        usernameLabel.setFont(Font.font("Century Gothic", 25));

        CircleIcon userIcon = new CircleIcon(35);
        userIcon.setCursor(Cursor.HAND);

        HBox rightBox = new HBox(10, usernameLabel, userIcon);
        rightBox.setAlignment(Pos.CENTER_RIGHT);

        Region leftSpacer = new Region();
        Region rightSpacer = new Region();
        HBox.setHgrow(leftSpacer, Priority.ALWAYS);
        HBox.setHgrow(rightSpacer, Priority.ALWAYS);

        navbar.getChildren().addAll(leftBox, leftSpacer, menuBox, rightSpacer, rightBox);

        homeLabel.setCursor(Cursor.HAND);
        dataTransaksiLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.DEFAULT);

        homeLabel.setOnMouseClicked(e -> {
            HomePage homePage = new HomePage();
            stage.setScene(homePage.getHomeScene(stage, userType, usernameStr, userIdStr));
        });

        Popup profilePopup = createProfilePopup(stage, usernameStr, userIdStr, userType);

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

        VBox centerBox = new VBox(25);
        centerBox.setPadding(new Insets(30, 60, 40, 60));
        centerBox.setAlignment(Pos.TOP_CENTER);

        VBox balanceCard = new VBox(18);
        balanceCard.setPadding(new Insets(25, 28, 25, 28));
        balanceCard.setAlignment(Pos.TOP_LEFT);
        balanceCard.setMaxWidth(800);
        balanceCard.setStyle(
                "-fx-background-color: #0b8f2f;" +
                        "-fx-background-radius: 20;"
        );

        Label balanceTitle = new Label("Jumlah Saldo");
        balanceTitle.setTextFill(Color.WHITE);
        balanceTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 20));

        Label balanceValue = new Label("$1248.75");
        balanceValue.setTextFill(Color.WHITE);
        balanceValue.setFont(Font.font("Century Gothic", FontWeight.BOLD, 32));

        Button topUpBtn = new Button("+ Isi Saldo");
        topUpBtn.setPrefHeight(45);
        topUpBtn.setMaxWidth(Double.MAX_VALUE);
        topUpBtn.setStyle(
                "-fx-background-color: white;" +
                        "-fx-text-fill: #0b8f2f;" +
                        "-fx-font-size: 18;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;"
        );

        Button withdrawBtn = new Button("↗ Tarik Saldo");
        withdrawBtn.setPrefHeight(45);
        withdrawBtn.setMaxWidth(Double.MAX_VALUE);
        withdrawBtn.setStyle(
                "-fx-background-color: #036824;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 10;"
        );

        HBox actionBox = new HBox(18, topUpBtn, withdrawBtn);
        actionBox.setAlignment(Pos.CENTER);
        HBox.setHgrow(topUpBtn, Priority.ALWAYS);
        HBox.setHgrow(withdrawBtn, Priority.ALWAYS);

        balanceCard.getChildren().addAll(balanceTitle, balanceValue, actionBox);

        VBox historyCard = new VBox(0);
        historyCard.setPadding(new Insets(18, 24, 24, 24));
        historyCard.setAlignment(Pos.TOP_LEFT);
        historyCard.setMaxWidth(800);
        historyCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 18;"
        );

        Label historyTitle = new Label("Riwayat Transaksi");
        historyTitle.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        Label historySub = new Label("Your recent transactions and activity");
        historySub.setTextFill(Color.GRAY);
        historySub.setFont(Font.font("Century Gothic", 13));

        VBox listBox = new VBox();
        listBox.setSpacing(12);
        listBox.setPadding(new Insets(12, 0, 0, 0));

        listBox.getChildren().add(createTransactionRow(
                "Payment from Order #1234",
                "November 12, 2025",
                "+$24.50"
        ));
        listBox.getChildren().add(createTransactionRow(
                "Payment from Order #1233",
                "November 11, 2025",
                "+$18.99"
        ));

        // VBox listBox = new VBox();
        // listBox.setSpacing(12);
        // listBox.setPadding(new Insets(12, 0, 0, 0));

        // // --- ambil riwayat transaksi dari backend ---
        // TransaksiPesananController transaksiController = new TransaksiPesananController();

        // // parse id pengguna (dari String ke int)
        // int idPengguna = 0;
        // try {
        //     idPengguna = Integer.parseInt(userIdStr);
        // } catch (NumberFormatException e) {
        //     idPengguna = 0; // atau bisa langsung tampilkan "Belum ada transaksi"
        // }

        // // tipePengguna: misal 1 = Pelanggan, 2 = Penjual (silakan sesuaikan dengan implementasi di backend)
        // int tipePengguna = "Pelanggan".equalsIgnoreCase(userType) ? 1 : 2;

        // // panggil fungsi yang kamu kasih
        // List<TransaksiPesanan> riwayatTransaksi =
        //         transaksiController.getRiwayatTransaksiByIDPengguna(idPengguna, tipePengguna);

        // if (riwayatTransaksi != null && !riwayatTransaksi.isEmpty()) {
        //     for (TransaksiPesanan t : riwayatTransaksi) {
        //         String title = "Pembayaran dari pesanan id #" + t.getIdPesanan();
        //         String date = t.getTanggalTransaksi();  // sudah di-sort di fungsi backend

        //         String amountText;
        //         if ("Pelanggan".equalsIgnoreCase(userType)) {
        //             amountText = "-Rp " + t.getNominalTransaksi();
        //         } else {
        //             amountText = "+Rp " + t.getNominalTransaksi();
        //         }

        //         listBox.getChildren().add(
        //                 createTransactionRow(title, date, amountText)
        //         );
        //     }
        // } else {
        //     Label emptyLabel = new Label("Belum ada transaksi.");
        //     emptyLabel.setTextFill(Color.GRAY);
        //     emptyLabel.setFont(Font.font("Century Gothic", 13));
        //     listBox.getChildren().add(emptyLabel);
        // }

        historyCard.getChildren().addAll(historyTitle, historySub, listBox);

        centerBox.getChildren().addAll(balanceCard, historyCard);

        root.setTop(navbar);
        root.setCenter(centerBox);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private HBox createTransactionRow(String title, String date, String amountText) {
        HBox row = new HBox();
        row.setAlignment(Pos.CENTER_LEFT);
        row.setSpacing(15);
        row.setPadding(new Insets(12, 0, 12, 0));
        row.setStyle("-fx-border-color: #efefef; -fx-border-width: 0 0 1 0;");

        Circle circle = new Circle(18, Color.web("#0b8f2f"));
        Label iconLabel = new Label("💵");
        iconLabel.setTextFill(Color.WHITE);
        iconLabel.setFont(Font.font(14));
        StackPane icon = new StackPane(circle, iconLabel);

        VBox textBox = new VBox(2);
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 15));

        Label dateLabel = new Label(date);
        dateLabel.setFont(Font.font("Century Gothic", 12));
        dateLabel.setTextFill(Color.GRAY);

        textBox.getChildren().addAll(titleLabel, dateLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label amountLabel = new Label(amountText);
        amountLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));
        amountLabel.setTextFill(Color.web("#0b8f2f"));

        row.getChildren().addAll(icon, textBox, spacer, amountLabel);

        return row;
    }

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
