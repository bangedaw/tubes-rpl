package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.*;
import com.mycompany.app.Back.Logic.PesananController;
import com.mycompany.app.Back.Logic.SaldoController;
import com.mycompany.app.Back.Logic.TimerController;
import com.mycompany.app.Back.Logic.PengirimanController;
import com.mycompany.app.Back.Logic.TokoController;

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
import javafx.scene.Node;                     // >>> added
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Popup;
import javafx.stage.Stage;

public class DaftarPesananPage {

    private StackPane rootContainer;       // untuk overlay
    private StackPane profileOverlay;      // kartu profil
    private Rectangle profileDimLayer;     // dim layer hitam transparan

    private String currentUserType;
    private String currentUserName;
    private String currentNamaToko;

    // >>> simpan stage supaya bisa dipakai untuk popup detail pesanan
    private Stage ownerStage;

    public Scene getDaftarPesananScene(Stage stage, String userType, String usernameStr) {
        this.currentUserType = userType;
        this.currentUserName = usernameStr;
        this.currentNamaToko = usernameStr;   // sama seperti di HomePagePenjual (usernameStr dipakai sebagai namaToko)
        this.ownerStage = stage;              // >>> simpan stage

        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(usernameStr);

        // root utama pakai StackPane supaya bisa ditumpuki overlay
        StackPane root = new StackPane();
        this.rootContainer = root;
        BorderPane mainRoot = new BorderPane();
        root.getChildren().add(mainRoot);

        root.setStyle("-fx-background-color: #f4f5f7; -fx-font-family: 'Century Gothic';");
        root.setAlignment(Pos.CENTER);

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
        mainRoot.setTop(navbar);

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
        pesananHeader.setPrefWidth(200);
        pesananHeader.setMinWidth(200);

        Label hargaHeader = new Label("Harga");
        hargaHeader.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        hargaHeader.setPrefWidth(120);
        hargaHeader.setMinWidth(120);

        Label statusHeader = new Label("Status");
        statusHeader.setStyle("-fx-font-size: 18; -fx-font-weight: bold;");
        statusHeader.setPrefWidth(180);
        statusHeader.setMinWidth(180);

        headerRow.getChildren().addAll(pesananHeader, hargaHeader, statusHeader);

        VBox rowsBox = new VBox(8);
        rowsBox.setStyle("-fx-background-color: white;");

        PesananController pesananController = new PesananController();
        List<Pesanan> listPesanan = pesananController.getRiwayatPesanan(usernameStr);

        for (Pesanan pesanan : listPesanan) {
            rowsBox.getChildren().add(
                    createOrderRow(
                            pesanan.getIdPesanan(),
                            pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan()),
                            pesanan.getDetailStatusPesanan()
                    )
            );
        }

        // Scrollable list
        ScrollPane rowsScroll = new ScrollPane(rowsBox);
        rowsScroll.setFitToWidth(true);
        rowsScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rowsScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        rowsScroll.setPannable(true);
        rowsScroll.setStyle(
                "-fx-background-color: transparent;" +
                        "-fx-background-insets: 0;" +
                        "-fx-padding: 0;"
        );
        VBox.setVgrow(rowsScroll, Priority.ALWAYS);
        rowsScroll.viewportBoundsProperty().addListener((obs, oldVal, newVal) -> {
            rowsBox.setMinHeight(newVal.getHeight());
        });

        leftCard.getChildren().addAll(headerRow, rowsScroll);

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
        laporanCard.setMaxHeight(400);

        laporanCard.getChildren().addAll(
                laporanTitle,
                todaysSalesCard,
                pendingOrdersCard,
                walletBalanceCard
        );

        mainContent.getChildren().addAll(leftCard, laporanCard);
        mainRoot.setCenter(mainContent);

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

        // >>> supaya kelihatan clickable
        row.setCursor(Cursor.HAND);
        row.setStyle("-fx-background-color: transparent;");
        row.setOnMouseEntered(e -> row.setStyle("-fx-background-color: #f5f5f5;"));
        row.setOnMouseExited(e -> row.setStyle("-fx-background-color: transparent;"));

        // >>> klik row = buka popup detail pesanan (kecuali klik di ComboBox status)
        row.setOnMouseClicked(e -> {
            Node target = (Node) e.getTarget();
            while (target != null) {
                if (target instanceof ComboBox) {
                    return; // kalau klik di combobox, jangan buka popup
                }
                target = target.getParent();
            }
            showOrderDetailPopup(idPesanan);
        });

        Label namaLabel = new Label(namaPesanan);
        namaLabel.setStyle("-fx-font-size: 15;");
        namaLabel.setPrefWidth(200);
        namaLabel.setMinWidth(200);

        Label hargaLabel = new Label(String.valueOf(harga));
        hargaLabel.setStyle("-fx-font-size: 15;");
        hargaLabel.setPrefWidth(120);
        hargaLabel.setMinWidth(120);

        ComboBox<String> statusBox = new ComboBox<>();
        statusBox.setPrefWidth(140);

        PengirimanDAO pengirimanDAO = new PengirimanDAO();
        Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(idPesanan);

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
                    String display = item;
                    if (pengiriman.getMetodePengiriman() == 2 && "OTW".equals(item)) {
                        display = "Diambil";
                    }
                    setText(display);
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

                    String display = item;
                    if (pengiriman.getMetodePengiriman() == 2 && "OTW".equals(item)) {
                        display = "Diambil";
                    }

                    if (item.equals(selected)) {
                        setText(null);
                        setVisible(false);
                        setManaged(false);
                    } else {
                        setText(display);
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

    // >>> popup detail pesanan, ambil data dari getAllBahanPesanan(idPesanan)
   private void showOrderDetailPopup(int idPesanan) {
    PesananController pesananController = new PesananController();
    List<DaftarPesanan> bahanList = pesananController.getAllBahanPesanan(idPesanan);

    Popup popup = new Popup();

    VBox card = new VBox(16);
    card.setPadding(new Insets(18, 22, 18, 22));
    card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 18;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.22), 18, 0, 0, 6);"
    );
    card.setMinWidth(460);

    // === HEADER TITLE + CLOSE ===
    HBox header = new HBox();
    header.setAlignment(Pos.CENTER_LEFT);

    Label title = new Label("Detail Pesanan #" + idPesanan);
    title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));
    title.setTextFill(Color.web("#222222"));

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);

    Label close = new Label("✕");
    close.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
    close.setTextFill(Color.web("#999999"));
    close.setCursor(Cursor.HAND);
    close.setOnMouseEntered(e -> close.setTextFill(Color.web("#555555")));
    close.setOnMouseExited(e -> close.setTextFill(Color.web("#999999")));
    close.setOnMouseClicked(e -> popup.hide());

    header.getChildren().addAll(title, spacer, close);

    // === HEADER KOLOM ===
    HBox colHeader = new HBox(10);
    colHeader.setAlignment(Pos.CENTER_LEFT);
    colHeader.setPadding(new Insets(6, 10, 6, 12));
    colHeader.setStyle(
            "-fx-background-color: #f5f5f5;" +
            "-fx-background-radius: 10 10 0 0;"
    );

    Label namaHead = new Label("Nama Bahan");
    namaHead.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
    namaHead.setTextFill(Color.web("#666666"));
    namaHead.setPrefWidth(220);

    Label qtyHead = new Label("Qty");
    qtyHead.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
    qtyHead.setTextFill(Color.web("#666666"));
    qtyHead.setPrefWidth(40);
    qtyHead.setAlignment(Pos.CENTER_RIGHT);

    Label hargaHead = new Label("Harga");
    hargaHead.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
    hargaHead.setTextFill(Color.web("#666666"));
    hargaHead.setPrefWidth(120);
    hargaHead.setAlignment(Pos.CENTER_RIGHT);

    colHeader.getChildren().addAll(namaHead, qtyHead, hargaHead);

    // === LIST ITEM ===
    VBox listBox = new VBox(4);
    listBox.setFillWidth(true);
    listBox.setPadding(new Insets(6, 10, 8, 12));
    listBox.setStyle(
            "-fx-background-color: #fafafa;" +
            "-fx-background-radius: 0 0 10 10;"
    );

    DecimalFormat df = new DecimalFormat("#,###");
    int total = 0;

    if (bahanList != null && !bahanList.isEmpty()) {
        boolean even = false;
        for (DaftarPesanan d : bahanList) {
            HBox itemRow = new HBox(10);
            itemRow.setAlignment(Pos.CENTER_LEFT);
            itemRow.setPadding(new Insets(4, 0, 4, 0));

            if (even) {
                itemRow.setStyle("-fx-background-color: #f0f0f0;");
            }
            even = !even;

            Label nama = new Label(d.getNamaBahan());
            nama.setFont(Font.font("Century Gothic", 13));
            nama.setPrefWidth(220);

            Label qty = new Label("x" + d.getJumlahBahan());
            qty.setFont(Font.font("Century Gothic", 13));
            qty.setPrefWidth(40);
            qty.setAlignment(Pos.CENTER_RIGHT);

            int harga = d.getHargaBahan();       // harga per item
            Label hargaLabel = new Label("Rp " + df.format(harga));
            hargaLabel.setFont(Font.font("Century Gothic", 13));
            hargaLabel.setPrefWidth(120);
            hargaLabel.setAlignment(Pos.CENTER_RIGHT);

            itemRow.getChildren().addAll(nama, qty, hargaLabel);
            listBox.getChildren().add(itemRow);

            total += harga * d.getJumlahBahan(); // kalau hargaBahan = total, ganti jadi "total += harga;"
        }

        // garis + row total di bawah
        Region sep = new Region();
        sep.setPrefHeight(1);
        sep.setStyle("-fx-background-color: #dddddd;");
        VBox.setMargin(sep, new Insets(6, 0, 4, 0));

        HBox totalRow = new HBox(10);
        totalRow.setAlignment(Pos.CENTER_RIGHT);

        Label totalText = new Label("Total:");
        totalText.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));
        totalText.setTextFill(Color.web("#555555"));

        Label totalValue = new Label("Rp " + df.format(total));
        totalValue.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));
        totalValue.setTextFill(Color.web("#1f7a3b"));

        totalRow.getChildren().addAll(totalText, totalValue);

        listBox.getChildren().addAll(sep, totalRow);
    } else {
        Label kosong = new Label("Tidak ada data bahan untuk pesanan ini.");
        kosong.setFont(Font.font("Century Gothic", 14));
        kosong.setTextFill(Color.web("#777777"));
        kosong.setPadding(new Insets(4, 0, 4, 0));
        listBox.getChildren().add(kosong);
    }

    // ScrollPane dengan tinggi dinamis
    ScrollPane scroll = new ScrollPane(listBox);
    scroll.setFitToWidth(true);
    scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
    scroll.setStyle("-fx-background-color: transparent; -fx-background-insets: 0;");

    int rowCount = (bahanList == null) ? 1 : bahanList.size();
    double prefHeight = Math.min(60 + rowCount * 32, 260);  // makin sedikit item makin pendek
    scroll.setPrefViewportHeight(prefHeight);

    card.getChildren().addAll(header, colHeader, scroll);

    // biar klik di dalam card nggak nutup popup
    card.setOnMouseClicked(e -> e.consume());
    popup.getContent().add(card);
    popup.setAutoHide(true);

    // center di tengah stage
    if (ownerStage != null) {
        double popupWidth = card.getMinWidth();
        double popupHeight = 80 + prefHeight;
        double x = ownerStage.getX() + (ownerStage.getWidth() - popupWidth) / 2;
        double y = ownerStage.getY() + (ownerStage.getHeight() - popupHeight) / 2;
        popup.show(ownerStage, x, y);
    } else {
        popup.show(null);
    }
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
            profileLabel.setTextFill(Color.web("#0077cc"));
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

    // === PROFILE OVERLAY (SAMA KONSEPNYA DENGAN HomePagePenjual) ===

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
        // dim layer
        profileDimLayer = new Rectangle();
        profileDimLayer.setFill(Color.rgb(0, 0, 0, 0.45));
        profileDimLayer.widthProperty().bind(rootContainer.widthProperty());
        profileDimLayer.heightProperty().bind(rootContainer.heightProperty());
        profileDimLayer.setVisible(false);
        profileDimLayer.setOnMouseClicked(e -> hideProfileOverlay());

        // kartu profil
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

        int totalPesanan = listPesanan.size();
        int totalPenghasilan = 0;
        for (Pesanan pesanan : listPesanan) {
            totalPenghasilan += pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan());
        }

        VBox pesananCard = createProfileStatCard(
                "Total Pesanan Diterima",
                String.valueOf(totalPesanan),
                "pesanan",
                "#2196f3"
        );

        DecimalFormat df = new DecimalFormat("#,###");
        String totalPenghasilanStr = df.format(totalPenghasilan);

        VBox penghasilanCard = createProfileStatCard(
                "Total Penghasilan Didapat",
                "Rp " + totalPenghasilanStr,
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
