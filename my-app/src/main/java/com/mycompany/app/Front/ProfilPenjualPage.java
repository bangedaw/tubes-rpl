package com.mycompany.app.Front;

import com.mycompany.app.Front.PesananPage;
import com.mycompany.app.Front.DaftarPesananPage;
import com.mycompany.app.Back.DAO.Bahan;
import com.mycompany.app.Back.Logic.TokoController;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Bounds;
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
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Popup;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.InputStream;
import java.util.List;

public class ProfilPenjualPage {
    private Stage ownerStage;
    private VBox menuList;

    // backend controller
    private TokoController tokoController = new TokoController();

    // ====== CONTEXT LOGIN & TOKO ======
    private boolean isPelanggan;
    private String currentUserType;
    private String currentUserName;  // nama akun yang login
    private String currentNamaToko;  // nama toko yang sedang dilihat = nama penjual
    private Double currentJarak;

    public Scene getProfilScene(Stage stage, String userType, String userName, String namaToko, Double jarak) {
        this.ownerStage = stage;

        this.currentUserType = userType;
        this.currentUserName = userName;
        this.currentNamaToko = namaToko;
        this.currentJarak = jarak;
        this.isPelanggan = "Pelanggan".equalsIgnoreCase(userType);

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

        // ---- MENU LABELS (PERSIS STRUKTUR HOMEPAGE) ----
        Label homeLabel = new Label("Home");
        homeLabel.setTextFill(Color.WHITE);
        homeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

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
        pesananUlasanLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        // Mode tergantung userType (Pelanggan / Penjual)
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

        Label usernameLabel = new Label(currentUserName);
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

        // ====== NAVIGATION HANDLERS ======
        homeLabel.setCursor(Cursor.HAND);
        pesananLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);
        extraMenuLabel.setCursor(isPelanggan ? Cursor.HAND : Cursor.DEFAULT);
        pesananUlasanLabel.setCursor(isPelanggan ? Cursor.HAND : Cursor.DEFAULT);

        // Home -> HomePage
        homeLabel.setOnMouseClicked(e -> {
            HomePage homePage = new HomePage();
            stage.setScene(homePage.getHomeScene(stage, currentUserType, currentUserName));
        });

        // Pesanan
        if (isPelanggan) {
            pesananLabel.setOnMouseClicked(e -> {
                PesananPage pesananPage = new PesananPage();
                stage.setScene(pesananPage.getDataPesananScene(stage, currentUserType, currentUserName));
            });

            pesananUlasanLabel.setOnMouseClicked(e -> {
                UlasanPelanggan ulasanPage = new UlasanPelanggan();
                stage.setScene(ulasanPage.getUlasanScene(stage, currentUserType, currentUserName));
            });
        } else {
            pesananLabel.setOnMouseClicked(e -> {
                DaftarPesananPage daftarPesananPage = new DaftarPesananPage();
                stage.setScene(daftarPesananPage.getDaftarPesananScene(stage, currentUserType, currentUserName));
            });
        }

        // Saldo
        saldoLabel.setOnMouseClicked(e -> {
            SaldoPage saldoPage = new SaldoPage();
            stage.setScene(saldoPage.getSaldoScene(stage, currentUserType, currentUserName));
        });

        // Keranjang (hanya Pelanggan)
        if (isPelanggan) {
            extraMenuLabel.setOnMouseClicked(e -> {
                KeranjangPage keranjangPage = new KeranjangPage();
                stage.setScene(keranjangPage.getKeranjangScene(stage, currentUserType, currentUserName));
            });
        }

        // Popup profile (sama kayak HomePage)
        Popup profilePopup = createProfilePopup(stage, currentUserName, currentUserType);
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

        // ================== CONTENT ATAS ==================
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

        Label tipeLabel = new Label(
        // optional: supaya header nggak tulis "Pelanggan • ..." waktu yang dikunjungi itu toko
        (isPelanggan ? "Penjual" : userType) + " • Kuliner Pematang Siantar"
        );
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

        Label jarakLabel = new Label();
        jarakLabel.setTextFill(Color.web("#777777"));
        jarakLabel.setFont(Font.font("Century Gothic", 12));

        // ===== LOGIKA TAMPIL JARAK =====
        if (isPelanggan) {
            // kalau null atau NaN -> tampil "-" biar nggak jelek
            if (jarak != null && !jarak.isNaN()) {
                jarakLabel.setText(String.format("Jarak: %.2f km", jarak));
            } else {
                jarakLabel.setText("Jarak: -");
            }
        } else {
            // mode Penjual: dot dan jarak disembunyikan
            dotLabel.setVisible(false);
            dotLabel.setManaged(false);
            jarakLabel.setVisible(false);
            jarakLabel.setManaged(false);
        }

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

        ulasanButton.setOnMouseEntered(e -> ulasanButton.setStyle(
                "-fx-background-color: #176030;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 8 18 8 18;"
        ));
        ulasanButton.setOnMouseExited(e -> ulasanButton.setStyle(
                "-fx-background-color: #1f7a3b;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 8 18 8 18;"
        ));
        ulasanButton.setOnAction(e -> showReviewsPopup(stage, namaToko));

        Label menuTitle = new Label("Menu & Bahan Makanan");
        menuTitle.setTextFill(Color.web("#222222"));
        menuTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 18));

        // ================== LIST MENU (DARI DB) ==================
        menuList = new VBox(16);
        menuList.setMaxWidth(800);

        loadMenuFromDB();   // <-- ambil data bahan dari backend

        centerBox.getChildren().addAll(headerCard, ulasanTitle, ulasanButton, menuTitle, menuList);

        ScrollPane mainScroll = new ScrollPane(centerBox);
        mainScroll.setFitToWidth(true);
        mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        mainScroll.setStyle("-fx-background-color: transparent;");

        mainRoot.setTop(navbar);

        StackPane wrapper = new StackPane();
        wrapper.getChildren().add(mainScroll);
        mainRoot.setCenter(wrapper);

        // ================== TOMBOL + (HANYA PENJUAL) ==================
        Button addMenuBtn = new Button("+");
        addMenuBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 24));
        addMenuBtn.setTextFill(Color.WHITE);
        addMenuBtn.setCursor(Cursor.HAND);
        addMenuBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                "-fx-background-radius: 999;" +
                "-fx-min-width: 56;" +
                "-fx-min-height: 56;" +
                "-fx-max-width: 56;" +
                "-fx-max-height: 56;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 3);"
        );

        addMenuBtn.setOnMouseEntered(e -> addMenuBtn.setStyle(
                "-fx-background-color: #176030;" +
                "-fx-background-radius: 999;" +
                "-fx-min-width: 56;" +
                "-fx-min-height: 56;" +
                "-fx-max-width: 56;" +
                "-fx-max-height: 56;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 3);"
        ));
        addMenuBtn.setOnMouseExited(e -> addMenuBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                "-fx-background-radius: 999;" +
                "-fx-min-width: 56;" +
                "-fx-min-height: 56;" +
                "-fx-max-width: 56;" +
                "-fx-max-height: 56;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 3);"
        ));
        addMenuBtn.setOnAction(e -> showAddMenuPopup());

        if (!isPelanggan) {
            root.getChildren().add(addMenuBtn);
            StackPane.setAlignment(addMenuBtn, Pos.BOTTOM_RIGHT);
            StackPane.setMargin(addMenuBtn, new Insets(0, 24, 24, 0));
        }

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    // === muat semua bahan toko dari DB ===
    private void loadMenuFromDB() {
        menuList.getChildren().clear();

        // tentukan nama penjual untuk backend
        String namaPenjualBackend = isPelanggan ? currentNamaToko : currentUserName;

        try {
            List<Bahan> list = tokoController.getAllBahanToko(namaPenjualBackend);

            if (list == null || list.isEmpty()) {
                Label empty = new Label("Belum ada menu terdaftar.");
                empty.setFont(Font.font("Century Gothic", 13));
                empty.setTextFill(Color.GRAY);
                menuList.getChildren().add(empty);
                return;
            }

            for (Bahan b : list) {
                menuList.getChildren().add(
                        createFoodCard(
                                b.getNamaBahan(),
                                formatRupiah(b.getHarga()),
                                "Stok: " + b.getStok() + " porsi",
                                b.getDeskripsiBahan(),
                                b.getImagePath(),
                                true,
                                b
                        )
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            Label error = new Label("Gagal memuat menu.");
            error.setFont(Font.font("Century Gothic", 13));
            error.setTextFill(Color.RED);
            menuList.getChildren().add(error);
        }
    }

    // ================== POPUP PROFILE (KAYAK HOMEPAGE) ==================
    private Popup createProfilePopup(Stage stage,
                                     String usernameText,
                                     String userType) {
        Popup popup = new Popup();
        boolean isPelangganLocal = "Pelanggan".equalsIgnoreCase(userType);

        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(20, 40, 20, 40));
        box.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 6;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 4);"
        );

        if (isPelangganLocal) {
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
            profileLabel.setStyle(
                    "-fx-text-fill: 'blue'"
            );

            profileLabel.setOnMouseClicked(e -> {
                ProfilPenjualPage profile = new ProfilPenjualPage();
                stage.setScene(profile.getProfilScene(
                        stage,
                        currentUserType,
                        currentUserName,
                        currentNamaToko,
                        currentJarak == null ? 0.0 : currentJarak
                ));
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

    // ================== POPUP ULASAN ==================
    private void showReviewsPopup(Stage owner, String namaToko) {
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setAlignment(Pos.CENTER);

        VBox popup = new VBox(15);
        popup.setPadding(new Insets(20));
        popup.setAlignment(Pos.TOP_CENTER);
        popup.setStyle("-fx-background-color: white;-fx-background-radius: 20;");

        Label title = new Label("Semua Ulasan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        VBox reviewList = new VBox(14);
        reviewList.setFillWidth(true);

        reviewList.getChildren().addAll(
                createReviewCard("Andi", 5, "Mi Sop-nya gurih banget, porsinya pas dan sate kerangnya mantap.", ""),
                createReviewCard("Rina", 4, "BPK-nya garing di luar, juicy di dalam. Sambal darahnya nagih.", "Makasih kak Rina, kami selalu panggang fresh setiap hari. Salam buat keluarga ya!"),
                createReviewCard("Budi", 5, "Mi Keriting Siantar-nya autentik, topping daging merahnya banyak.", ""),
                createReviewCard("Sari", 4, "Tempatnya bersih, pelayanan ramah. Porsinya mengenyangkan.", "Terima kasih kak Sari sudah mampir, kami akan terus jaga kebersihan dan pelayanan 😊")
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
        closeBtn.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 18;-fx-padding: 6 18 6 18;");
        closeBtn.setOnAction(e -> ((StackPane) ownerStage.getScene().getRoot()).getChildren().remove(overlay));

        popup.getChildren().addAll(title, scroll, closeBtn);

        overlay.getChildren().add(popup);
        ((StackPane) ownerStage.getScene().getRoot()).getChildren().add(overlay);
    }

    private VBox createReviewCard(String nama, int rating, String isiUlasan, String balasanPenjualAwal) {
        VBox card = new VBox(8);
        card.setPadding(new Insets(12));
        card.setSpacing(8);
        card.setPrefWidth(420);
        card.setStyle("-fx-background-color: white;-fx-background-radius: 16;-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0, 0, 2);");

        Label namaLabel = new Label(nama);
        namaLabel.setTextFill(Color.web("#222222"));
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));

        HBox starBox = new HBox(2);
        for (int i = 0; i < 5; i++) {
            Label star = new Label(i < rating ? "★" : "☆");
            star.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
            star.setTextFill(Color.web("#FFC107"));
            starBox.getChildren().add(star);
        }

        HBox header = new HBox(10, namaLabel, starBox);
        header.setAlignment(Pos.CENTER_LEFT);

        Label ulasanLabel = new Label(isiUlasan);
        ulasanLabel.setTextFill(Color.web("#555555"));
        ulasanLabel.setFont(Font.font("Century Gothic", 12));
        ulasanLabel.setWrapText(true);

        VBox replyBox = new VBox(4);
        replyBox.setPadding(new Insets(8));
        replyBox.setStyle("-fx-background-color: #f2f3f5;-fx-background-radius: 10;");

        Label replyTitle = new Label("Balasan Penjual");
        replyTitle.setTextFill(Color.web("#1f7a3b"));
        replyTitle.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 12));

        Label replyText = new Label(balasanPenjualAwal == null ? "" : balasanPenjualAwal);
        replyText.setTextFill(Color.web("#555555"));
        replyText.setFont(Font.font("Century Gothic", 12));
        replyText.setWrapText(true);

        replyBox.getChildren().addAll(replyTitle, replyText);

        boolean adaBalasanAwal = balasanPenjualAwal != null && !balasanPenjualAwal.trim().isEmpty();
        replyBox.setVisible(adaBalasanAwal);
        replyBox.setManaged(adaBalasanAwal);

        Button replyBtn = new Button("Balas");
        replyBtn.setCursor(Cursor.HAND);
        replyBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 12));
        replyBtn.setTextFill(Color.web("#1f7a3b"));
        replyBtn.setStyle("-fx-background-color: white;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 3 14 3 14;");
        replyBtn.setOnMouseEntered(e -> replyBtn.setStyle("-fx-background-color: #eaf5ee;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 3 14 3 14;"));
        replyBtn.setOnMouseExited(e -> replyBtn.setStyle("-fx-background-color: white;-fx-border-color: #1f7a3b;-fx-border-radius: 999;-fx-background-radius: 999;-fx-padding: 3 14 3 14;"));
        replyBtn.setOnAction(e -> showReplyPopup(replyText, replyBox, replyBtn));

        HBox bottomRow = new HBox();
        bottomRow.setAlignment(Pos.CENTER_RIGHT);
        bottomRow.getChildren().add(replyBtn);

        if (adaBalasanAwal) {
            replyBtn.setVisible(false);
            replyBtn.setManaged(false);
        }

        card.getChildren().addAll(header, ulasanLabel, replyBox, bottomRow);
        return card;
    }

    private void showReplyPopup(Label replyText, VBox replyBox, Button replyBtn) {
        StackPane root = (StackPane) ownerStage.getScene().getRoot();

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setAlignment(Pos.CENTER);

        VBox popup = new VBox(10);
        popup.setPadding(new Insets(16));
        popup.setAlignment(Pos.TOP_CENTER);
        popup.setStyle("-fx-background-color: white;-fx-background-radius: 16;");

        Label title = new Label("Tulis balasan untuk ulasan ini");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));

        TextArea textArea = new TextArea();
        textArea.setPromptText("Ketik balasanmu di sini...");
        textArea.setWrapText(true);
        textArea.setPrefRowCount(3);
        textArea.setFont(Font.font("Century Gothic", 12));

        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER_RIGHT);

        Button batalBtn = new Button("Batal");
        batalBtn.setFont(Font.font("Century Gothic", 12));
        batalBtn.setCursor(Cursor.HAND);
        batalBtn.setStyle("-fx-background-color: #e0e0e0;-fx-background-radius: 14;-fx-padding: 4 12 4 12;");
        batalBtn.setOnAction(e -> root.getChildren().remove(overlay));

        Button kirimBtn = new Button("Kirim");
        kirimBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 12));
        kirimBtn.setTextFill(Color.WHITE);
        kirimBtn.setCursor(Cursor.HAND);
        kirimBtn.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 14;-fx-padding: 4 16 4 16;");

        kirimBtn.setOnAction(e -> {
            String balasan = textArea.getText().trim();
            if (balasan.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.initOwner(ownerStage);
                alert.setTitle("Balasan kosong");
                alert.setHeaderText(null);
                alert.setContentText("Silakan isi balasan terlebih dahulu.");
                alert.showAndWait();
                return;
            }

            replyText.setText(balasan);
            replyBox.setVisible(true);
            replyBox.setManaged(true);

            replyBtn.setVisible(false);
            replyBtn.setManaged(false);

            root.getChildren().remove(overlay);
        });

        buttonRow.getChildren().addAll(batalBtn, kirimBtn);

        popup.getChildren().addAll(title, textArea, buttonRow);
        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

    // ================== POPUP TAMBAH MENU (TERHUBUNG BACKEND) ==================
    private void showAddMenuPopup() {
        StackPane root = (StackPane) ownerStage.getScene().getRoot();

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setAlignment(Pos.CENTER);

        VBox popup = new VBox(12);
        popup.setPadding(new Insets(18));
        popup.setAlignment(Pos.TOP_CENTER);
        popup.setStyle("-fx-background-color: white;-fx-background-radius: 18;");
        popup.setMaxWidth(360);

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_RIGHT);

        Label title = new Label("Tambah Bahan / Menu Baru");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label closeX = new Label("✕");
        closeX.setTextFill(Color.web("#777777"));
        closeX.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        closeX.setCursor(Cursor.HAND);
        closeX.setOnMouseEntered(e -> closeX.setTextFill(Color.web("#111111")));
        closeX.setOnMouseExited(e -> closeX.setTextFill(Color.web("#777777")));
        closeX.setOnMouseClicked(e -> root.getChildren().remove(overlay));

        header.getChildren().addAll(title, spacer, closeX);

        VBox form = new VBox(8);
        form.setAlignment(Pos.TOP_LEFT);

        Label namaLabel = new Label("Nama bahan / menu");
        namaLabel.setFont(Font.font("Century Gothic", 12));
        TextField namaField = new TextField();
        namaField.setPromptText("Contoh: Mi Sop Kampung");
        namaField.setFont(Font.font("Century Gothic", 12));

        Label hargaLabel = new Label("Harga (minimal 1000)");
        hargaLabel.setFont(Font.font("Century Gothic", 12));
        TextField hargaField = new TextField();
        hargaField.setPromptText("Contoh: 18000");
        hargaField.setFont(Font.font("Century Gothic", 12));

        Label stokLabel = new Label("Stok (minimal 1)");
        stokLabel.setFont(Font.font("Century Gothic", 12));
        TextField stokField = new TextField();
        stokField.setPromptText("Contoh: 10");
        stokField.setFont(Font.font("Century Gothic", 12));

        Label deskripsiLabel = new Label("Deskripsi menu");
        deskripsiLabel.setFont(Font.font("Century Gothic", 12));
        TextArea deskripsiArea = new TextArea();
        deskripsiArea.setPromptText("Contoh: Mi sop dengan kaldu kampung gurih dan ayam suwir.");
        deskripsiArea.setWrapText(true);
        deskripsiArea.setPrefRowCount(3);
        deskripsiArea.setFont(Font.font("Century Gothic", 12));

        Label gambarLabel = new Label("Gambar (wajib)");
        gambarLabel.setFont(Font.font("Century Gothic", 12));

        HBox uploadRow = new HBox(8);
        uploadRow.setAlignment(Pos.CENTER_LEFT);

        Button uploadBtn = new Button("Upload Gambar");
        uploadBtn.setFont(Font.font("Century Gothic", 12));
        uploadBtn.setCursor(Cursor.HAND);
        uploadBtn.setStyle("-fx-background-color: #e0f0e7;-fx-background-radius: 14;-fx-padding: 4 10 4 10;-fx-text-fill: #1f7a3b;");

        Label fileNameLabel = new Label("Belum ada file dipilih");
        fileNameLabel.setFont(Font.font("Century Gothic", 11));
        fileNameLabel.setTextFill(Color.web("#777777"));

        final String[] selectedImagePath = {null};

        uploadBtn.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Pilih Gambar Menu");
            chooser.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg"));
            java.io.File file = chooser.showOpenDialog(ownerStage);
            if (file != null) {
                selectedImagePath[0] = file.getAbsolutePath();
                fileNameLabel.setText(file.getName());
            }
        });

        uploadRow.getChildren().addAll(uploadBtn, fileNameLabel);

        form.getChildren().addAll(
                namaLabel, namaField,
                hargaLabel, hargaField,
                stokLabel, stokField,
                deskripsiLabel, deskripsiArea,
                gambarLabel, uploadRow
        );

        Button kirimBtn = new Button("Kirim");
        kirimBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        kirimBtn.setTextFill(Color.WHITE);
        kirimBtn.setCursor(Cursor.HAND);
        kirimBtn.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 18;-fx-padding: 6 18 6 18;");

        kirimBtn.setOnMouseEntered(e -> kirimBtn.setStyle("-fx-background-color: #176030;-fx-background-radius: 18;-fx-padding: 6 18 6 18;"));
        kirimBtn.setOnMouseExited(e -> kirimBtn.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 18;-fx-padding: 6 18 6 18;"));

        kirimBtn.setOnAction(e -> {
            String nama = namaField.getText().trim();
            String hargaStr = hargaField.getText().trim();
            String stokStr = stokField.getText().trim();
            String deskripsi = deskripsiArea.getText().trim();

            if (nama.isEmpty() || hargaStr.isEmpty() || stokStr.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Input tidak lengkap");
                alert.setHeaderText(null);
                alert.setContentText("Nama, harga, dan stok wajib diisi.");
                alert.showAndWait();
                return;
            }

            if (selectedImagePath[0] == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gambar belum dipilih");
                alert.setHeaderText(null);
                alert.setContentText("Upload gambar wajib. Silakan pilih gambar terlebih dahulu.");
                alert.showAndWait();
                return;
            }

            int harga, stok;
            try {
                harga = Integer.parseInt(hargaStr);
                stok = Integer.parseInt(stokStr);
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Format angka salah");
                alert.setHeaderText(null);
                alert.setContentText("Harga dan stok harus berupa angka bulat.");
                alert.showAndWait();
                return;
            }

            if (harga < 1000 || stok < 1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Validasi gagal");
                alert.setHeaderText(null);
                alert.setContentText("Harga minimal 1000 dan stok minimal 1.");
                alert.showAndWait();
                return;
            }

            // ==== PANGGIL BACKEND: createBahanController ====
            String namaPenjualBackend = isPelanggan ? currentNamaToko : currentUserName;

            int result = tokoController.createBahanController(
                    namaPenjualBackend,
                    nama,
                    stok,
                    harga,
                    selectedImagePath[0],
                    deskripsi
            );

            if (result != 1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setHeaderText(null);
                String msg;
                if (result == 2) msg = "Sudah ada bahan dengan nama yang sama.";
                else if (result == 3) msg = "Stok tidak boleh negatif.";
                else if (result == 4) msg = "Harga tidak boleh negatif.";
                else msg = "Terjadi kesalahan saat menyimpan data bahan.";
                alert.setTitle("Gagal menambah bahan");
                alert.setContentText(msg);
                alert.showAndWait();
                return;
            }

            // refresh list dari DB supaya sinkron
            loadMenuFromDB();

            root.getChildren().remove(overlay);
        });

        VBox.setMargin(kirimBtn, new Insets(10, 0, 0, 0));
        popup.getChildren().addAll(header, form, kirimBtn);

        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

    // ================== CARD MENU ==================

    // Overload basic (resource internal, tanpa Bahan)
    private VBox createFoodCard(String namaMenu,
                                String harga,
                                String stok,
                                String deskripsi,
                                String fileGambar) {
        return createFoodCard(namaMenu, harga, stok, deskripsi, fileGambar, false, null);
    }

    // Overload untuk external image (popup tambah menu), tanpa Bahan
    private VBox createFoodCard(String namaMenu,
                                String harga,
                                String stok,
                                String deskripsi,
                                String imagePath,
                                boolean externalImage) {
        return createFoodCard(namaMenu, harga, stok, deskripsi, imagePath, externalImage, null);
    }

    // Overload paling lengkap: bisa simpan referensi Bahan
    private VBox createFoodCard(String namaMenu,
                                String harga,
                                String stok,
                                String deskripsi,
                                String imagePath,
                                boolean externalImage,
                                Bahan bahanRef) {

        VBox card = new VBox(8);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle("-fx-background-color: white;-fx-background-radius: 18;-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);");
        card.setPrefWidth(800);

        ImageView imageView;
        if (externalImage) {
            try {
                Image img = new Image(new java.io.File(imagePath).toURI().toString());
                imageView = new ImageView(img);
            } catch (Exception e) {
                imageView = new ImageView(new Image("https://via.placeholder.com/320x200?text=No+Image"));
            }
        } else {
            imageView = loadFoodImage(imagePath);
        }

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

        Label stokLabel = new Label(stok);
        stokLabel.setTextFill(Color.web("#777777"));
        stokLabel.setFont(Font.font("Century Gothic", 12));

        Label descLabel = new Label(deskripsi == null ? "" : deskripsi);
        descLabel.setTextFill(Color.web("#555555"));
        descLabel.setFont(Font.font("Century Gothic", 12));
        descLabel.setWrapText(true);

        textBox.getChildren().addAll(namaLabel, hargaLabel, stokLabel, descLabel);

        card.getChildren().addAll(imageView, textBox);

        // BEHAVIOUR CLICK CARD
        card.setCursor(Cursor.HAND);
        card.setOnMouseClicked(e -> {
            if (isPelanggan) {
                // Pelanggan -> FoodInspectionPage hanya kalau punya Bahan
                if (bahanRef != null) {
                    FoodInspectionPage foodPage = new FoodInspectionPage();
                    Scene foodScene = foodPage.getFoodInspectionScene(
                            ownerStage,
                            bahanRef,
                            currentUserName,
                            currentUserType
                    );
                    ownerStage.setScene(foodScene);
                }
            } else {
                // Penjual -> edit menu/bahan
                showEditMenuPopup(card, namaLabel, hargaLabel, stokLabel, descLabel, bahanRef);
            }
        });

        return card;
    }

    // EDIT & DELETE TERHUBUNG BACKEND
    private void showEditMenuPopup(
            VBox card,
            Label namaLabel,
            Label hargaLabel,
            Label stokLabel,
            Label descLabel,
            Bahan bahanRef
    ) {
        StackPane root = (StackPane) ownerStage.getScene().getRoot();

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setAlignment(Pos.CENTER);

        VBox popup = new VBox(12);
        popup.setPadding(new Insets(18));
        popup.setAlignment(Pos.TOP_CENTER);
        popup.setStyle("-fx-background-color: white;-fx-background-radius: 18;");
        popup.setMaxWidth(360);

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_RIGHT);

        Label title = new Label("Edit Menu / Bahan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label closeX = new Label("✕");
        closeX.setTextFill(Color.web("#777777"));
        closeX.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        closeX.setCursor(Cursor.HAND);
        closeX.setOnMouseEntered(e -> closeX.setTextFill(Color.web("#111111")));
        closeX.setOnMouseExited(e -> closeX.setTextFill(Color.web("#777777")));
        closeX.setOnMouseClicked(e -> root.getChildren().remove(overlay));

        header.getChildren().addAll(title, spacer, closeX);

        VBox form = new VBox(8);
        form.setAlignment(Pos.TOP_LEFT);

        Label hargaLbl = new Label("Harga (minimal 1000)");
        hargaLbl.setFont(Font.font("Century Gothic", 12));
        TextField hargaField = new TextField();
        hargaField.setFont(Font.font("Century Gothic", 12));

        String hargaDigits = hargaLabel.getText().replaceAll("[^0-9]", "");
        hargaField.setText(hargaDigits);

        Label stokLbl = new Label("Stok (minimal 1)");
        stokLbl.setFont(Font.font("Century Gothic", 12));
        TextField stokField = new TextField();
        stokField.setFont(Font.font("Century Gothic", 12));

        String stokDigits = stokLabel.getText().replaceAll("[^0-9]", "");
        stokField.setText(stokDigits);

        Label descLbl = new Label("Deskripsi menu");
        descLbl.setFont(Font.font("Century Gothic", 12));
        TextArea descArea = new TextArea();
        descArea.setFont(Font.font("Century Gothic", 12));
        descArea.setWrapText(true);
        descArea.setPrefRowCount(3);
        descArea.setText(descLabel.getText() == null ? "" : descLabel.getText());

        form.getChildren().addAll(
                hargaLbl, hargaField,
                stokLbl, stokField,
                descLbl, descArea
        );

        HBox buttonRow = new HBox(10);
        buttonRow.setAlignment(Pos.CENTER);
        buttonRow.setPadding(new Insets(10, 0, 0, 0));

        Button deleteBtn = new Button("Delete");
        deleteBtn.setFont(Font.font("Century Gothic", 12));
        deleteBtn.setCursor(Cursor.HAND);
        deleteBtn.setStyle("-fx-background-color: #f44336;-fx-text-fill: white;-fx-background-radius: 18;-fx-padding: 4 14 4 14;");

        Button saveBtn = new Button("Simpan");
        saveBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        saveBtn.setCursor(Cursor.HAND);
        saveBtn.setTextFill(Color.WHITE);
        saveBtn.setStyle("-fx-background-color: #1f7a3b;-fx-background-radius: 18;-fx-padding: 6 18 6 18;");

        Region midSpacer = new Region();
        HBox.setHgrow(midSpacer, Priority.ALWAYS);

        buttonRow.getChildren().addAll(deleteBtn, midSpacer, saveBtn);

        // Nama penjual & bahan untuk backend
        String namaPenjualBackend = isPelanggan ? currentNamaToko : currentUserName;
        String namaBahanBackend;
        if (bahanRef != null && bahanRef.getNamaBahan() != null && !bahanRef.getNamaBahan().isEmpty()) {
            namaBahanBackend = bahanRef.getNamaBahan();
        } else {
            namaBahanBackend = namaLabel.getText();
        }

        // DELETE
        deleteBtn.setOnAction(e -> {
            if (namaBahanBackend == null || namaBahanBackend.trim().isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menghapus");
                alert.setHeaderText(null);
                alert.setContentText("Nama bahan tidak ditemukan.");
                alert.showAndWait();
                return;
            }

            int result = tokoController.deleteBahanController(namaPenjualBackend, namaBahanBackend);
            if (result != 1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menghapus");
                alert.setHeaderText(null);
                alert.setContentText("Bahan tidak ditemukan atau gagal dihapus.");
                alert.showAndWait();
                return;
            }

            // refresh list dari DB
            loadMenuFromDB();
            root.getChildren().remove(overlay);
        });

        // SAVE
        saveBtn.setOnAction(e -> {
            String hargaStr = hargaField.getText().trim();
            String stokStr = stokField.getText().trim();
            String deskripsiBaru = descArea.getText().trim();

            if (hargaStr.isEmpty() || stokStr.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Input tidak lengkap");
                alert.setHeaderText(null);
                alert.setContentText("Harga dan stok wajib diisi.");
                alert.showAndWait();
                return;
            }

            int hargaVal, stokVal;
            try {
                hargaVal = Integer.parseInt(hargaStr);
                stokVal = Integer.parseInt(stokStr);
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Format angka salah");
                alert.setHeaderText(null);
                alert.setContentText("Harga dan stok harus berupa angka bulat.");
                alert.showAndWait();
                return;
            }

            if (hargaVal < 1000 || stokVal < 1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Validasi gagal");
                alert.setHeaderText(null);
                alert.setContentText("Harga minimal 1000 dan stok minimal 1.");
                alert.showAndWait();
                return;
            }

            String imagePath = (bahanRef != null) ? bahanRef.getImagePath() : null;

            int result = tokoController.editBahanController(
                    namaPenjualBackend,
                    namaBahanBackend,
                    stokVal,
                    hargaVal,
                    imagePath,
                    deskripsiBaru
            );

            if (result != 1) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menyimpan");
                alert.setHeaderText(null);
                String msg;
                if (result == 2) msg = "Stok tidak boleh negatif.";
                else if (result == 3) msg = "Harga tidak boleh negatif.";
                else msg = "Terjadi kesalahan saat menyimpan data bahan.";
                alert.setContentText(msg);
                alert.showAndWait();
                return;
            }

            // refresh list dari DB
            loadMenuFromDB();

            root.getChildren().remove(overlay);
        });

        popup.getChildren().addAll(header, form, buttonRow);

        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

    // ================== UTILITIES ==================
    private String formatRupiah(int value) {
        String s = String.valueOf(value);
        StringBuilder sb = new StringBuilder();
        int count = 0;

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.insert(0, s.charAt(i));
            count++;
            if (count == 3 && i > 0) {
                sb.insert(0, '.');
                count = 0;
            }
        }
        return "Rp " + sb.toString();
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

    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {
            Image userImg = new Image(ProfilPenjualPage.class.getResource("/User.jpg").toExternalForm());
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
