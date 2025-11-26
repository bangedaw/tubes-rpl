package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.*;
import com.mycompany.app.Back.Logic.PesananController;
import com.mycompany.app.Back.Logic.SaldoController;
import com.mycompany.app.Back.Logic.TimerController;
import com.mycompany.app.Back.Logic.PengirimanController;

import java.util.List;
import java.util.Timer;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;

import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class DaftarPesananPage {

    


    public Scene getDaftarPesananScene(Stage stage, String userType, String usernameStr) {
        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(usernameStr);


        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #f4f5f7; -fx-font-family: 'Century Gothic';");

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
        pesananLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        pesananLabel.setStyle("-fx-underline: true;");

        Label saldoLabel = new Label("Saldo");
        saldoLabel.setTextFill(Color.WHITE);
        saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        Label extraMenuLabel = new Label();
        extraMenuLabel.setTextFill(Color.WHITE);
        extraMenuLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

        if ("Pelanggan".equalsIgnoreCase(userType)) {
            pesananLabel.setText("Pesanan");
            extraMenuLabel.setText("Keranjang");
        } else {
            pesananLabel.setText("Daftar Pesanan");
            extraMenuLabel.setVisible(false);
            extraMenuLabel.setManaged(false);
        }

        HBox menuBox = new HBox(30, homeLabel, pesananLabel, saldoLabel, extraMenuLabel);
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
        root.setTop(navbar);

        homeLabel.setCursor(Cursor.HAND);
        pesananLabel.setCursor(Cursor.DEFAULT);
        saldoLabel.setCursor(Cursor.HAND);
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

            extraMenuLabel.setOnMouseClicked(e -> {
                KeranjangPage keranjangPage = new KeranjangPage();
                stage.setScene(keranjangPage.getKeranjangScene(stage, userType, usernameStr));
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

        HBox mainContent = new HBox(40);
        mainContent.setPadding(new Insets(40, 40, 40, 40));
        mainContent.setAlignment(Pos.TOP_CENTER);

        VBox leftCard = new VBox(20);
        leftCard.setPadding(new Insets(25));
        leftCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 10, 0, 0, 4);"
        );
        leftCard.setPrefWidth(650);

        HBox headerRow = new HBox();
        headerRow.setAlignment(Pos.CENTER_LEFT);
        headerRow.setSpacing(60);

        Label pesananHeader = new Label("Pesanan");
        pesananHeader.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        pesananHeader.setPrefWidth(300);
        pesananHeader.setMinWidth(300);

        Label hargaHeader = new Label("Harga");
        hargaHeader.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        hargaHeader.setPrefWidth(120);
        hargaHeader.setMinWidth(120);

        Label statusHeader = new Label("Status");
        statusHeader.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        statusHeader.setPrefWidth(140);
        statusHeader.setMinWidth(140);

        headerRow.getChildren().addAll(pesananHeader, hargaHeader, statusHeader);

        VBox rowsBox = new VBox(8);

        // rowsBox.getChildren().add(createOrderRow("Ayam goreng", 10000, "Pending"));
        // rowsBox.getChildren().add(createOrderRow("Ayam goreng", 10000, "Dimasak"));
        // rowsBox.getChildren().add(createOrderRow("Ayam goreng", 10000, "OTW"));
        // rowsBox.getChildren().add(createOrderRow("Ayam goreng", 10000, "Pending"));
        // rowsBox.getChildren().add(createOrderRow("Ayam goreng", 10000, "Pending"));

        PesananController pesananController = new PesananController();
        List<Pesanan> listPesanan = pesananController.getRiwayatPesanan(usernameStr);
        

        for (Pesanan pesanan : listPesanan) {
            rowsBox.getChildren().add(createOrderRow(pesanan.getIdPesanan(), pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan()), pesanan.getDetailStatusPesanan()));
        }


        leftCard.getChildren().addAll(headerRow, rowsBox);

        VBox laporanCard = new VBox(20);
        laporanCard.setPadding(new Insets(25));
        laporanCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 16;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 10, 0, 0, 4);"
        );
        laporanCard.setPrefWidth(320);
        laporanCard.setAlignment(Pos.TOP_CENTER);

        Label laporanTitle = new Label("Laporan");
        laporanTitle.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");

        int penghasilanHariIni = pesananController.getPenghasilanToday(usernameStr);
        int totalPending = pesananController.getTotalPesananPending(usernameStr);
        SaldoController saldoController = new SaldoController();
        int saldoPengguna = saldoController.getSaldoPengguna(usernameStr);

        DecimalFormat decimalFormat = new DecimalFormat("#,###");
        String saldoPenggunaString = decimalFormat.format(saldoPengguna);
        String penghasilanHariIniString = decimalFormat.format(penghasilanHariIni);

        VBox todaysSalesCard = createMiniReportCard(
                "Today's Sales",
                "Rp " + penghasilanHariIniString,
                " Rp ",
                "#e3f7e9"
        );

        VBox pendingOrdersCard = createMiniReportCard(
                "Pending Orders",
                String.valueOf(totalPending),
                "\uD83D\uDDD3",
                "#ffeede"
        );

        VBox walletBalanceCard = createMiniReportCard(
                "Wallet Balance",
                "Rp " + saldoPenggunaString,
                "\uD83D\uDCB3",
                "#f6f7fb"
        );

        laporanCard.getChildren().addAll(
                laporanTitle,
                todaysSalesCard,
                pendingOrdersCard,
                walletBalanceCard
        );

        mainContent.getChildren().addAll(leftCard, laporanCard);
        root.setCenter(mainContent);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private HBox createOrderRow(int idPesanan, int harga, int initialStatusInt) {
        String namaPesanan = "Pesanan#" + idPesanan;
        String initialStatus;

        if (initialStatusInt == Pesanan.detailEnum.PENDING.ordinal()) {
            initialStatus = "Pending";
        } else if (initialStatusInt == Pesanan.detailEnum.PROCESSING.ordinal()) {
            initialStatus = "Dimasak";
        } else if (initialStatusInt == Pesanan.detailEnum.SENDING.ordinal()) {
            initialStatus = "OTW";
        } else {
            initialStatus = "Pending"; 
        }

        HBox row = new HBox();
        row.setAlignment(Pos.CENTER_LEFT);
        row.setSpacing(60);
        row.setPadding(new Insets(8, 0, 8, 0));

        Label namaLabel = new Label(namaPesanan);
        namaLabel.setStyle("-fx-font-size: 15;");
        namaLabel.setPrefWidth(300);
        namaLabel.setMinWidth(300);

        Label hargaLabel = new Label(String.valueOf(harga));
        hargaLabel.setStyle("-fx-font-size: 15;");
        hargaLabel.setPrefWidth(120);
        hargaLabel.setMinWidth(120);

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.setPrefWidth(140);

        if ("Pending".equals(initialStatus)) {
            statusBox.getItems().setAll("Pending", "Dimasak");
        } else if ("Dimasak".equals(initialStatus)) {
            statusBox.getItems().setAll("Dimasak", "OTW");
        } else if ("OTW".equals(initialStatus)) {
            statusBox.getItems().setAll("OTW");
            statusBox.setDisable(true); 
        }

        statusBox.getSelectionModel().select(initialStatus);

        statusBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                }
            }
        });

        statusBox.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setVisible(true);
                    setManaged(true);
                } else {
                    String selected = statusBox.getValue();
                    if (item.equals(selected)) {
                        setText(null);
                        setVisible(false);
                        setManaged(false);
                    } else {
                        setText(item);
                        setVisible(true);
                        setManaged(true);
                    }
                }
            }
        });

        updateStatusStyle(statusBox, initialStatus, idPesanan);

        statusBox.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.equals(oldVal)) return;

            updateStatusStyle(statusBox, newVal, idPesanan);

            if ("Pending".equals(oldVal) && "Dimasak".equals(newVal)) {
                statusBox.getItems().setAll("Dimasak", "OTW");
            } else if ("Dimasak".equals(oldVal) && "OTW".equals(newVal)) {
                statusBox.getItems().setAll("OTW");
                statusBox.setDisable(true);
            }
        });

        row.getChildren().addAll(
                namaLabel,
                hargaLabel,
                statusBox
        );
        return row;
    }



    private ListCell<String> createStatusCell() {
        return new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                } else {
                    setText(item);
                }
            }
        };
    }

private void updateStatusStyle(ComboBox<String> box, String status, int idPesanan) {
    String base =
            "-fx-padding: 4 14 4 14;" +
            "-fx-background-radius: 999;" +
            "-fx-border-radius: 999;" +
            "-fx-border-color: transparent;" +
            "-fx-font-size: 13;";

    PesananController pesananController = new PesananController();

    String style;
    switch (status) {
        case "Dimasak":
            style = base + "-fx-background-color: #f7cf56ff; -fx-text-fill: #333333;";
            pesananController.setDetailStatusPesanan(idPesanan, Pesanan.detailEnum.PROCESSING.ordinal());
            break;

        case "OTW":
            style = base + "-fx-background-color: #65d080ff; -fx-text-fill: white;";
            pesananController.setDetailStatusPesanan(idPesanan, Pesanan.detailEnum.SENDING.ordinal());
            try {
                TimerController timer = TimerController.createTimer();
                timer.startTimerPesanan(idPesanan);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            break;

        default: 
            style = base + "-fx-background-color: #e0e0e0; -fx-text-fill: #333333;";
            pesananController.setDetailStatusPesanan(idPesanan, Pesanan.detailEnum.PENDING.ordinal());
            break;
    }

    box.setStyle(style);
}



    private VBox createMiniReportCard(String title, String value, String iconText, String bgColor) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(14, 18, 14, 18));
        card.setStyle(
                "-fx-background-color: " + bgColor + ";" +
                "-fx-background-radius: 12;"
        );
        card.setMaxWidth(Double.MAX_VALUE);

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-size: 14; -fx-text-fill: #556;");

        HBox bottomRow = new HBox();
        bottomRow.setAlignment(Pos.CENTER_LEFT);
        bottomRow.setSpacing(20);

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label iconLabel = new Label(iconText);
        iconLabel.setFont(Font.font(18));

        bottomRow.getChildren().addAll(valueLabel, spacer, iconLabel);

        card.getChildren().addAll(titleLabel, bottomRow);
        return card;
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
            profileLabel.setStyle(
                    "-fx-text-fill: 'blue'"
            );

            profileLabel.setOnMouseClicked(e -> {
                HomePagePenjual profile = new HomePagePenjual();
                stage.setScene(profile.getHomePenjual(
                        stage,
                        userType,
                        usernameText,
                        usernameText,
                        0.0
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

    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {

            Image userImg = new Image(
                    DaftarPesananPage.class.getResource("/User.jpg").toExternalForm()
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
