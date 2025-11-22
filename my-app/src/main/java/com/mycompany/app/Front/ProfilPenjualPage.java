package com.mycompany.app.Front;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Modality;
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.io.InputStream;

public class ProfilPenjualPage {
    private Stage ownerStage;

    private int totalQty = 0;
    private int totalHarga = 0;

    private HBox cartBar = null;
    private Label cartTextLabel;



    public Scene getProfilScene(Stage stage, String userType, String namaToko, Double jarak) {
        this.ownerStage = stage;

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f5f7;");

        // ================= NAVBAR ===================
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

        Label keranjangLabel = new Label("Keranjang");
        keranjangLabel.setTextFill(Color.WHITE);
        keranjangLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        HBox menuBox;

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            pesananLabel.setText("Pesanan");
            keranjangLabel.setVisible(true);
            keranjangLabel.setManaged(true);

            menuBox = new HBox(30, homeLabel, pesananLabel, saldoLabel, keranjangLabel);
        } else {
            pesananLabel.setText("Daftar Pesanan");
            keranjangLabel.setVisible(false);
            keranjangLabel.setManaged(false);

            menuBox = new HBox(30, homeLabel, pesananLabel, saldoLabel);
        }

        menuBox.setAlignment(Pos.CENTER);

        Label username = new Label(namaToko);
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
        root.setTop(navbar);

        homeLabel.setCursor(Cursor.HAND);
        pesananLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);
        keranjangLabel.setCursor(Cursor.HAND);

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            homeLabel.setOnMouseClicked(e -> {
                HomePage homePage = new HomePage();
                stage.setScene(homePage.getHomeScene(stage, userType, namaToko));
            });

            pesananLabel.setOnMouseClicked(e -> {
                PesananPage pesananPage = new PesananPage();
                stage.setScene(pesananPage.getDataPesananScene(stage, userType, namaToko));
            });

            saldoLabel.setOnMouseClicked(e -> {
                SaldoPage saldoPage = new SaldoPage();
                stage.setScene(saldoPage.getSaldoScene(stage, userType, namaToko));
            });

            keranjangLabel.setOnMouseClicked(e -> {
                KeranjangPage keranjangPage = new KeranjangPage();
                stage.setScene(keranjangPage.getKeranjangScene(stage, userType, namaToko));
            });

        } else {
            // ---- NAVBAR PENJUAL ----
            homeLabel.setOnMouseClicked(e -> {
                HomePage homePage = new HomePage();
                stage.setScene(homePage.getHomeScene(stage, userType, namaToko));
            });

            pesananLabel.setOnMouseClicked(e -> {
                DaftarPesananPage daftarPesananPage = new DaftarPesananPage();
                stage.setScene(daftarPesananPage.getDaftarPesananScene(stage, userType, namaToko));
            });

            saldoLabel.setOnMouseClicked(e -> {
                SaldoPage saldoPage = new SaldoPage();
                stage.setScene(saldoPage.getSaldoScene(stage, userType, namaToko));
            });
        }

        // ===== popup profile (tetap) =====
        Popup profilePopup = createProfilePopup(stage, namaToko, userType);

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

        VBox headerCard = new VBox(6);
        headerCard.setPadding(new Insets(18, 20, 18, 20));
        headerCard.setAlignment(Pos.TOP_LEFT);
        headerCard.setMaxWidth(800);
        headerCard.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 10, 0, 0, 3);"
        );

        Label namaTokoLabel = new Label(namaToko);
        namaTokoLabel.setTextFill(Color.web("#222222"));
        namaTokoLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 22));

        Label tipeLabel = new Label(userType + " • Kuliner Pematang Siantar");
        tipeLabel.setTextFill(Color.web("#777777"));
        tipeLabel.setFont(Font.font("Century Gothic", 12));

        HBox ratingJarakBox = new HBox(10);
        ratingJarakBox.setAlignment(Pos.CENTER_LEFT);

        Label ratingLabel = new Label("4.8 ★");
        ratingLabel.setTextFill(Color.web("#FFC107"));
        ratingLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));

        Label jumlahUlasanLabel = new Label("(128 ulasan)");
        jumlahUlasanLabel.setTextFill(Color.web("#777777"));
        jumlahUlasanLabel.setFont(Font.font("Century Gothic", 12));

        Label dotLabel = new Label("•");
        dotLabel.setTextFill(Color.web("#B0B0B0"));

        Label jarakLabel = new Label("Jarak: " + jarak + " km");
        jarakLabel.setTextFill(Color.web("#777777"));
        jarakLabel.setFont(Font.font("Century Gothic", 12));

        ratingJarakBox.getChildren().addAll(ratingLabel, jumlahUlasanLabel, dotLabel, jarakLabel);
        headerCard.getChildren().addAll(namaTokoLabel, tipeLabel, ratingJarakBox);

        Label ulasanTitle = new Label("Ulasan Pembeli");
        ulasanTitle.setTextFill(Color.web("#222222"));
        ulasanTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 18));

        Button ulasanButton = new Button("Lihat semua ulasan (128)");
        ulasanButton.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
        ulasanButton.setTextFill(Color.WHITE);
        ulasanButton.setCursor(Cursor.HAND);
        ulasanButton.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 8 18 8 18;"
        );

        ulasanButton.setOnMouseEntered(e ->
                ulasanButton.setStyle(
                        "-fx-background-color: #176030;" +
                                "-fx-background-radius: 20;" +
                                "-fx-padding: 8 18 8 18;"
                )
        );
        ulasanButton.setOnMouseExited(e ->
                ulasanButton.setStyle(
                        "-fx-background-color: #1f7a3b;" +
                                "-fx-background-radius: 20;" +
                                "-fx-padding: 8 18 8 18;"
                )
        );

        ulasanButton.setOnAction(e -> showReviewsPopup(stage, namaToko));

        Label menuTitle = new Label("Menu & Bahan Makanan");
        menuTitle.setTextFill(Color.web("#222222"));
        menuTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 18));

        VBox menuList = new VBox(16);
        menuList.setMaxWidth(800);

        menuList.getChildren().addAll(
                createFoodCard(
                        "BPK (Babi Panggang Karo)",
                        "Rp 35.000",
                        "Stok: 8 porsi",
                        "bpk.jpg",
                        "Daging babi panggang khas Karo dengan kulit garing, disajikan dengan daun ubi tumbuk dan sambal khas."
                ),
                createFoodCard(
                        "Mi Sop Kampung",
                        "Rp 18.000",
                        "Stok: 15 mangkuk",
                        "mi_sop.jpeg",
                        "Campuran mi kuning dan bihun dalam kuah kaldu ayam rempah, lengkap dengan suwiran ayam dan kerupuk merah."
                ),
                createFoodCard(
                        "Mi Keriting Siantar",
                        "Rp 22.000",
                        "Stok: 10 porsi",
                        "mi_siantar.jpg",
                        "Mi telur keriting khas Siantar dengan topping daging merah, pangsit, dan bawang goreng melimpah."
                )
        );

        centerBox.getChildren().addAll(headerCard, ulasanTitle, ulasanButton, menuTitle, menuList);

        ScrollPane mainScroll = new ScrollPane(centerBox);
        mainScroll.setFitToWidth(true);
        mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        mainScroll.setStyle("-fx-background-color: transparent;");

        StackPane wrapper = new StackPane();
        wrapper.getChildren().addAll(mainScroll);

        HBox cartBarUI = buildCartBar();
        cartBarUI.setVisible(false);

        StackPane.setAlignment(cartBarUI, Pos.BOTTOM_CENTER);
        StackPane.setMargin(cartBarUI, new Insets(0, 0, 20, 0));

        wrapper.getChildren().add(cartBarUI);

        root.setCenter(wrapper);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private void showReviewsPopup(Stage owner, String namaToko) {
        Stage dialog = new Stage();
        dialog.initOwner(owner);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Ulasan - " + namaToko);

        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-background-color: #f4f5f7;");

        Label title = new Label("Semua Ulasan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        VBox reviewList = new VBox(10);
        reviewList.setFillWidth(true);

        reviewList.getChildren().addAll(
                createReviewCard("Andi", "5.0", "Mi Sop-nya gurih banget, porsinya pas dan sate kerangnya mantap."),
                createReviewCard("Rina", "4.7", "BPK-nya garing di luar, juicy di dalam. Sambal darahnya nagih."),
                createReviewCard("Budi", "4.8", "Mi Keriting Siantar-nya autentik, topping daging merahnya banyak."),
                createReviewCard("Sari", "4.6", "Tempatnya bersih, pelayanan ramah. Porsinya mengenyangkan."),
                createReviewCard("Johan", "4.9", "Bumbu meresap banget, terutama di BPK. Recommended!")
        );

        ScrollPane scroll = new ScrollPane(reviewList);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color: transparent;");

        Button closeBtn = new Button("Tutup");
        closeBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        closeBtn.setTextFill(Color.WHITE);
        closeBtn.setCursor(Cursor.HAND);
        closeBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 18;" +
                        "-fx-padding: 6 18 6 18;"
        );
        closeBtn.setOnAction(e -> dialog.close());

        root.getChildren().addAll(title, scroll, closeBtn);

        Scene scene = new Scene(root, 420, 500);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private void showFoodDetailPopup(String namaMenu, String harga, int[] stokRef,
                                     String stokTemplate, Label stokLabelMain,
                                     String fileGambar, String deskripsi) {

        Stage dialog = new Stage();
        dialog.initOwner(ownerStage);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(namaMenu);

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f5f7;");
        root.setPadding(new Insets(15));

        HBox topBar = new HBox();
        topBar.setAlignment(Pos.CENTER_RIGHT);

        Label titleLabel = new Label(namaMenu);
        titleLabel.setTextFill(Color.web("#222222"));
        titleLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button closeBtn = new Button("✕");
        closeBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 12));
        closeBtn.setTextFill(Color.web("#555555"));
        closeBtn.setCursor(Cursor.HAND);
        closeBtn.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background-radius: 50;" +
                        "-fx-padding: 2 6 2 6;"
        );
        closeBtn.setOnAction(e -> dialog.close());

        topBar.getChildren().addAll(titleLabel, spacer, closeBtn);
        root.setTop(topBar);

        VBox centerBox = new VBox(10);
        centerBox.setAlignment(Pos.TOP_CENTER);
        centerBox.setPadding(new Insets(10, 0, 10, 0));

        ImageView imageView = loadFoodImage(fileGambar);
        imageView.setFitWidth(340);
        imageView.setFitHeight(220);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        Label hargaLabel = new Label(harga);
        hargaLabel.setTextFill(Color.web("#1f7a3b"));
        hargaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        Label stokLabelPopup = new Label(formatStokText(stokTemplate, stokRef[0]));
        stokLabelPopup.setTextFill(Color.web("#777777"));
        stokLabelPopup.setFont(Font.font("Century Gothic", 13));

        Label descLabel = new Label(deskripsi);
        descLabel.setWrapText(true);
        descLabel.setTextFill(Color.web("#555555"));
        descLabel.setFont(Font.font("Century Gothic", 13));

        centerBox.getChildren().addAll(imageView, hargaLabel, stokLabelPopup, descLabel);
        root.setCenter(centerBox);

        VBox bottomBox = new VBox(10);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(10, 0, 0, 0));

        HBox qtyRow = new HBox(8);
        qtyRow.setAlignment(Pos.CENTER);

        Label qtyText = new Label("Jumlah: ");
        qtyText.setTextFill(Color.web("#222222"));
        qtyText.setFont(Font.font("Century Gothic", 13));

        Button minusBtn = new Button("-");
        Button plusBtn = new Button("+");
        minusBtn.setCursor(Cursor.HAND);
        plusBtn.setCursor(Cursor.HAND);

        minusBtn.setStyle(
                "-fx-background-color: #e0e0e0;" +
                        "-fx-background-radius: 50;" +
                        "-fx-padding: 2 10 2 10;"
        );
        plusBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 50;" +
                        "-fx-padding: 2 10 2 10;"
        );

        Label qtyValue = new Label("1");
        qtyValue.setTextFill(Color.web("#222222"));
        qtyValue.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));

        final int[] qty = {1};
        minusBtn.setOnAction(e -> {
            if (qty[0] > 1) {
                qty[0]--;
                qtyValue.setText(String.valueOf(qty[0]));
            }
        });
        plusBtn.setOnAction(e -> {
            if (qty[0] < stokRef[0]) {
                qty[0]++;
                qtyValue.setText(String.valueOf(qty[0]));
            } else {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Maksimal stok");
                alert.setHeaderText(null);
                alert.setContentText(
                        "Jumlah pesanan sudah mencapai stok maksimal (" + stokRef[0] + ")."
                );
                alert.initOwner(ownerStage);
                alert.showAndWait();
            }
        });

        qtyRow.getChildren().addAll(qtyText, minusBtn, qtyValue, plusBtn);

        Button pesanBtn = new Button("Pesan");
        pesanBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
        pesanBtn.setTextFill(Color.WHITE);
        pesanBtn.setCursor(Cursor.HAND);
        pesanBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 8 30 8 30;"
        );

        pesanBtn.setOnAction(e -> {
            int qtyVal = qty[0];
            int currentStock = stokRef[0];

            if (qtyVal > currentStock) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Stok tidak cukup");
                alert.setHeaderText(null);
                alert.setContentText("Maaf, stok hanya " + currentStock + " untuk menu ini.");
                alert.initOwner(ownerStage);
                alert.showAndWait();
                return;
            }

            int hargaInt = parseHargaToInt(harga);

            stokRef[0] -= qtyVal;
            int newStock = stokRef[0];

            stokLabelMain.setText(formatStokText(stokTemplate, newStock));
            stokLabelPopup.setText(formatStokText(stokTemplate, newStock));

            totalQty += qtyVal;
            totalHarga += hargaInt * qtyVal;
            updateCartBar();

            dialog.close();
        });

        bottomBox.getChildren().addAll(qtyRow, pesanBtn);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 420, 520);
        dialog.setScene(scene);
        dialog.showAndWait();
    }

    private VBox createReviewCard(String nama, String rating, String isiUlasan) {
        VBox card = new VBox(4);
        card.setPadding(new Insets(10));
        card.setSpacing(4);
        card.setPrefWidth(360);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0, 0, 2);"
        );

        HBox header = new HBox(8);
        header.setAlignment(Pos.CENTER_LEFT);

        Label namaLabel = new Label(nama);
        namaLabel.setTextFill(Color.web("#222222"));
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));

        Label ratingLabel = new Label(rating + " ★");
        ratingLabel.setTextFill(Color.web("#FFC107"));
        ratingLabel.setFont(Font.font("Century Gothic", 12));

        header.getChildren().addAll(namaLabel, ratingLabel);

        Label ulasanLabel = new Label(isiUlasan);
        ulasanLabel.setTextFill(Color.web("#555555"));
        ulasanLabel.setFont(Font.font("Century Gothic", 12));
        ulasanLabel.setWrapText(true);

        card.getChildren().addAll(header, ulasanLabel);
        return card;
    }

    private VBox createFoodCard(String namaMenu, String harga, String stok,
                                String fileGambar, String deskripsi) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 18;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);"
        );
        card.setPrefWidth(800);
        card.setCursor(Cursor.HAND);

        ImageView imageView = loadFoodImage(fileGambar);
        imageView.setFitWidth(320);
        imageView.setFitHeight(200);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        VBox textBox = new VBox(2);
        textBox.setAlignment(Pos.TOP_LEFT);
        textBox.setPadding(new Insets(8, 4, 4, 4));

        Label namaLabel = new Label(namaMenu);
        namaLabel.setTextFill(Color.web("#222222"));
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 16));

        Label hargaLabel = new Label(harga);
        hargaLabel.setTextFill(Color.web("#1f7a3b"));
        hargaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));

        int initialStock = parseStokToInt(stok);
        int[] stokRef = new int[]{initialStock};

        Label stokLabel = new Label(formatStokText(stok, stokRef[0]));
        stokLabel.setTextFill(Color.web("#777777"));
        stokLabel.setFont(Font.font("Century Gothic", 12));

        textBox.getChildren().addAll(namaLabel, hargaLabel, stokLabel);

        card.getChildren().addAll(imageView, textBox);

        card.setOnMouseClicked(e ->
                showFoodDetailPopup(
                        namaMenu,
                        harga,
                        stokRef,
                        stok,
                        stokLabel,
                        fileGambar,
                        deskripsi
                )
        );

        return card;
    }

    private HBox buildCartBar() {
        if (cartBar != null) return cartBar;

        cartBar = new HBox();
        cartBar.setAlignment(Pos.CENTER);
        cartBar.setSpacing(8);
        cartBar.setPadding(new Insets(6, 20, 6, 20));
        cartBar.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 999;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 2);"
        );

        cartTextLabel = new Label();
        cartTextLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        cartTextLabel.setTextFill(Color.WHITE);

        cartBar.getChildren().add(cartTextLabel);

        cartBar.setPrefWidth(800);
        cartBar.setPrefHeight(40);
        cartBar.setMaxWidth(Region.USE_PREF_SIZE);
        cartBar.setMaxHeight(Region.USE_PREF_SIZE);
        cartBar.setMinHeight(Region.USE_PREF_SIZE);

        return cartBar;
    }

    private void updateCartBar() {
        if (cartBar == null) return;
        cartTextLabel.setText("Keranjang • " + totalQty + " Hidangan   Rp" + totalHarga);
        cartBar.setVisible(true);
    }

    private int parseHargaToInt(String harga) {
        String cleaned = harga.replace("Rp", "")
                .replace(".", "")
                .replace(",", "")
                .trim();
        try {
            return Integer.parseInt(cleaned);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private int parseStokToInt(String stok) {
        String cleaned = stok
                .replace("Stok", "")
                .replace("stok", "")
                .replace(":", "")
                .replaceAll("[^0-9]", "")
                .trim();

        try {
            return Integer.parseInt(cleaned);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String formatStokText(String original, int value) {
        int firstDigit = -1, lastDigit = -1;
        for (int i = 0; i < original.length(); i++) {
            char c = original.charAt(i);
            if (Character.isDigit(c)) {
                if (firstDigit == -1) firstDigit = i;
                lastDigit = i;
            }
        }
        if (firstDigit == -1) {
            return "Stok: " + value;
        }
        String prefix = original.substring(0, firstDigit);
        String suffix = original.substring(lastDigit + 1);
        return prefix + value + suffix;
    }

    private ImageView loadFoodImage(String filename) {
        String path = "/ProfilPenjual/" + filename;
        Image image;

        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) {
                throw new IllegalArgumentException("Resource not found: " + path);
            }
            image = new Image(is);
        } catch (Exception e) {
            image = new Image("https://via.placeholder.com/320x200?text=No+Image");
        }

        return new ImageView(image);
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
                    ProfilPenjualPage.class.getResource("/User.jpg").toExternalForm()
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
