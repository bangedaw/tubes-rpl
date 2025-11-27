package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.PelangganDAO;
import com.mycompany.app.Back.DAO.PenjualDAO;
import com.mycompany.app.Back.DAO.TransaksiPesanan;
import com.mycompany.app.Back.DAO.Pesanan;
import com.mycompany.app.Back.DAO.Toko;
import com.mycompany.app.Back.Logic.TransaksiController;
import com.mycompany.app.Back.Logic.PesananController;
import com.mycompany.app.Back.Logic.SaldoController;
import com.mycompany.app.Back.Logic.TimerController;
import com.mycompany.app.Back.Logic.TokoController;

import java.util.List;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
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
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SaldoPage {

    // === FIELD UNTUK PROFILE OVERLAY PENJUAL ===
    private StackPane rootContainer;      // wrapper utama (scene root)
    private StackPane profileOverlay;     // overlay berisi dim layer + kartu profil
    private Rectangle profileDimLayer;    // dim layer khusus profile

    private String currentUserType;
    private String currentUserName;
    private String currentNamaToko;

    public Scene getSaldoScene(Stage stage, String userType, String usernameStr) {

        this.currentUserType = userType;
        this.currentUserName = usernameStr;
        this.currentNamaToko = usernameStr;   // sama seperti di HomePagePenjual

        SaldoController saldoController = new SaldoController();
        final int[] currentSaldo = new int[1];
        final Label[] balanceValueRef = new Label[1];

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f5f7;");
        StackPane wrapper = new StackPane();
        this.rootContainer = wrapper;     // simpan wrapper sebagai rootContainer untuk overlay

        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(usernameStr);

        // === DIM & POPUP UNTUK ISI / TARIK SALDO ===
        Rectangle dimLayer = new Rectangle();
        dimLayer.setFill(Color.rgb(0, 0, 0, 0.45));
        dimLayer.widthProperty().bind(wrapper.widthProperty());
        dimLayer.heightProperty().bind(wrapper.heightProperty());
        dimLayer.setVisible(false);
        dimLayer.setMouseTransparent(false);

        VBox popupCard = new VBox(20);
        popupCard.setPadding(new Insets(20));
        popupCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 20, 0, 0, 6);"
        );
        popupCard.setMaxWidth(360);
        popupCard.setMaxHeight((400));
        popupCard.setAlignment(Pos.CENTER);

        Label rpLabel = new Label("Rp");
        rpLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 32));

        Label amountLabel = new Label("+0");
        amountLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 32));

        final String[] currentAmount = new String[]{"0"};
        final boolean[] isWithdrawMode = new boolean[]{false};

        Region headerSpacerLeft = new Region();
        Region headerSpacerRight = new Region();
        HBox.setHgrow(headerSpacerLeft, Priority.ALWAYS);
        HBox.setHgrow(headerSpacerRight, Priority.ALWAYS);

        Label closeLabel = new Label("X");
        closeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 22));
        closeLabel.setTextFill(Color.GRAY);
        closeLabel.setCursor(Cursor.HAND);

        HBox headerPopup = new HBox(10, rpLabel, headerSpacerLeft, amountLabel, headerSpacerRight, closeLabel);
        headerPopup.setAlignment(Pos.CENTER_LEFT);

        Region separatorPopup = new Region();
        separatorPopup.setPrefHeight(1);
        separatorPopup.setStyle("-fx-background-color: #dddddd;");

        GridPane keypad = new GridPane();
        keypad.setHgap(12);
        keypad.setVgap(12);

        String keypadStyle =
                "-fx-background-color: #e0e0e0;" +
                        "-fx-font-size: 18;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-background-radius: 4;" +
                        "-fx-pref-width: 90;" +
                        "-fx-pref-height: 55;";

        java.util.function.Consumer<String> refreshAmount = value -> {
            boolean withdraw = isWithdrawMode[0];

            if (value == null || value.isEmpty() || "0".equals(value)) {
                amountLabel.setText((withdraw ? "-" : "+") + "0");
            } else {
                amountLabel.setText((withdraw ? "-" : "+") + value);
            }
        };

        int num = 1;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button b = new Button(String.valueOf(num++));
                b.setStyle(keypadStyle);

                b.setOnAction(ev -> {
                    String digit = b.getText();
                    if (currentAmount[0].length() < 9) {
                        if ("0".equals(currentAmount[0])) {
                            currentAmount[0] = digit;
                        } else {
                            currentAmount[0] += digit;
                        }
                        refreshAmount.accept(currentAmount[0]);
                    }
                });

                keypad.add(b, col, row);
            }
        }

        Button deleteBtn = new Button("⌫");
        deleteBtn.setStyle(
                "-fx-background-color: #ff5722;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-background-radius: 4;" +
                        "-fx-pref-width: 90;" +
                        "-fx-pref-height: 55;"
        );

        deleteBtn.setOnAction(ev -> {
            if (currentAmount[0].length() > 1) {
                currentAmount[0] = currentAmount[0]
                        .substring(0, currentAmount[0].length() - 1);
            } else {
                currentAmount[0] = "0";
            }
            refreshAmount.accept(currentAmount[0]);
        });

        Button zeroBtn = new Button("0");
        zeroBtn.setStyle(keypadStyle);
        zeroBtn.setOnAction(ev -> {
            if (!"0".equals(currentAmount[0])) {
                currentAmount[0] += "0";
                refreshAmount.accept(currentAmount[0]);
            }
        });

        Button okBtn = new Button("✓");
        okBtn.setStyle(
                "-fx-background-color: #4caf50;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-background-radius: 4;" +
                        "-fx-pref-width: 90;" +
                        "-fx-pref-height: 55;"
        );

        keypad.add(deleteBtn, 0, 3);
        keypad.add(zeroBtn, 1, 3);
        keypad.add(okBtn, 2, 3);

        VBox keypadBox = new VBox(keypad);
        keypadBox.setAlignment(Pos.CENTER);
        keypadBox.setPadding(new Insets(10, 0, 0, 0));

        popupCard.getChildren().addAll(headerPopup, separatorPopup, keypadBox);

        StackPane popupContainer = new StackPane(popupCard);
        popupContainer.setAlignment(Pos.CENTER);
        popupContainer.setVisible(false);

        // === OVERLAY QRIS (DUMMY) ===
        StackPane qrisOverlay = new StackPane();
        qrisOverlay.setVisible(false);

        Rectangle qrisBg = new Rectangle();
        qrisBg.setFill(Color.rgb(0, 0, 0, 0.45));
        qrisBg.widthProperty().bind(wrapper.widthProperty());   
        qrisBg.heightProperty().bind(wrapper.heightProperty());

        VBox qrisCard = new VBox(12);
        qrisCard.setAlignment(Pos.CENTER);
        qrisCard.setPadding(new Insets(20));
        qrisCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 16;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 20, 0, 0, 6);"
        );

        Image qrisImage = new Image(
                SaldoPage.class.getResource("/QRIS.jpg").toExternalForm()
        );  
        ImageView qrisView = new ImageView(qrisImage);
        qrisView.setPreserveRatio(true);
        qrisView.setFitWidth(260);

        Label qrisLabel = new Label("Scan QRIS untuk mengisi saldo");
        qrisLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 16));
        qrisLabel.setTextFill(Color.web("#333333"));

        qrisCard.getChildren().addAll(qrisView, qrisLabel);

        qrisOverlay.getChildren().addAll(qrisBg, qrisCard);
        StackPane.setAlignment(qrisCard, Pos.CENTER);

        qrisBg.setOnMouseClicked(e -> qrisOverlay.setVisible(false));
        qrisCard.setOnMouseClicked(e -> e.consume());

        // === ACTION UNTUK OK KEYPAD ===
        okBtn.setOnAction(ev -> {
            int nominal = 0;
            try {
                nominal = Integer.parseInt(currentAmount[0]);
            } catch (NumberFormatException ex) {
                nominal = 0;
            }

            if (nominal <= 0) {
                dimLayer.setVisible(false);
                popupContainer.setVisible(false);
                return;
            }

            if (isWithdrawMode[0]) {
                // BACKEND TARIK SALDO: tetap seperti semula
                int result = saldoController.withdrawSaldo(usernameStr, nominal);

                if (result == 1) {
                    currentSaldo[0] -= nominal;
                    balanceValueRef[0].setText("Rp " + currentSaldo[0]);
                    dimLayer.setVisible(false);
                    popupContainer.setVisible(false);
                } else if (result == 2) {
                    Popup warnPopup = new Popup();

                    VBox box = new VBox(16);
                    box.setAlignment(Pos.CENTER);
                    box.setPadding(new Insets(24));
                    box.setStyle(
                            "-fx-background-color: white;" +
                                    "-fx-background-radius: 14;" +
                                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 20, 0, 0, 6);"
                    );
                    box.setPrefWidth(380);
                    box.setMinWidth(380);

                    Label titleLbl = new Label("Tarik Saldo");
                    titleLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
                    titleLbl.setTextFill(Color.web("#333333"));

                    Label msgLbl = new Label("Saldo kamu tidak cukup untuk menarik Rp " + nominal + ".");
                    msgLbl.setFont(Font.font("Century Gothic", 14));
                    msgLbl.setTextFill(Color.web("#555555"));
                    msgLbl.setWrapText(true);
                    msgLbl.setMaxWidth(340);

                    Button okBtnPopup = new Button("OK");
                    okBtnPopup.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
                    okBtnPopup.setCursor(Cursor.HAND);
                    okBtnPopup.setStyle(
                            "-fx-background-color: #1f7a3b;" +
                                    "-fx-text-fill: white;" +
                                    "-fx-background-radius: 20;" +
                                    "-fx-padding: 6 24 6 24;"
                    );
                    okBtnPopup.setOnAction(e2 -> warnPopup.hide());

                    box.getChildren().addAll(titleLbl, msgLbl, okBtnPopup);

                    box.setOnMouseClicked(e2 -> e2.consume());

                    warnPopup.getContent().add(box);
                    warnPopup.setAutoHide(true);

                    warnPopup.show(stage);

                    double popupWidth = warnPopup.getWidth();
                    double popupHeight = warnPopup.getHeight();
                    double x = stage.getX() + (stage.getWidth() - popupWidth) / 2;
                    double y = stage.getY() + (stage.getHeight() - popupHeight) / 2;

                    warnPopup.setX(x);
                    warnPopup.setY(y);
                }

            } else {
                // MODE ISI SALDO:
                // 1) Panggil backend addSaldo seperti semula
                // 2) Update label saldo
                // 3) Tutup keypad
                // 4) Tampilkan QRIS 5 detik (dummy)
                int result = saldoController.addSaldo(usernameStr, nominal);

                if (result == 1) {
                    currentSaldo[0] += nominal;
                    balanceValueRef[0].setText("Rp " + currentSaldo[0]);

                    dimLayer.setVisible(false);
                    popupContainer.setVisible(false);

                    qrisOverlay.setVisible(true);
                    Timeline t = new Timeline(
                            new KeyFrame(Duration.seconds(5), ev2 -> qrisOverlay.setVisible(false))
                    );
                    t.setCycleCount(1);
                    t.play();
                }
            }
        });

        closeLabel.setOnMouseClicked(e -> {
            dimLayer.setVisible(false);
            popupContainer.setVisible(false);
        });

        wrapper.getChildren().addAll(root, dimLayer, popupContainer, qrisOverlay);
        StackPane.setAlignment(root, Pos.CENTER);
        StackPane.setAlignment(popupContainer, Pos.CENTER);
        StackPane.setAlignment(qrisOverlay, Pos.CENTER);

        // === NAVBAR ===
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

        Label pesananLabel = new Label();
        pesananLabel.setTextFill(Color.WHITE);
        pesananLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        saldoLabel.setStyle("-fx-underline: true;");

        Label extraMenuLabel = new Label();
        extraMenuLabel.setTextFill(Color.WHITE);
        extraMenuLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label pesananUlasanLabel = new Label("Rating");
        pesananUlasanLabel.setTextFill(Color.WHITE);
        pesananUlasanLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            pesananLabel.setText("Pesanan");
            extraMenuLabel.setText("Keranjang");

            pesananUlasanLabel.setVisible(true);
            pesananUlasanLabel.setManaged(true);

        } else {
            pesananLabel.setText("Daftar Pesanan");

            extraMenuLabel.setVisible(false);
            extraMenuLabel.setManaged(false);

            pesananUlasanLabel.setVisible(false);
            pesananUlasanLabel.setManaged(false);
        }

        HBox menuBox = new HBox(30, homeLabel, pesananLabel, saldoLabel, extraMenuLabel, pesananUlasanLabel);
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
        pesananLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.DEFAULT);
        extraMenuLabel.setCursor(Cursor.DEFAULT);
        pesananUlasanLabel.setCursor(Cursor.DEFAULT);

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            extraMenuLabel.setCursor(Cursor.HAND);
        }

        homeLabel.setOnMouseClicked(e -> {
            if ("Pelanggan".equalsIgnoreCase(userType)) {

                HomePage homePage = new HomePage();
                stage.setScene(homePage.getHomeScene(stage, userType, usernameStr));
            } else {

                HomePagePenjual homePenjual = new HomePagePenjual();
                stage.setScene(homePenjual.getHomePenjual(
                        stage,
                        userType,
                        usernameStr,
                        usernameStr,
                        0.0
                ));
            }
        });

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            pesananLabel.setOnMouseClicked(e -> {
                PesananPage pesananPage = new PesananPage();
                stage.setScene(pesananPage.getDataPesananScene(stage, userType, usernameStr));
            });

            pesananUlasanLabel.setCursor(Cursor.HAND);
            pesananUlasanLabel.setOnMouseClicked(e -> {
                UlasanPelanggan ulasanPage = new UlasanPelanggan();
                stage.setScene(ulasanPage.getUlasanScene(stage, userType, usernameStr));
            });

        } else {
            pesananLabel.setOnMouseClicked(e -> {
                DaftarPesananPage daftarPesananPage = new DaftarPesananPage();
                stage.setScene(daftarPesananPage.getDaftarPesananScene(stage, userType, usernameStr));
            });
        }

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            extraMenuLabel.setOnMouseClicked(e -> {
                KeranjangPage keranjangPage = new KeranjangPage();
                stage.setScene(keranjangPage.getKeranjangScene(stage, userType, usernameStr));
            });
        }

        Popup profilePopup = createProfilePopup(stage, usernameStr, userType);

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

        // === CONTENT SALDO & RIWAYAT ===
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

        int saldoAwal = saldoController.getSaldoPengguna(usernameStr);
        currentSaldo[0] = saldoAwal;

        Label balanceValue = new Label("Rp " + saldoAwal);
        balanceValue.setTextFill(Color.WHITE);
        balanceValue.setFont(Font.font("Century Gothic", FontWeight.BOLD, 32));

        balanceValueRef[0] = balanceValue;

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

        topUpBtn.setOnAction(e -> {
            currentAmount[0] = "0";
            isWithdrawMode[0] = false;
            refreshAmount.accept(currentAmount[0]);

            dimLayer.setVisible(true);
            popupContainer.setVisible(true);
        });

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

        withdrawBtn.setOnAction(e -> {
            currentAmount[0] = "0";
            isWithdrawMode[0] = true;
            refreshAmount.accept(currentAmount[0]);

            dimLayer.setVisible(true);
            popupContainer.setVisible(true);
        });

        HBox actionBox;
        if ("Pelanggan".equalsIgnoreCase(userType)) {
            actionBox = new HBox(18, topUpBtn);
            HBox.setHgrow(topUpBtn, Priority.ALWAYS);
        } else {
            actionBox = new HBox(18, withdrawBtn);
            HBox.setHgrow(withdrawBtn, Priority.ALWAYS);
        }
        actionBox.setAlignment(Pos.CENTER);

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

        TransaksiController transaksiController = new TransaksiController();
        PesananController pesananController = new PesananController();

        List<TransaksiPesanan> riwayatTransaksi = null;
        try {
            riwayatTransaksi = transaksiController.getRiwayatTransaksiByIDPengguna(usernameStr);
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        if (riwayatTransaksi != null && !riwayatTransaksi.isEmpty()) {
            for (TransaksiPesanan t : riwayatTransaksi) {
                String title = "Pembayaran dari pesanan id #" + t.getIdPesanan();
                String date = t.getTanggalTransaksi();
                String metode = t.getMetodeTransaksi();

                String amountText;
                if ("Pelanggan".equalsIgnoreCase(userType)) {
                    amountText = "-Rp " + t.getNominalTransaksi();
                } else {
                    amountText = "+Rp " + pesananController.getTotalHargaBahanFromIDPesanan(t.getIdPesanan());
                }

                listBox.getChildren().add(
                        createTransactionRow(title, date, amountText, metode)
                );
            }
        } else {
            Label emptyLabel = new Label("Belum ada transaksi.");
            emptyLabel.setTextFill(Color.GRAY);
            emptyLabel.setFont(Font.font("Century Gothic", 13));
            listBox.getChildren().add(emptyLabel);
        }

        historyCard.getChildren().addAll(historyTitle, historySub, listBox);

        centerBox.getChildren().addAll(balanceCard, historyCard);

        root.setTop(navbar);
        root.setCenter(centerBox);

        Scene scene = new Scene(wrapper);
        wrapper.prefWidthProperty().bind(stage.widthProperty());
        wrapper.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private HBox createTransactionRow(String title,
                                      String date,
                                      String amountText,
                                      String metodeTransaksi) {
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

        Label metaLabel = new Label(metodeTransaksi + " • " + date);
        metaLabel.setFont(Font.font("Century Gothic", 12));
        metaLabel.setTextFill(Color.GRAY);

        textBox.getChildren().addAll(titleLabel, metaLabel);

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

            box.getChildren().addAll(nameLabel, logoutLabel);
        } else {
            Label profileLabel = new Label("Profile");
            profileLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 20));
            profileLabel.setTextFill(Color.web("#0077cc"));
            profileLabel.setCursor(Cursor.HAND);
            profileLabel.setOnMouseEntered(e ->
                    profileLabel.setTextFill(Color.web("#005999")));
            profileLabel.setOnMouseExited(e ->
                    profileLabel.setTextFill(Color.web("#0077cc")));
            profileLabel.setOnMouseClicked(e -> {
                popup.hide();
                showProfileOverlay();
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

    // === PROFILE OVERLAY UNTUK PENJUAL ===

    private void showProfileOverlay() {
        if (profileOverlay == null) {
            buildProfileOverlay();
        }
        if (profileDimLayer != null) {
            profileDimLayer.setVisible(true);
        }
        profileOverlay.setVisible(true);
    }

    private void hideProfileOverlay() {
        if (profileOverlay != null) {
            profileOverlay.setVisible(false);
        }
        if (profileDimLayer != null) {
            profileDimLayer.setVisible(false);
        }
    }

    private void buildProfileOverlay() {

        profileDimLayer = new Rectangle();
        profileDimLayer.setFill(Color.rgb(0, 0, 0, 0.45));
        profileDimLayer.widthProperty().bind(rootContainer.widthProperty());
        profileDimLayer.heightProperty().bind(rootContainer.heightProperty());
        profileDimLayer.setVisible(false);
        profileDimLayer.setOnMouseClicked(e -> hideProfileOverlay());

        VBox card = new VBox(18);
        card.setPadding(new Insets(22, 26, 22, 26));
        card.setAlignment(Pos.TOP_LEFT);
        card.setMaxWidth(520);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 18;"
        );
        card.setEffect(new javafx.scene.effect.DropShadow(
                20, Color.rgb(0, 0, 0, 0.25)));

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);

        VBox textInfo = new VBox(4);
        Label namaLabel = new Label(currentNamaToko != null ? currentNamaToko : "Nama Toko");
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 22));
        namaLabel.setTextFill(Color.web("#1f7a3b"));

        TokoController tokoController = new TokoController();
        Toko toko = tokoController.getDataToko(currentNamaToko);
        textInfo.getChildren().addAll(namaLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label closeLabel = new Label("✕");
        closeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));
        closeLabel.setTextFill(Color.web("#888888"));
        closeLabel.setCursor(Cursor.HAND);
        closeLabel.setOnMouseEntered(e -> closeLabel.setTextFill(Color.web("#444444")));
        closeLabel.setOnMouseExited(e -> closeLabel.setTextFill(Color.web("#888888")));
        closeLabel.setOnMouseClicked(e -> hideProfileOverlay());

        header.getChildren().addAll(textInfo, spacer, closeLabel);

        Region separator = new Region();
        separator.setPrefHeight(1);
        separator.setStyle("-fx-background-color: #dddddd;");

        HBox statsBox = new HBox(18);
        statsBox.setAlignment(Pos.CENTER);
        statsBox.setPadding(new Insets(6, 0, 0, 0));

        PesananController pesananController = new PesananController();
        List<Pesanan> listPesanan = pesananController.getRiwayatPesanan(currentNamaToko);

        int dummyTotalPesanan = listPesanan.size();
        int dummyTotalPenghasilan = 0;

        for (Pesanan pesanan : listPesanan) {
            dummyTotalPenghasilan += pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan());
        }

        VBox pesananCard = createProfileStatCard(
                "Total Pesanan Diterima",
                String.valueOf(dummyTotalPesanan),
                "pesanan",
                "#2196f3"
        );

        VBox penghasilanCard = createProfileStatCard(
                "Total Penghasilan Didapat",
                "Rp " + dummyTotalPenghasilan,
                "penghasilan",
                "#ff9800"
        );

        statsBox.getChildren().addAll(pesananCard, penghasilanCard);

        card.getChildren().addAll(header, separator, statsBox);

        profileOverlay = new StackPane();
        profileOverlay.getChildren().addAll(profileDimLayer, card);
        StackPane.setAlignment(card, Pos.CENTER);
        profileOverlay.setVisible(false);

        rootContainer.getChildren().add(profileOverlay);
    }

    private VBox createProfileStatCard(String title, String value, String subtitle, String colorHex) {
        VBox box = new VBox(6);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(14, 16, 14, 16));
        box.setPrefWidth(230);
        box.setStyle(
                "-fx-background-color: #f7f9fb;" +
                        "-fx-background-radius: 14;"
        );

        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
        titleLbl.setTextFill(Color.web("#555555"));

        Label valueLbl = new Label(value);
        valueLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 28));
        valueLbl.setTextFill(Color.web(colorHex));

        Label subtitleLbl = new Label(subtitle);
        subtitleLbl.setFont(Font.font("Century Gothic", 12));
        subtitleLbl.setTextFill(Color.web("#777777"));

        box.getChildren().addAll(titleLbl, valueLbl, subtitleLbl);
        return box;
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
