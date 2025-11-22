package com.mycompany.app.Front;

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
import javafx.stage.Stage;

import java.io.InputStream;

public class UlasanPelanggan {

    private Stage ownerStage;

    private static class OrderData {
        String namaToko;
        String hargaText;
        String tanggalWaktu;
        boolean reviewed;
        int rating;

        OrderData(String toko, String harga, String tglJam, boolean reviewed, int rating) {
            this.namaToko = toko;
            this.hargaText = harga;
            this.tanggalWaktu = tglJam;
            this.reviewed = reviewed;
            this.rating = rating;
        }
    }

    public Scene getUlasanScene(Stage stage, String userType, String namaToko, String jarak) {
        this.ownerStage = stage;
        StackPane root = new StackPane();
        BorderPane mainRoot = new BorderPane();
        root.getChildren().add(mainRoot);
        root.setStyle("-fx-background-color: #f4f5f7;");

        HBox navbar = new HBox();
        navbar.setPadding(new Insets(10, 40, 10, 40));
        navbar.setSpacing(40);
        navbar.setAlignment(Pos.CENTER);
        navbar.setStyle("-fx-background-color: #1f7a3b;");

        Image logoImg = new Image(getClass().getResource("/Logo.png").toExternalForm());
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

        Label riwayatLabel = new Label("Data Pesanan");
        riwayatLabel.setTextFill(Color.WHITE);
        riwayatLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        HBox menuBox = new HBox(30, homeLabel, riwayatLabel, saldoLabel);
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

        homeLabel.setCursor(Cursor.HAND);
        riwayatLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);

        VBox content = new VBox(20);
        content.setPadding(new Insets(30, 60, 40, 60));
        content.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Riwayat Pesanan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 22));

        VBox listBox = new VBox(14);
        listBox.setMaxWidth(800);

        OrderData o1 = new OrderData("Warung BPK Siantar", "Rp 35.000", "12 Mar 2025 • 18:30", false, 0);
        OrderData o2 = new OrderData("Mi Sop Kampung Enak", "Rp 18.000", "10 Mar 2025 • 12:10", true, 4);
        OrderData o3 = new OrderData("Mi Keriting Siantar", "Rp 22.000", "08 Mar 2025 • 20:45", true, 5);

        listBox.getChildren().addAll(createOrderCard(o1), createOrderCard(o2), createOrderCard(o3));

        content.getChildren().addAll(title, listBox);

        ScrollPane scroll = new ScrollPane(content);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color: transparent;");

        mainRoot.setTop(navbar);
        mainRoot.setCenter(scroll);

        return new Scene(root, 400, 650);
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

        Label reviewLabel = new Label("Tulis ulasanmu:");
        reviewLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        reviewLabel.setTextFill(Color.web("#222"));

        javafx.scene.control.TextArea reviewArea = new javafx.scene.control.TextArea();
        reviewArea.setPromptText("Ketik ulasan di sini...");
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

            order.reviewed = true;
            order.rating = selected[0];

            String isiUlasan = reviewArea.getText().trim();
            System.out.println("Ulasan pengguna: " + isiUlasan);

            afterSubmit.run();
            root.getChildren().remove(overlay);
        });

        overlay.setOnMouseClicked(e -> {
            if (!card.isHover()) root.getChildren().remove(overlay);
        });

        // ini yang kamu minta jadi 1 baris
        card.getChildren().addAll(topRow, title, starRow, reviewLabel, reviewArea, tagTitle, tagRow1, tagRow2, kirim);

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