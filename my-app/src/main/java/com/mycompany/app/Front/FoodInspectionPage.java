package com.mycompany.app.Front;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.Popup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.Cursor;
import javafx.scene.control.TextField;


import com.mycompany.app.Back.DAO.Bahan;
import com.mycompany.app.Back.Logic.KeranjangController;
import com.mycompany.app.Back.Logic.PengirimanController;
import com.mycompany.app.Back.Logic.TimerController;
import com.mycompany.app.Back.Logic.TokoController;

public class FoodInspectionPage {
    

    private static final String FONT = "Century Gothic";
    private PengirimanController pengiriman = new PengirimanController();

    public Scene getFoodInspectionScene(Stage stage,
                                        Bahan bahan,
                                        String usernameStr,
                                        String userType) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");
        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(usernameStr);


        StackPane leftPane = new StackPane();
        leftPane.setMinWidth(900);
        leftPane.setPrefWidth(900);

        String imgPath = (bahan != null) ? bahan.getImagePath() : null;
        Image bgImage;

        if (imgPath != null && !imgPath.isEmpty()) {
            String finalPath;

            if (imgPath.startsWith("/")) {
                finalPath = imgPath;
            } else {
                finalPath = "/" + imgPath;
            }

            var url = FoodInspectionPage.class.getResource(finalPath);
            if (url != null) {
                bgImage = new Image(
                        url.toExternalForm(),
                        0, 0, true, true
                );
            } else {
                bgImage = new Image(
                        "/White.png",
                        0, 0, true, true
                );
            }
        } else {
            bgImage = new Image(
                    "/White.png",
                    0, 0, true, true
            );
        }

        BackgroundImage bgImg = new BackgroundImage(
                bgImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                new BackgroundSize(100, 100, true, true, false, true)
        );

        leftPane.setBackground(new Background(bgImg));

            ImageView backIcon = new ImageView(
                    FoodInspectionPage.class.getResource("/leftArrow.png").toExternalForm()
            );
            backIcon.setFitWidth(22);
            backIcon.setPreserveRatio(true);

            Button backButton = new Button();
            backButton.setGraphic(backIcon);
            backButton.setPrefSize(45, 45);
            backButton.setStyle(
                    "-fx-background-color: rgba(255,255,255,0.85);" +
                            "-fx-background-radius: 50;" +
                            "-fx-border-radius: 50;" +
                            "-fx-border-color: #cccccc;" +
                            "-fx-border-width: 1;" +
                            "-fx-padding: 6;"
            );

            backButton.setOnAction(e -> {
                HomePagePenjual profilPage = new HomePagePenjual();
                double jarak = pengiriman.hitungJarakPelangganPenjual(
                        usernameStr,
                        bahan.getNamaPenjual()
                );
                stage.setScene(
                        profilPage.getHomePenjual(
                                stage,
                                userType,
                                usernameStr,
                                bahan.getNamaPenjual(),   
                                jarak
                        )
                );
            });

        StackPane.setAlignment(backButton, Pos.TOP_LEFT);
        StackPane.setMargin(backButton, new Insets(15));
        leftPane.getChildren().add(backButton);

        VBox mainRight = new VBox(25);
        mainRight.setPadding(new Insets(40, 60, 40, 60));
        mainRight.setAlignment(Pos.TOP_LEFT);

        VBox topArea = new VBox(15);
        topArea.setAlignment(Pos.TOP_LEFT);

        Label titleLabel = new Label(bahan.getNamaBahan());
        titleLabel.setFont(Font.font(FONT, 44));
        titleLabel.setTextFill(Color.BLACK);

        Label restoLabel = new Label(bahan.getNamaPenjual());
        restoLabel.setFont(Font.font(FONT, 26));
        restoLabel.setTextFill(Color.GRAY);
        restoLabel.setCursor(Cursor.HAND);

        restoLabel.setOnMouseEntered(e -> restoLabel.setTextFill(Color.web("#444444")));
        restoLabel.setOnMouseExited(e -> restoLabel.setTextFill(Color.GRAY));

        restoLabel.setOnMouseClicked(e -> {
            HomePagePenjual homePenjualPage = new HomePagePenjual();

            double jarak = pengiriman.hitungJarakPelangganPenjual(
                    usernameStr,
                    bahan.getNamaPenjual()
            );

            stage.setScene(
                    homePenjualPage.getHomePenjual(
                            stage,
                            userType,                
                            usernameStr,             
                            bahan.getNamaPenjual(),   
                            jarak                     
                    )
            );
        });

        TokoController tokoController = new TokoController();
        tokoController.addViewBahan(bahan.getNamaBahan(), bahan.getNamaPenjual());
        String descText;    
        if (bahan != null && bahan.getDeskripsiBahan() != null && !bahan.getDeskripsiBahan().isEmpty()) {
            descText = bahan.getDeskripsiBahan();
        } else {
            descText = "Deskripsi belum tersedia untuk menu ini.";
        }

        Label descLabel = new Label(descText);
        descLabel.setFont(Font.font(FONT, 17));
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(Double.MAX_VALUE);

        topArea.getChildren().addAll(titleLabel, restoLabel, descLabel);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        mainRight.getChildren().addAll(topArea, spacer);

        HBox qtyBox = new HBox(15);
        qtyBox.setAlignment(Pos.CENTER_LEFT);

        Button minusBtn = new Button("−");
        minusBtn.setFont(Font.font(FONT, 18));
        minusBtn.setPrefSize(40, 30);
        minusBtn.setStyle(
                "-fx-background-color: #70ce8cff;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;"
        );

        Button plusBtn = new Button("+");
        plusBtn.setFont(Font.font(FONT, 18));
        plusBtn.setPrefSize(40, 30);
        plusBtn.setStyle(
                "-fx-background-color: #24c554ff;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;"
        );

        TextField qtyField = new TextField();
        qtyField.setFont(Font.font(FONT, 18));
        qtyField.setPrefWidth(60);
        qtyField.setMaxWidth(60);
        qtyField.setAlignment(Pos.CENTER);

        qtyField.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) {
                qtyField.setText(newVal.replaceAll("[^\\d]", ""));
            }
        });

        qtyBox.getChildren().addAll(minusBtn, qtyField, plusBtn);

        Label totalPriceLabel = new Label();
        totalPriceLabel.setFont(Font.font(FONT, 20));
        totalPriceLabel.setTextFill(Color.web("#555555"));

        StackPane qtyAndPriceRow = new StackPane();
        qtyAndPriceRow.getChildren().addAll(qtyBox, totalPriceLabel);

        StackPane.setAlignment(qtyBox, Pos.CENTER_LEFT);
        StackPane.setAlignment(totalPriceLabel, Pos.CENTER_RIGHT);
        StackPane.setMargin(totalPriceLabel, new Insets(0, 40, 0, 0));

        KeranjangController keranjangController = new KeranjangController();

        int initialQty = 1;
        try {
            initialQty = keranjangController.getQuantityBahanKeranjang(
                    usernameStr,
                    bahan.getNamaBahan()
            );
        } catch (Exception ex) {
            initialQty = 1;
        }
        if (initialQty <= 0) {
            initialQty = 1;
        }
        qtyField.setText(String.valueOf(initialQty));

        Runnable normalizeAndUpdate = () -> {
            String text = qtyField.getText().trim();
            if (text.isEmpty()) {
                qtyField.setText("1");
                text = "1";
            }
            int v;
            try {
                v = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                v = 1;
                qtyField.setText("1");
            }
            if (v <= 0) {
                v = 1;
                qtyField.setText("1");
            }
            int total = v * bahan.getHarga();
            totalPriceLabel.setText("Rp " + total);
        };

        normalizeAndUpdate.run();

        qtyField.setOnAction(e -> normalizeAndUpdate.run());

        qtyField.focusedProperty().addListener((obs, wasFocused, isNowFocused) -> {
            if (!isNowFocused) {
                normalizeAndUpdate.run();
            }
        });


        minusBtn.setOnAction(e -> {
            String text = qtyField.getText().trim();
            if (text.isEmpty()) text = "1";

            int v;
            try {
                v = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                v = 1;
            }

            if (v > 1) {
                v--;
            }
            qtyField.setText(String.valueOf(v));
            normalizeAndUpdate.run();
        });

        plusBtn.setOnAction(e -> {
            String text = qtyField.getText().trim();
            if (text.isEmpty()) text = "1";

            int v;
            try {
                v = Integer.parseInt(text);
            } catch (NumberFormatException ex) {
                v = 1;
            }

            v++;
            qtyField.setText(String.valueOf(v));
            normalizeAndUpdate.run();
        });

        Button orderButton = new Button("Tambahkan ke keranjang");
        orderButton.setFont(Font.font(FONT, 20));
        orderButton.setMaxWidth(Double.MAX_VALUE);
        orderButton.setPrefHeight(50);

        String orderBtn =
                "-fx-background-color: #ff6600;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 0 10 0;" +
                        "-fx-background-insets: 0 0 0 0;" +
                        "-fx-focus-color: transparent;" +
                        "-fx-faint-focus-color: transparent;";

        orderButton.setStyle(orderBtn);

        String orderBtnHover =
                "-fx-background-color: #e85f04ff;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-size: 20;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 0 10 0;" +
                        "-fx-background-insets: 0 0 0 0;" +
                        "-fx-focus-color: transparent;" +
                        "-fx-faint-focus-color: transparent;";

        orderButton.setOnMouseEntered(e -> orderButton.setStyle(orderBtnHover));
        orderButton.setOnMouseExited(e -> orderButton.setStyle(orderBtn));

        orderButton.setOnAction(e -> {
            String namaPelanggan = usernameStr;
            String namaPenjual = bahan.getNamaPenjual();
            String namaBahan = bahan.getNamaBahan();

            int resultCreate = keranjangController.createKeranjang(namaPelanggan, namaPenjual);

            if (resultCreate == 3) {
                showPopup(stage,
                        "Keranjang berbeda penjual",
                        "Keranjangmu saat ini berisi pesanan dari penjual lain.",
                        true);
                return;
            }

            if (resultCreate == 2) {
                showPopup(stage,
                        "Anda masih memiliki pesanan yang belum selesai",
                        "Mohon tunggu sampai pesanan tersebut selesai sebelum membuat pesanan baru.",
                        true);
                return;
            }

            int qty;
            try {
                qty = Integer.parseInt(qtyField.getText().trim());
            } catch (NumberFormatException ex) {
                qty = 1;
            }
            if (qty < 1) qty = 1;

            int berhasil = 0;


            for (int iLoop = 0; iLoop < qty; iLoop++) {
                int res = keranjangController.addBahanQuantityToKeranjang(namaPelanggan, namaBahan);

                if (res == 1) {
                    berhasil++;
                } else if (res == 2) {
                    if (berhasil == 0) {
                        showPopup(stage,
                                "Stok habis",
                                "Stok " + namaBahan + " sudah habis.",
                                true);
                    } else {
                        showPopup(stage,
                                "Stok tidak cukup",
                                "Berhasil menambahkan " + berhasil + "x " + namaBahan +
                                        " ke keranjang.\nStok berikutnya sudah habis.",
                                true);
                    }
                    return;
                }
            }

            if (berhasil > 0) {
                showPopup(stage,
                        "Berhasil",
                        "Berhasil menambahkan " + berhasil + "x " + namaBahan + " ke keranjang.",
                        false);
            }
        });

        VBox bottomControls = new VBox(20);
        bottomControls.setAlignment(Pos.CENTER);
        bottomControls.setFillWidth(true);
        bottomControls.getChildren().addAll(qtyAndPriceRow, orderButton);

        StackPane rightWrapper = new StackPane(mainRight, bottomControls);
        StackPane.setAlignment(bottomControls, Pos.BOTTOM_CENTER);
        StackPane.setMargin(bottomControls, new Insets(0, 60, 60, 60));

        HBox mainContent = new HBox(leftPane, rightWrapper);
        HBox.setHgrow(leftPane, Priority.NEVER);
        HBox.setHgrow(rightWrapper, Priority.ALWAYS);

        root.setCenter(mainContent);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private static void showPopup(Stage stage,
                                  String titleText,
                                  String messageText,
                                  boolean isWarning) {

        Popup popup = new Popup();

        VBox box = new VBox(14);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(20));
        box.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 14;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 20, 0, 0, 6);"
        );
        box.setMinWidth(360);

        Label titleLbl = new Label(titleText);
        titleLbl.setFont(Font.font(FONT, 18));
        titleLbl.setTextFill(isWarning ? Color.web("#d84315") : Color.web("#1b5e20"));

        Label msgLbl = new Label(messageText);
        msgLbl.setFont(Font.font(FONT, 14));
        msgLbl.setTextFill(Color.web("#555555"));
        msgLbl.setWrapText(true);
        msgLbl.setMaxWidth(340);

        Button okBtn = new Button("OK");
        okBtn.setFont(Font.font(FONT, 14));
        okBtn.setCursor(javafx.scene.Cursor.HAND);
        okBtn.setStyle(
                "-fx-background-color: " + (isWarning ? "#d84315" : "#1f7a3b") + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 6 24 6 24;"
        );
        okBtn.setOnAction(e -> popup.hide());

        box.getChildren().addAll(titleLbl, msgLbl, okBtn);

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
}
