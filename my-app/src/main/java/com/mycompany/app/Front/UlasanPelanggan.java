package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.Penjual;
import com.mycompany.app.Back.DAO.Pesanan;
import com.mycompany.app.Back.DAO.Ulasan;
import com.mycompany.app.Back.DAO.UlasanDAO;
import com.mycompany.app.Back.Logic.PesananController;
import com.mycompany.app.Back.Logic.UlasanController;
import com.mycompany.app.Back.Logic.WaktuTanggalController;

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
import javafx.stage.Popup;
import javafx.stage.Stage;

import java.io.InputStream;
import java.util.List;

public class UlasanPelanggan {

    private Stage ownerStage;

    // ===== CONTROLLER & DAO BACKEND =====
    private PesananController pesananController = new PesananController();
    private UlasanController ulasanController = new UlasanController();
    private com.mycompany.app.Back.DAO.PenjualDAO penjualDAO = new com.mycompany.app.Back.DAO.PenjualDAO();
    private UlasanDAO ulasanDAO = new UlasanDAO();

    // DATA PER PESANAN (SATU BARIS DI LIST)
    private static class OrderData {
        int idPesanan;
        String namaToko;
        String hargaText;
        String tanggalWaktu;
        boolean reviewed;
        int rating; // 1–5

        OrderData(int idPesanan, String toko, String harga, String tglJam, boolean reviewed, int rating) {
            this.idPesanan = idPesanan;
            this.namaToko = toko;
            this.hargaText = harga;
            this.tanggalWaktu = tglJam;
            this.reviewed = reviewed;
            this.rating = rating;
        }
    }

    public Scene getUlasanScene(Stage stage, String userType, String usernameStr) {
        this.ownerStage = stage;

        // ROOT
        StackPane root = new StackPane();
        BorderPane mainRoot = new BorderPane();
        root.getChildren().add(mainRoot);
        root.setStyle("-fx-background-color: #f4f5f7;");

        // ================== NAVBAR (SAMA POLA DENGAN HOMEPAGE) ==================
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
        extraMenuLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label pesananUlasanLabel = new Label("Pesanan");
        pesananUlasanLabel.setTextFill(Color.WHITE);
        pesananUlasanLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        pesananUlasanLabel.setStyle("-fx-underline: true;");

        boolean isPelanggan = "Pelanggan".equalsIgnoreCase(userType);
        if (isPelanggan) {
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

        if (isPelanggan) {
            pesananLabel.setOnMouseClicked(e -> {
                PesananPage pesananPage = new PesananPage();
                stage.setScene(pesananPage.getDataPesananScene(stage, userType, usernameStr));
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

        if (isPelanggan) {
            extraMenuLabel.setCursor(Cursor.HAND);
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

        // ================== CONTENT ==================
        VBox content = new VBox(20);
        content.setPadding(new Insets(30, 60, 40, 60));
        content.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Riwayat Pesanan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 22));

        VBox listBox = new VBox(14);
        listBox.setMaxWidth(800);

        // ======== AMBIL DATA PESANAN DARI BACKEND ========
        List<Pesanan> listPesanan = pesananController.getRiwayatPesanan(usernameStr);

        if (listPesanan == null || listPesanan.isEmpty()) {
            Label empty = new Label("Belum ada pesanan yang selesai.");
            empty.setFont(Font.font("Century Gothic", 14));
            empty.setTextFill(Color.GRAY);
            listBox.getChildren().add(empty);
        } else {
            for (Pesanan p : listPesanan) {
                // Hanya pesanan yang DONE yang boleh diberi ulasan
                if (p.getStatusPesanan() != Pesanan.statusPesananEnum.DONE.ordinal()) {
                    continue;
                }

                Penjual penjual = penjualDAO.searchPenjualByID(p.getIdPenjual());
                String namaToko = (penjual != null ? penjual.getNamaPenjual() : "Toko #" + p.getIdPenjual());

                String hargaText = "Rp " + p.getTotalHargaPesanan();
                String tanggal = p.getTanggalPesanan();  // format sudah dari DB

                Ulasan ulasan = ulasanDAO.searchUlasanByIDPesanan(p.getIdPesanan());
                boolean reviewed = false;
                int rating = 0;

                if (ulasan != null && ulasan.getRatingUlasan() > 0) {
                    reviewed = true;
                    rating = (int) Math.round(ulasan.getRatingUlasan());
                }

                OrderData od = new OrderData(
                        p.getIdPesanan(),
                        namaToko,
                        hargaText,
                        tanggal,
                        reviewed,
                        rating
                );
                listBox.getChildren().add(createOrderCard(od));
            }

            if (listBox.getChildren().isEmpty()) {
                Label empty = new Label("Belum ada pesanan yang selesai.");
                empty.setFont(Font.font("Century Gothic", 14));
                empty.setTextFill(Color.GRAY);
                listBox.getChildren().add(empty);
            }
        }

        content.getChildren().addAll(title, listBox);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color: transparent;");

        mainRoot.setTop(navbar);
        mainRoot.setCenter(scroll);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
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

    private HBox createOrderCard(OrderData order) {
        HBox card = new HBox();
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(12, 18, 12, 18));
        card.setSpacing(16);
        card.setMaxWidth(800);
        card.setStyle("-fx-background-color: white;-fx-background-radius: 999;-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 6, 0, 0, 2);");

        VBox leftBox = new VBox(4);
        leftBox.setAlignment(Pos.CENTER_LEFT);

        Label tokoLabel = new Label(order.namaToko);
        tokoLabel.setTextFill(Color.web("#222222"));
        tokoLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 15));

        Label hargaLabel = new Label(order.hargaText);
        hargaLabel.setTextFill(Color.web("#1f7a3b"));
        hargaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));

        Label tglLabel = new Label(order.tanggalWaktu);
        tglLabel.setTextFill(Color.web("#777777"));
        tglLabel.setFont(Font.font("Century Gothic", 12));

        leftBox.getChildren().addAll(tokoLabel, hargaLabel, tglLabel);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox rightBox = new HBox();
        rightBox.setAlignment(Pos.CENTER_RIGHT);

        updateRightSide(order, rightBox);

        card.getChildren().addAll(leftBox, spacer, rightBox);
        return card;
    }

    private void updateRightSide(OrderData order, HBox rightBox) {
        rightBox.getChildren().clear();
        if (order.reviewed) {
            HBox stars = buildStarRow(order.rating);
            rightBox.getChildren().add(stars);
        } else {
            Button ulasBtn = new Button("Ulas");
            ulasBtn.setCursor(Cursor.HAND);
            ulasBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
            ulasBtn.setTextFill(Color.web("#1f7a3b"));
            ulasBtn.setStyle("-fx-background-color: white;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 4 18 4 18;");
            ulasBtn.setOnMouseEntered(e -> ulasBtn.setStyle("-fx-background-color: #eaf5ee;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 4 18 4 18;"));
            ulasBtn.setOnMouseExited(e -> ulasBtn.setStyle("-fx-background-color: white;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 4 18 4 18;"));
            ulasBtn.setOnAction(e -> showWriteReviewPopup(order, () -> updateRightSide(order, rightBox)));
            rightBox.getChildren().add(ulasBtn);
        }
    }

    private HBox buildStarRow(int rating) {
        HBox starBox = new HBox(2);
        starBox.setAlignment(Pos.CENTER_RIGHT);
        for (int i = 0; i < 5; i++) {
            Label star = new Label(i < rating ? "★" : "☆");
            star.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));
            star.setTextFill(Color.web("#FFC107"));
            starBox.getChildren().add(star);
        }
        return starBox;
    }

    private void showWriteReviewPopup(OrderData order, Runnable afterSubmit) {
        StackPane root = (StackPane) ownerStage.getScene().getRoot();

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.45);");
        overlay.setAlignment(Pos.CENTER);

        VBox card = new VBox(16);
        card.setPadding(new Insets(18));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle("-fx-background-color: white;-fx-background-radius: 16;");
        card.setMaxWidth(310);
        card.setMinWidth(280);

        HBox topRow = new HBox();
        topRow.setAlignment(Pos.CENTER_RIGHT);

        Button closeBtn = new Button("✕");
        closeBtn.setCursor(Cursor.HAND);
        closeBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));
        closeBtn.setStyle("-fx-background-color: transparent;-fx-text-fill: #777;");
        closeBtn.setOnAction(e -> root.getChildren().remove(overlay));

        topRow.getChildren().add(closeBtn);

        Label title = new Label("Bagaimana pengalamanmu?");
        title.setTextFill(Color.web("#222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));

        HBox starRow = new HBox(6);
        starRow.setAlignment(Pos.CENTER);

        Label[] stars = new Label[5];
        int[] selected = {0};

        for (int i = 0; i < 5; i++) {
            final int idx = i;
            Label s = new Label("☆");
            s.setFont(Font.font("Century Gothic", FontWeight.BOLD, 24));
            s.setTextFill(Color.web("#FFC107"));
            s.setCursor(Cursor.HAND);
            s.setOnMouseClicked(ev -> {
                selected[0] = idx + 1;
                for (int j = 0; j < 5; j++) stars[j].setText(j <= idx ? "★" : "☆");
            });
            stars[i] = s;
            starRow.getChildren().add(s);
        }

        Label reviewLabel = new Label("Tulis ulasanmu (opsional):");
        reviewLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        reviewLabel.setTextFill(Color.web("#222"));

        javafx.scene.control.TextArea reviewArea = new javafx.scene.control.TextArea();
        reviewArea.setPromptText("Ketik ulasan di sini (boleh dikosongkan)...");
        reviewArea.setFont(Font.font("Century Gothic", 12));
        reviewArea.setWrapText(true);
        reviewArea.setPrefRowCount(3);
        reviewArea.setStyle("-fx-background-radius: 10;");

        Label tagTitle = new Label("Pilih hal yang kamu suka:");
        tagTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        tagTitle.setTextFill(Color.web("#222"));

        HBox tagRow1 = new HBox(8);
        tagRow1.setAlignment(Pos.CENTER);
        HBox tagRow2 = new HBox(8);
        tagRow2.setAlignment(Pos.CENTER);

        Button tag1 = buildTagChip("Bahan Makanan Segar");
        Button tag2 = buildTagChip("Packing rapi");
        Button tag3 = buildTagChip("Harga Murah");
        Button tag4 = buildTagChip("Higenis");

        tagRow1.getChildren().addAll(tag1, tag2);
        tagRow2.getChildren().addAll(tag3, tag4);

        Button kirim = new Button("Kirim");
        kirim.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
        kirim.setTextFill(Color.WHITE);
        kirim.setCursor(Cursor.HAND);
        kirim.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 20;-fx-padding: 8 22 8 22;");

        kirim.setOnAction(ev -> {
            if (selected[0] == 0) {
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setHeaderText(null);
                a.setTitle("Rating belum dipilih");
                a.setContentText("Silakan pilih rating bintang dahulu.");
                a.showAndWait();
                return;
            }

            String isiUlasan = reviewArea.getText().trim();
            String tanggal = WaktuTanggalController.getCurrentDate();

            // 1. Buat ulasan kalau belum ada (isi teks boleh kosong)
            int createRes = ulasanController.createUlasanController(order.idPesanan, isiUlasan, tanggal);
            // createRes == 2 artinya sudah ada ulasan, nggak apa-apa

            // 2. Isi rating (wajib)
            int ratingRes = ulasanController.fillRatingUlasanController(order.idPesanan, selected[0]);
            if (ratingRes == 2) {
                Alert a = new Alert(Alert.AlertType.INFORMATION);
                a.setHeaderText(null);
                a.setTitle("Ulasan sudah ada");
                a.setContentText("Kamu sudah pernah memberi rating untuk pesanan ini.");
                a.showAndWait();
            }

            order.reviewed = true;
            order.rating = selected[0];

            afterSubmit.run();
            root.getChildren().remove(overlay);
        });

        overlay.setOnMouseClicked(e -> {
            if (!card.isHover()) root.getChildren().remove(overlay);
        });

        card.getChildren().addAll(
                topRow,
                title,
                starRow,
                reviewLabel,
                reviewArea,
                tagTitle,
                tagRow1,
                tagRow2,
                kirim
        );

        overlay.getChildren().add(card);
        root.getChildren().add(overlay);
    }

    private Button buildTagChip(String text) {
        Button chip = new Button(text);
        chip.setCursor(Cursor.HAND);
        chip.setFont(Font.font("Century Gothic", 12));
        chip.setTextFill(Color.web("#1f7a3b"));
        chip.setStyle("-fx-background-color: #eaf5ee;-fx-background-radius: 20;-fx-padding: 4 10 4 10;");
        chip.setUserData(Boolean.FALSE);
        chip.setOnAction(e -> {
            boolean selected = !((Boolean) chip.getUserData());
            chip.setUserData(selected);
            if (selected) {
                chip.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 20;-fx-padding: 4 10 4 10;-fx-text-fill: white;");
                chip.setTextFill(Color.WHITE);
            } else {
                chip.setStyle("-fx-background-color: #eaf5ee;-fx-background-radius: 20;-fx-padding: 4 10 4 10;");
                chip.setTextFill(Color.web("#1f7a3b"));
            }
        });
        return chip;
    }

    private ImageView loadFoodImageDummy(String filename) {
        String path = "/ProfilPenjual/" + filename;
        Image image;
        try {
            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) throw new IllegalArgumentException("Resource not found: " + path);
            image = new Image(is);
        } catch (Exception e) {
            image = new Image("https://via.placeholder.com/320x200?text=No+Image");
        }
        return new ImageView(image);
    }

    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {
            Image userImg = new Image(UlasanPelanggan.class.getResource("/User.jpg").toExternalForm());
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
