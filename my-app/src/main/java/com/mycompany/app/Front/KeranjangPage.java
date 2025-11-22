package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.PesananDAO;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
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
import javafx.scene.control.Separator;
import javafx.scene.control.ToggleGroup;

public class KeranjangPage {

    private PesananDAO pesananDAO;

    public KeranjangPage() {
        this.pesananDAO = new PesananDAO();
    }

    public Scene getKeranjangScene(Stage stage, String userType, String usernameStr) {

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
        homeLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label pesananLabel = new Label();
        pesananLabel.setTextFill(Color.WHITE);
        pesananLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label keranjangLabel = new Label("Keranjang");
        keranjangLabel.setTextFill(Color.WHITE);
        keranjangLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        keranjangLabel.setStyle("-fx-underline: true;");

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            pesananLabel.setText("Pesanan");
        } else {
            pesananLabel.setText("Daftar Pesanan");
            keranjangLabel.setVisible(false);
            keranjangLabel.setManaged(false);
        }

        HBox menuBox = new HBox(30, homeLabel, pesananLabel, saldoLabel, keranjangLabel);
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
        keranjangLabel.setCursor(Cursor.DEFAULT);

        homeLabel.setOnMouseClicked(e -> {
            HomePage homePage = new HomePage();
            stage.setScene(homePage.getHomeScene(stage, userType, usernameStr));
        });

        if ("Pelanggan".equalsIgnoreCase(userType)) {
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

        addCartItem(itemsBox, "/Bahan/mi2.jpg", "Margherita Pizza", "Qty: 2", "$17.98");
        addCartItem(itemsBox, "/Bahan/mi1.png", "Caesar Salad", "Qty: 1", "$6.50");
        addCartItem(itemsBox, "/Bahan/mi2.jpg", "Margherita Pizza", "Qty: 2", "$17.98");
        addCartItem(itemsBox, "/Bahan/mi1.png", "Caesar Salad", "Qty: 1", "$6.50");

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

        Label pengantaranLabel = new Label("Metode Pengantaran");
        pengantaranLabel.setFont(Font.font("Century Gothic", 17));

        ToggleGroup groupAntar = new ToggleGroup();

        RadioButton rbCepat = new RadioButton("Antar cepat");
        rbCepat.setFont(Font.font("Century Gothic", 15));
        rbCepat.setTextFill(Color.web("#535353ff"));
        rbCepat.setToggleGroup(groupAntar);

        RadioButton rbReguler = new RadioButton("Antar reguler");
        rbReguler.setFont(Font.font("Century Gothic", 15));
        rbReguler.setTextFill(Color.web("#535353ff"));
        rbReguler.setToggleGroup(groupAntar);

        rbReguler.setSelected(true);

        VBox pengantaranBox = new VBox(6, pengantaranLabel, rbCepat, rbReguler);

        Label costTitle = new Label("Cost Breakdown");
        costTitle.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));

        GridPane costGrid = new GridPane();
        costGrid.setVgap(10);
        costGrid.setHgap(28);

        Label subtotalLbl = new Label("Subtotal");
        subtotalLbl.setFont(Font.font("Century Gothic", 16));
        Label subtotalVal = new Label("$24.48");
        subtotalVal.setFont(Font.font("Century Gothic", 16));

        Label deliveryLbl = new Label("Delivery Fee");
        deliveryLbl.setFont(Font.font("Century Gothic", 16));
        Label deliveryVal = new Label("$2.50");
        deliveryVal.setFont(Font.font("Century Gothic", 16));

        Label totalLbl = new Label("Total");
        totalLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));
        Label totalVal = new Label("$26.98");
        totalVal.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));

        costGrid.addRow(0, subtotalLbl, subtotalVal);
        costGrid.addRow(1, deliveryLbl, deliveryVal);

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

        costCard.getChildren().addAll(
                pembayaranBox,
                pengantaranBox,
                new Separator(),
                costTitle,
                costGrid,
                sep,
                totalLbl,
                totalVal,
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

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private void addCartItem(VBox parent,
                             String imagePath,
                             String title,
                             String qtyText,
                             String priceText) {

        HBox row = new HBox(14);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10, 16, 10, 16));
        row.setStyle(
                "-fx-background-color: #f9f9f9;" +
                        "-fx-background-radius: 12;"
        );

        ImageView foodImg;
        try {
            Image img = new Image(getClass().getResourceAsStream(imagePath));
            foodImg = new ImageView(img);
        } catch (Exception e) {
            foodImg = new ImageView();
            foodImg.setImage(new Image(getClass().getResourceAsStream("/food/placeholder.jpg")));
        }
        foodImg.setFitHeight(60);
        foodImg.setFitWidth(80);
        foodImg.setPreserveRatio(true);

        VBox textBox = new VBox(4);
        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 16));
        Label qtyLbl = new Label(qtyText);
        qtyLbl.setFont(Font.font("Century Gothic", 13));
        qtyLbl.setTextFill(Color.GRAY);
        textBox.getChildren().addAll(titleLbl, qtyLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label priceLbl = new Label(priceText);
        priceLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 16));

        row.getChildren().addAll(foodImg, textBox, spacer, priceLbl);

        parent.getChildren().add(row);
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
                ProfilPenjualPage profile = new ProfilPenjualPage();
                stage.setScene(profile.getProfilScene(stage, userType, usernameText, 200.00));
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
