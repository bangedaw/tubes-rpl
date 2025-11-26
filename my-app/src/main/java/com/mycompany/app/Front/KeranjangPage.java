package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.DaftarPesanan;
import com.mycompany.app.Back.Logic.TransaksiController;
import com.mycompany.app.Back.Logic.KeranjangController;
import com.mycompany.app.Back.Logic.PengirimanController;
import com.mycompany.app.Back.Logic.TimerController;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.List;

public class KeranjangPage {

    private KeranjangController keranjangController;
    private TransaksiController transaksiController;
    private PengirimanController pengirimanController;

    private Label subtotalValLabel;
    private Label deliveryValLabel;
    private Label totalValLabel;

    private RadioButton rbAntar;
    private RadioButton rbAmbil;

    public KeranjangPage() {
        this.keranjangController = new KeranjangController();
        this.transaksiController = new TransaksiController();
        this.pengirimanController = new PengirimanController();
    }

    public Scene getKeranjangScene(Stage stage, String userType, String usernameStr) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #333333;");

        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(usernameStr);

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
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label extraMenuLabel = new Label();
        extraMenuLabel.setTextFill(Color.WHITE);
        extraMenuLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        extraMenuLabel.setStyle("-fx-underline: true;");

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

        homeLabel.setCursor(Cursor.HAND);
        pesananLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);
        extraMenuLabel.setCursor(Cursor.DEFAULT);
        pesananUlasanLabel.setCursor(Cursor.DEFAULT);

        homeLabel.setOnMouseClicked(e -> {
            HomePage homePage = new HomePage();
            stage.setScene(homePage.getHomeScene(stage, userType, usernameStr));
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

        saldoLabel.setOnMouseClicked(e -> {
            SaldoPage saldoPage = new SaldoPage();
            stage.setScene(saldoPage.getSaldoScene(stage, userType, usernameStr));
        });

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

        VBox centerBackground = new VBox();
        centerBackground.setPadding(new Insets(60, 120, 60, 120));
        centerBackground.setStyle("-fx-background-color: #f4f5f7;");
        centerBackground.setAlignment(Pos.TOP_CENTER);

        HBox mainBox = new HBox(60);
        mainBox.setAlignment(Pos.TOP_CENTER);

        VBox leftSection = new VBox(20);
        leftSection.setAlignment(Pos.TOP_LEFT);

        Label ringkasanTitle = new Label("Ringkasan Pesanan");
        ringkasanTitle.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 24));

        VBox summaryCard = new VBox(16);
        summaryCard.setPadding(new Insets(26));
        summaryCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4);"
        );
        summaryCard.setPrefWidth(600);

        VBox itemsBox = new VBox(14);
        itemsBox.setFillWidth(true);

        ScrollPane itemsScroll = new ScrollPane(itemsBox);
        itemsScroll.setFitToWidth(true);
        itemsScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        itemsScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        itemsScroll.setStyle("-fx-background-color: transparent; -fx-background-insets: 0;");

        summaryCard.getChildren().add(itemsScroll);
        leftSection.getChildren().addAll(ringkasanTitle, summaryCard);

        VBox rightSection = new VBox(20);
        rightSection.setAlignment(Pos.TOP_LEFT);

        Label rightDummyTitle = new Label("Ringkasan Pesanan");
        rightDummyTitle.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 24));
        rightDummyTitle.setOpacity(0);

        VBox costCard = new VBox(18);
        costCard.setPadding(new Insets(26));
        costCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 12, 0, 0, 4);"
        );
        costCard.setPrefWidth(340);

        Label pembayaranLabel = new Label("Metode Pembayaran");
        pembayaranLabel.setFont(Font.font("Century Gothic", 17));

        ToggleGroup groupPembayaran = new ToggleGroup();

        RadioButton rbEmoney = new RadioButton("E-Money");
        rbEmoney.setFont(Font.font("Century Gothic", 15));
        rbEmoney.setTextFill(Color.web("#535353ff"));
        rbEmoney.setToggleGroup(groupPembayaran);

        RadioButton rbTunai = new RadioButton("Tunai");
        rbTunai.setFont(Font.font("Century Gothic", 15));
        rbTunai.setTextFill(Color.web("#535353ff"));
        rbTunai.setToggleGroup(groupPembayaran);

        rbEmoney.setSelected(true);

        VBox pembayaranBox = new VBox(6, pembayaranLabel, rbEmoney, rbTunai);

        Label pengantaranLabel = new Label("Metode Pengiriman");
        pengantaranLabel.setFont(Font.font("Century Gothic", 17));

        ToggleGroup groupAntar = new ToggleGroup();

        rbAntar = new RadioButton("Diantar");
        rbAntar.setFont(Font.font("Century Gothic", 15));
        rbAntar.setTextFill(Color.web("#535353ff"));
        rbAntar.setToggleGroup(groupAntar);

        rbAmbil = new RadioButton("Diambil");
        rbAmbil.setFont(Font.font("Century Gothic", 15));
        rbAmbil.setTextFill(Color.web("#535353ff"));
        rbAmbil.setToggleGroup(groupAntar);

        rbAmbil.setSelected(true);

        rbAntar.setOnAction(e -> refreshTotals(usernameStr));
        rbAmbil.setOnAction(e -> refreshTotals(usernameStr));

        VBox pengantaranBox = new VBox(6, pengantaranLabel, rbAntar, rbAmbil);

        Label costTitle = new Label("Cost Breakdown");
        costTitle.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));

        GridPane costGrid = new GridPane();
        costGrid.setVgap(10);
        costGrid.setHgap(28);

        Label subtotalLbl = new Label("Subtotal");
        subtotalLbl.setFont(Font.font("Century Gothic", 16));
        subtotalValLabel = new Label("Rp 0");
        subtotalValLabel.setFont(Font.font("Century Gothic", 16));

        Label deliveryLbl = new Label("Delivery Fee");
        deliveryLbl.setFont(Font.font("Century Gothic", 16));
        deliveryValLabel = new Label("Rp 0");
        deliveryValLabel.setFont(Font.font("Century Gothic", 16));

        Label totalLbl = new Label("Total");
        totalLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));
        totalValLabel = new Label("Rp 0");
        totalValLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));

        costGrid.addRow(0, subtotalLbl, subtotalValLabel);
        costGrid.addRow(1, deliveryLbl, deliveryValLabel);

        Separator sep = new Separator();

        Button placeOrderBtn = new Button("Place Order");
        placeOrderBtn.setMaxWidth(Double.MAX_VALUE);
        placeOrderBtn.setPrefHeight(50);
        placeOrderBtn.setStyle(
                "-fx-background-color: #0ba13b;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 17;" +
                        "-fx-font-family: 'Century Gothic';" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;"
        );
        placeOrderBtn.setOnMouseEntered(e ->
                placeOrderBtn.setStyle(
                        "-fx-background-color: #098a32;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 17;" +
                                "-fx-font-family: 'Century Gothic';" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 8;"
                )
        );
        placeOrderBtn.setOnMouseExited(e ->
                placeOrderBtn.setStyle(
                        "-fx-background-color: #0ba13b;" +
                                "-fx-text-fill: white;" +
                                "-fx-font-size: 17;" +
                                "-fx-font-family: 'Century Gothic';" +
                                "-fx-font-weight: bold;" +
                                "-fx-background-radius: 8;"
                )
        );

        placeOrderBtn.setOnAction(e -> {
            try {
                String metodeTransaksi = rbEmoney.isSelected() ? "SALDO" : "TUNAI";
                int tipePengiriman = rbAntar.isSelected() ? 1 : 2;

                int finRes = keranjangController.finalizeKeranjang(usernameStr, tipePengiriman, metodeTransaksi);

                if (finRes == 2) {
                    showPopup(stage,
                            "Pesanan sudah diproses",
                            "Pesananmu sudah dalam proses dan tidak bisa diubah lagi.\n" +
                                    "Silakan cek menu Pesanan.");
                    reloadCartItems(itemsBox, stage, userType, usernameStr);
                    refreshTotals(usernameStr);
                    return;
                }
                else if (finRes == 3) {
                    showPopup(stage, "Saldo tidak cukup", "Saldo tidak cukup");
                    return;
                }

                int res = transaksiController.doTransaksi(usernameStr, metodeTransaksi);
                PengirimanController pengirimanController = new PengirimanController();
                pengirimanController.createPengirimanController(usernameStr, tipePengiriman);

                if (res == 1) {
                    PesananPage pesananPage = new PesananPage();
                    stage.setScene(pesananPage.getDataPesananScene(stage, userType, usernameStr));
                } else if (res == 2) {
                    showPopup(stage,
                            "Saldo tidak cukup",
                            "Saldo SecondBite kamu tidak mencukupi untuk membayar pesanan ini.\n" +
                                    "Silakan top up saldo atau pilih metode pembayaran tunai.");
                } else {
                    showPopup(stage,
                            "Transaksi gagal",
                            "Terjadi kesalahan saat memproses transaksi. Silakan coba lagi.");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                showPopup(stage,
                        "Transaksi gagal",
                        "Terjadi kesalahan tak terduga saat memproses transaksi.");
            }
        });

        costCard.getChildren().addAll(
                pembayaranBox,
                pengantaranBox,
                new Separator(),
                costTitle,
                costGrid,
                sep,
                totalLbl,
                totalValLabel,
                placeOrderBtn
        );
        rightSection.getChildren().addAll(rightDummyTitle, costCard);

        mainBox.getChildren().addAll(leftSection, rightSection);
        centerBackground.getChildren().add(mainBox);

        ScrollPane scrollPane = new ScrollPane(centerBackground);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");

        root.setTop(navbar);
        root.setCenter(scrollPane);

        reloadCartItems(itemsBox, stage, userType, usernameStr);
        refreshTotals(usernameStr);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private void reloadCartItems(VBox itemsBox, Stage stage, String userType, String namaPelanggan) {
        itemsBox.getChildren().clear();
        try {
            List<DaftarPesanan> list = keranjangController.getListBahanKeranjang(namaPelanggan);
            if (list == null || list.isEmpty()) {
                Label empty = new Label("Keranjangmu masih kosong.");
                empty.setFont(Font.font("Century Gothic", 15));
                empty.setTextFill(Color.GRAY);
                itemsBox.getChildren().add(empty);
            } else {
                for (DaftarPesanan dp : list) {
                    addCartItem(itemsBox, dp, stage, userType, namaPelanggan);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            Label error = new Label("Terjadi kesalahan saat memuat keranjang.");
            error.setFont(Font.font("Century Gothic", 15));
            error.setTextFill(Color.RED);
            itemsBox.getChildren().add(error);
        }

        refreshTotals(namaPelanggan);
    }

    private void refreshTotals(String namaPelanggan) {
        if (subtotalValLabel == null || totalValLabel == null) return;
        try {
            int subtotal = keranjangController.getTotalHargaBahan(namaPelanggan);
            subtotalValLabel.setText("Rp " + subtotal);

            int delivery = 0;

            boolean antarDipilih = rbAntar != null && rbAntar.isSelected();
            if (antarDipilih) {
                try {
                    delivery = pengirimanController.countOngkos(namaPelanggan);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    delivery = 0;
                }
            } else {
                delivery = 0;
            }

            if (deliveryValLabel != null) {
                deliveryValLabel.setText("Rp " + delivery);
            }

            totalValLabel.setText("Rp " + (subtotal + delivery));
        } catch (Exception e) {
            subtotalValLabel.setText("-");
            if (deliveryValLabel != null) deliveryValLabel.setText("-");
            totalValLabel.setText("-");
        }
    }

    private void addCartItem(VBox parent,
                             DaftarPesanan item,
                             Stage stage,
                             String userType,
                             String namaPelanggan) {

        HBox row = new HBox(14);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10, 16, 10, 16));
        row.setStyle(
                "-fx-background-color: #f9f9f9;" +
                        "-fx-background-radius: 12;"
        );

        ImageView foodImg;
        try {
            String fileName = item.getNamaBahan().toLowerCase().replace(" ", "_") + ".jpg";
            String path = "/Bahan/" + fileName;
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) throw new IllegalArgumentException("Resource not found");
            Image img = new Image(is);
            foodImg = new ImageView(img);
        } catch (Exception e) {
            foodImg = new ImageView(new Image("https://via.placeholder.com/80x60?text=No+Image"));
        }
        foodImg.setFitHeight(60);
        foodImg.setFitWidth(80);
        foodImg.setPreserveRatio(true);

        VBox textBox = new VBox(4);
        Label titleLbl = new Label(item.getNamaBahan());
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 16));

        Label priceLbl = new Label("Rp " + (item.getHargaBahan() * item.getJumlahBahan()));
        priceLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 14));
        priceLbl.setTextFill(Color.web("#444444"));

        textBox.getChildren().addAll(titleLbl, priceLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        final int[] currentQty = { item.getJumlahBahan() };

        TextField qtyField = new TextField(String.valueOf(currentQty[0]));
        qtyField.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        qtyField.setPrefWidth(45);
        qtyField.setMaxWidth(45);
        qtyField.setAlignment(Pos.CENTER);
        qtyField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) {
                qtyField.setText(newVal.replaceAll("[^\\d]", ""));
            }
        });

        Button minusBtn = new Button("-");
        Button plusBtn = new Button("+");
        minusBtn.setCursor(Cursor.HAND);
        plusBtn.setCursor(Cursor.HAND);

        minusBtn.setPrefSize(28, 28);
        plusBtn.setPrefSize(28, 28);

        minusBtn.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-background-radius: 50;"
        );
        plusBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 50;"
        );

        Label qtyTextLbl = new Label("Qty:");
        qtyTextLbl.setFont(Font.font("Century Gothic", 12));
        qtyTextLbl.setTextFill(Color.GRAY);

        HBox qtyBox = new HBox(6, qtyTextLbl, minusBtn, qtyField, plusBtn);
        qtyBox.setAlignment(Pos.CENTER_RIGHT);

        plusBtn.setOnAction(e -> {
            List<DaftarPesanan> listNow = keranjangController.getListBahanKeranjang(namaPelanggan);
            if (listNow == null) {
                showPopup(stage,
                        "Pesanan sudah diproses",
                        "Pesananmu sudah diproses dan keranjang tidak bisa diubah lagi.");
                return;
            }

            int result = keranjangController.addBahanQuantityToKeranjang(namaPelanggan, item.getNamaBahan());
            if (result == 1) {
                currentQty[0]++;
                qtyField.setText(String.valueOf(currentQty[0]));
                priceLbl.setText("Rp " + (item.getHargaBahan() * currentQty[0]));
                refreshTotals(namaPelanggan);
            } else if (result == 2) {
                showPopup(stage,
                        "Stok habis",
                        "Stok untuk " + item.getNamaBahan() + " sudah habis.");
            }
        });

        minusBtn.setOnAction(e -> {
            List<DaftarPesanan> listNow = keranjangController.getListBahanKeranjang(namaPelanggan);
            if (listNow == null) {
                showPopup(stage,
                        "Pesanan sudah diproses",
                        "Pesananmu sudah diproses dan keranjang tidak bisa diubah lagi.");
                return;
            }
            if (currentQty[0] == 1 && listNow.size() == 1) {
                showConfirmPopup(
                        stage,
                        "Kosongkan keranjang?",
                        "Keranjangmu akan dikosongkan.\n",
                        () -> {
                            int res = keranjangController.deleteKeranjang(namaPelanggan);
                            if (res != 1) {
                                showPopup(stage,
                                        "Gagal mengosongkan keranjang",
                                        "Terjadi kesalahan saat menghapus keranjang.");
                            }
                            reloadCartItems(parent, stage, userType, namaPelanggan);
                            refreshTotals(namaPelanggan);
                        },
                        () -> {
                        }
                );
                return;
            }

            int result = keranjangController.subtractBahanQuantityFromKeranjang(namaPelanggan, item.getNamaBahan());
            if (result == 1) {
                if (currentQty[0] > 1) {
                    currentQty[0]--;
                    qtyField.setText(String.valueOf(currentQty[0]));
                    priceLbl.setText("Rp " + (item.getHargaBahan() * currentQty[0]));
                    refreshTotals(namaPelanggan);
                } else {
                    reloadCartItems(parent, stage, userType, namaPelanggan);
                }
            } else if (result == 2) {
                reloadCartItems(parent, stage, userType, namaPelanggan);
            }
        });

        qtyField.setOnAction(e ->
                handleQtyFieldCommit(qtyField, priceLbl, item, namaPelanggan, stage, userType, parent, currentQty)
        );

        qtyField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused) {
                handleQtyFieldCommit(qtyField, priceLbl, item, namaPelanggan, stage, userType, parent, currentQty);
            }
        });

        row.getChildren().addAll(foodImg, textBox, spacer, qtyBox);
        parent.getChildren().add(row);
    }

    private void handleQtyFieldCommit(TextField qtyField,
                                      Label priceLbl,
                                      DaftarPesanan item,
                                      String namaPelanggan,
                                      Stage stage,
                                      String userType,
                                      VBox parent,
                                      int[] currentQtyRef) {

        List<DaftarPesanan> listNow = keranjangController.getListBahanKeranjang(namaPelanggan);
        if (listNow == null) {
            showPopup(stage,
                    "Pesanan sudah diproses",
                    "Pesananmu sudah diproses dan keranjang tidak bisa diubah lagi.");
            qtyField.setText(String.valueOf(currentQtyRef[0]));
            return;
        }

        String text = qtyField.getText().trim();
        if (text.isEmpty()) {
            qtyField.setText(String.valueOf(currentQtyRef[0]));
            return;
        }

        int newQty;
        try {
            newQty = Integer.parseInt(text);
        } catch (NumberFormatException ex) {
            qtyField.setText(String.valueOf(currentQtyRef[0]));
            return;
        }

        if (newQty < 1) {
            showPopup(stage,
                    "Jumlah tidak valid",
                    "Jumlah minimal adalah 1.");
            qtyField.setText(String.valueOf(currentQtyRef[0]));
            return;
        }

        int oldQty = currentQtyRef[0];

        if (newQty == oldQty) {
            qtyField.setText(String.valueOf(oldQty));
            return;
        }

        if (newQty > oldQty) {
            int diff = newQty - oldQty;
            for (int i = 0; i < diff; i++) {
                int result = keranjangController.addBahanQuantityToKeranjang(namaPelanggan, item.getNamaBahan());
                if (result == 1) {
                    oldQty++;
                } else if (result == 2) {
                    showPopup(stage,
                            "Stok habis",
                            "Stok untuk " + item.getNamaBahan() + " tidak mencukupi.");
                    break;
                } else {
                    showPopup(stage,
                            "Gagal",
                            "Terjadi kesalahan saat memperbarui jumlah.");
                    break;
                }
            }
        } else {
            int diff = oldQty - newQty;
            for (int i = 0; i < diff; i++) {
                int result = keranjangController.subtractBahanQuantityFromKeranjang(namaPelanggan, item.getNamaBahan());
                if (result == 1) {
                    oldQty--;
                    if (oldQty <= 0) {
                        reloadCartItems(parent, stage, userType, namaPelanggan);
                        refreshTotals(namaPelanggan);
                        return;
                    }
                } else if (result == 2) {
                    reloadCartItems(parent, stage, userType, namaPelanggan);
                    refreshTotals(namaPelanggan);
                    return;
                } else {
                    showPopup(stage,
                            "Gagal",
                            "Terjadi kesalahan saat memperbarui jumlah.");
                    break;
                }
            }
        }

        currentQtyRef[0] = oldQty;
        qtyField.setText(String.valueOf(oldQty));
        priceLbl.setText("Rp " + (item.getHargaBahan() * oldQty));
        refreshTotals(namaPelanggan);
    }

    private void showPopup(Stage stage, String title, String message) {
        Popup popup = new Popup();

        VBox box = new VBox(10);
        box.setPadding(new Insets(20));
        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 12;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 12, 0, 0, 3);"
        );
        box.setAlignment(Pos.CENTER);

        Label t = new Label(title);
        t.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));

        Label m = new Label(message);
        m.setFont(Font.font("Century Gothic", 14));
        m.setWrapText(true);

        Button ok = new Button("OK");
        ok.setFont(Font.font("Century Gothic", 13));
        ok.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 6 18 6 18;"
        );
        ok.setOnAction(e -> popup.hide());

        box.getChildren().addAll(t, m, ok);
        popup.getContent().add(box);

        popup.setAutoHide(true);
        popup.show(stage);
    }

    private void showConfirmPopup(Stage stage,
                                  String title,
                                  String message,
                                  Runnable onYes,
                                  Runnable onNo) {

        Popup popup = new Popup();

        VBox box = new VBox(14);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 20, 0, 0, 6);"
        );

        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));
        titleLbl.setTextFill(Color.web("#333"));

        Label msgLbl = new Label(message);
        msgLbl.setFont(Font.font("Century Gothic", 14));
        msgLbl.setWrapText(true);
        msgLbl.setMaxWidth(320);

        HBox btnRow = new HBox(12);
        btnRow.setAlignment(Pos.CENTER_RIGHT);

        Button noBtn = new Button("Tidak");
        noBtn.setFont(Font.font("Century Gothic", 14));
        noBtn.setStyle(
                "-fx-background-color: #999999;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 6 18;"
        );

        Button yesBtn = new Button("Iya");
        yesBtn.setFont(Font.font("Century Gothic", 14));
        yesBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 6 18;"
        );

        noBtn.setOnAction(e -> {
            popup.hide();
            if (onNo != null) onNo.run();
        });

        yesBtn.setOnAction(e -> {
            popup.hide();
            if (onYes != null) onYes.run();
        });

        btnRow.getChildren().addAll(noBtn, yesBtn);

        box.getChildren().addAll(titleLbl, msgLbl, btnRow);

        box.setOnMouseClicked(e -> e.consume());
        popup.getContent().add(box);
        popup.setAutoHide(true);

        popup.show(stage);

        double popupWidth = popup.getWidth();
        double popupHeight = popup.getHeight();
        double x = stage.getX() + (stage.getWidth() - popupWidth) / 2;
        double y = stage.getY() + (stage.getHeight() - popupHeight) / 2;
        popup.setX(x);
        popup.setY(y);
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
            profileLabel.setStyle("-fx-text-fill: blue;");

            profileLabel.setOnMouseClicked(e -> {
                HomePagePenjual profile = new HomePagePenjual();
                stage.setScene(profile.getHomePenjual(stage, userType, usernameText, usernameText, 200.00));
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
                    KeranjangPage.class.getResource("/User.jpg").toExternalForm()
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
