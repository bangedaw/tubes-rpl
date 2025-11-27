    package com.mycompany.app.Front;

    import com.mycompany.app.Back.DAO.PesananDAO;
    import com.mycompany.app.Back.DAO.Bahan;
    import com.mycompany.app.Back.DAO.Toko;
    import com.mycompany.app.Back.Logic.SearchController;
    import com.mycompany.app.Back.Logic.TimerController;
    import com.mycompany.app.Back.Logic.TokoController;
    import com.mycompany.app.Back.Logic.KeranjangController;
    import com.mycompany.app.Back.Logic.PengirimanController;


    import javafx.geometry.Bounds;
    import javafx.geometry.Insets;
    import javafx.geometry.Pos;
    import javafx.scene.Cursor;
    import javafx.scene.Scene;
    import javafx.scene.control.Button;
    import javafx.scene.control.Label;
    import javafx.scene.control.ScrollPane;
    import javafx.scene.control.TextField;
    import javafx.scene.control.ComboBox;
    import javafx.scene.effect.ColorAdjust;
    import javafx.scene.image.Image;
    import javafx.scene.image.ImageView;
    import javafx.scene.layout.*;
    import javafx.scene.paint.Color;
    import javafx.scene.paint.CycleMethod;
    import javafx.scene.paint.LinearGradient;
    import javafx.scene.paint.Stop;
    import javafx.scene.shape.Rectangle;
    import javafx.scene.text.Font;
    import javafx.scene.text.FontWeight;
    import javafx.stage.Popup;
    import javafx.stage.Stage;
    import javafx.geometry.Rectangle2D;

    import java.util.List;

    public class HomePage {

        public Scene getHomeScene(Stage stage, String userType, String usernameStr) {

            TimerController timerController = TimerController.createTimer();
            long tumbal = timerController.getSecondTimerPelanggan(usernameStr);
            TokoController tokoController = new TokoController();
            SearchController searchController = new SearchController();
            final PengirimanController pengiriman = new PengirimanController();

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
            homeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
            homeLabel.setStyle("-fx-underline: true;");

            Label pesananLabel = new Label();
            pesananLabel.setTextFill(Color.WHITE);
            pesananLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

            Label saldoLabel = new Label("Saldo");
            saldoLabel.setTextFill(Color.WHITE);
            saldoLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));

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

            homeLabel.setCursor(Cursor.DEFAULT);
            pesananLabel.setCursor(Cursor.HAND);
            saldoLabel.setCursor(Cursor.HAND);
            extraMenuLabel.setCursor(Cursor.DEFAULT);
            pesananUlasanLabel.setCursor(Cursor.DEFAULT);  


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

            if ("Pelanggan".equalsIgnoreCase(userType)) {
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

            VBox centerBox = new VBox(20);
            centerBox.setPadding(new Insets(20, 25, 25, 25));
            centerBox.setStyle("-fx-background-color: #f2f2f2;");
            centerBox.setAlignment(Pos.TOP_CENTER);

            StackPane bannerStack = new StackPane();

            HBox banner = new HBox();
            banner.setPrefHeight(350);

            StackPane leftBanner = new StackPane();
            String imageUrl1 = getClass().getResource("/ads/1_1.jpg").toExternalForm();
            leftBanner.setStyle(
                    "-fx-background-image: url('" + imageUrl1 + "');" +
                            "-fx-background-size: cover;" +
                            "-fx-background-position: center center;"
            );
            HBox.setHgrow(leftBanner, Priority.ALWAYS);

            Rectangle maskLeft = new Rectangle();
            maskLeft.widthProperty().bind(leftBanner.widthProperty());
            maskLeft.heightProperty().bind(leftBanner.heightProperty());
            maskLeft.setFill(new LinearGradient(
                    0, 0, 1, 0,
                    true, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.rgb(0, 0, 0, 0.45)),
                    new Stop(0.6, Color.TRANSPARENT)
            ));
            leftBanner.getChildren().add(maskLeft);

            StackPane rightBanner = new StackPane();
            String imageUrl2 = getClass().getResource("/ads/1_2.jpg").toExternalForm();
            rightBanner.setStyle(
                    "-fx-background-image: url('" + imageUrl2 + "');" +
                            "-fx-background-size: cover;" +
                            "-fx-background-position: center center;"
            );
            HBox.setHgrow(rightBanner, Priority.ALWAYS);

            Rectangle maskRight = new Rectangle();
            maskRight.widthProperty().bind(rightBanner.widthProperty());
            maskRight.heightProperty().bind(rightBanner.heightProperty());
            maskRight.setFill(new LinearGradient(
                    1, 0, 0, 0,
                    true, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.rgb(0, 0, 0, 0.45)),
                    new Stop(0.6, Color.TRANSPARENT)
            ));
            rightBanner.getChildren().add(maskRight);

            banner.getChildren().addAll(leftBanner, rightBanner);

            Image imgPrev = new Image(getClass().getResourceAsStream("/leftArrow.png"));
            ImageView ivPrev = new ImageView(imgPrev);
            ivPrev.setFitWidth(20);
            ivPrev.setFitHeight(20);
            Button btnPrev = new Button();
            btnPrev.setGraphic(ivPrev);
            btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: white;");
            btnPrev.setPrefSize(36, 36);
            btnPrev.setOnMouseEntered(e ->
                    btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: #e6e6e6;")
            );
            btnPrev.setOnMouseExited(e ->
                    btnPrev.setStyle("-fx-background-radius: 100; -fx-background-color: white;")
            );

            Image imgNext = new Image(getClass().getResourceAsStream("/rightArrow.png"));
            ImageView ivNext = new ImageView(imgNext);
            ivNext.setFitWidth(20);
            ivNext.setFitHeight(20);
            Button btnNext = new Button();
            btnNext.setGraphic(ivNext);
            btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: white;");
            btnNext.setPrefSize(36, 36);
            btnNext.setOnMouseEntered(e ->
                    btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: #e6e6e6;")
            );
            btnNext.setOnMouseExited(e ->
                    btnNext.setStyle("-fx-background-radius: 100; -fx-background-color: white;")
            );

            StackPane.setAlignment(btnPrev, Pos.CENTER_LEFT);
            StackPane.setMargin(btnPrev, new Insets(0, 0, 0, 10));
            StackPane.setAlignment(btnNext, Pos.CENTER_RIGHT);
            StackPane.setMargin(btnNext, new Insets(0, 10, 0, 0));

            bannerStack.getChildren().addAll(banner, btnPrev, btnNext);

            HBox searchBox = new HBox(20);
            searchBox.setPadding(new Insets(15, 0, 10, 0));
            searchBox.setAlignment(Pos.CENTER);

            ComboBox<String> filterCombo = new ComboBox<>();
            filterCombo.getItems().addAll("Makanan", "Restoran");
            filterCombo.setValue("Makanan");
            filterCombo.setPrefWidth(200);
            filterCombo.setPrefHeight(45);
            filterCombo.setStyle(
                    "-fx-background-radius: 18;" +
                            "-fx-border-radius: 18;" +
                            "-fx-background-color: white;" +
                            "-fx-border-color: #dddddd;" +
                            "-fx-font-size: 20;" +
                            "-fx-font-family: 'Century Gothic';"
            );

            Image imgSearch = new Image(getClass().getResourceAsStream("/search.png"));
            ImageView ivSearch = new ImageView(imgSearch);
            ivSearch.setFitWidth(22);
            ivSearch.setFitHeight(22);

            TextField searchField = new TextField();
            searchField.setPromptText("Cari Makanan");
            searchField.setPrefHeight(45);
            searchField.setPrefWidth(450);
            searchField.setStyle(
                    "-fx-background-radius: 18;" +
                            "-fx-border-radius: 18;" +
                            "-fx-background-color: white;" +
                            "-fx-border-color: #dddddd;" +
                            "-fx-font-size: 20;" +
                            "-fx-font-family: 'Century Gothic';" +
                            "-fx-padding: 0 0 0 35;"
            );

            StackPane searchStack = new StackPane(searchField);
            StackPane.setAlignment(ivSearch, Pos.CENTER_LEFT);
            StackPane.setMargin(ivSearch, new Insets(0, 0, 0, 10));
            searchStack.getChildren().add(ivSearch);

            searchBox.getChildren().addAll(filterCombo, searchStack);

            GridPane grid = new GridPane();
            grid.setHgap(25);
            grid.setVgap(25);
            grid.setPadding(new Insets(5, 0, 0, 0));
            grid.setAlignment(Pos.TOP_CENTER);

           Runnable refreshTop20 = () -> {
    grid.getChildren().clear();
    String mode = filterCombo.getValue();

    if ("Makanan".equals(mode)) {
        List<Bahan> list = tokoController.getTopAllBahan();
        for (int i = 0; i < list.size(); i++) {
            Bahan b = list.get(i);
            addFoodCard(grid, i % 4, i / 4, b, b.getNamaPenjual(), stage, userType, usernameStr);
        }
    } else {
        List<Toko> list = tokoController.getTopAllToko();
        for (int i = 0; i < list.size(); i++) {
            Toko t = list.get(i);
            addRestaurantCard(
                    grid,
                    i % 4,
                    i / 4,
                    t,
                    stage,
                    userType,
                    usernameStr,
                    pengiriman
            );
        }
    }
};

            java.util.function.BiConsumer<String, String> refreshSearch = (mode, keyword) -> {
                grid.getChildren().clear();
                keyword = keyword == null ? "" : keyword.trim();

                if (keyword.isEmpty()) {
                    refreshTop20.run();
                    return;
                }

                if ("Makanan".equals(mode)) {
                    List<Bahan> list = searchController.searchBahanControl(keyword);
                    for (int i = 0; i < list.size(); i++) {
                        Bahan b = list.get(i);
                        addFoodCard(grid, i % 4, i / 4, b, b.getNamaPenjual(), stage, userType, usernameStr);
                    }
                    } else {
        List<Toko> list = searchController.searchPenjualControl(keyword);
        for (int i = 0; i < list.size(); i++) {
            Toko t = list.get(i);
            addRestaurantCard(
                    grid,
                    i % 4,
                    i / 4,
                    t,
                    stage,
                    userType,
                    usernameStr,
                    pengiriman
            );
        }
    }
};


            refreshTop20.run();

            filterCombo.valueProperty().addListener((obs, oldVal, newVal) -> {
                if ("Makanan".equals(newVal)) {
                    searchField.setPromptText("Cari Makanan");
                } else {
                    searchField.setPromptText("Cari Restoran");
                }
                searchField.clear();
                refreshTop20.run();
            });

            searchField.setOnAction(e -> {
                String mode = filterCombo.getValue();
                String keyword = searchField.getText();
                refreshSearch.accept(mode, keyword);
            });

            Region bottomSpacer = new Region();
            bottomSpacer.setPrefHeight(60);   

            centerBox.getChildren().addAll(bannerStack, searchBox, grid, bottomSpacer);


            ScrollPane scrollPane = new ScrollPane(centerBox);
            scrollPane.setFitToWidth(true);
            scrollPane.setPannable(true);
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
   private void addFoodCard(GridPane grid,
                         int col,
                         int row,
                         Bahan bahan,
                         String restaurant,
                         Stage stage,
                         String userType,
                         String usernameStr) {

    String title = bahan.getNamaBahan();
    String imagePath = bahan.getImagePath();

    int hargaInt = bahan.getHarga();
    int stokInt  = bahan.getStok();

    String hargaText = "Rp " + hargaInt;
    String stokText  = "Stok: " + stokInt + " porsi";

    // === KARTU ===
    VBox card = new VBox(10);
    card.setPadding(new Insets(10));
    card.setAlignment(Pos.TOP_CENTER);
    card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 16;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);"
    );
    card.setPrefWidth(330);
    card.setPrefHeight(300);

    // === GAMBAR: cover pakai viewport ===
    double targetW = 310;
    double targetH = 200;

    Image img;
    try {
        if (imagePath != null && !imagePath.trim().isEmpty()) {
            img = new Image(imagePath);
        } else {
            img = new Image("/White.png");
        }
    } catch (Exception ex) {
        img = new Image("/White.png");
    }

    ImageView imgView = new ImageView(img);

    double imgW = img.getWidth();
    double imgH = img.getHeight();
    if (imgW > 0 && imgH > 0) {
        double viewRatio = targetW / targetH;
        double imgRatio  = imgW / imgH;

        double vw, vh, vx, vy;

        if (imgRatio > viewRatio) {
            vh = imgH;
            vw = vh * viewRatio;
            vx = (imgW - vw) / 2.0;
            vy = 0;
        } else {
            vw = imgW;
            vh = vw / viewRatio;
            vx = 0;
            vy = (imgH - vh) / 2.0;
        }

        imgView.setViewport(new Rectangle2D(vx, vy, vw, vh));
    }

    imgView.setFitWidth(targetW);
    imgView.setFitHeight(targetH);
    imgView.setPreserveRatio(true);
    imgView.setSmooth(true);

    StackPane imageWrapper = new StackPane(imgView);
    imageWrapper.setAlignment(Pos.CENTER);
    imageWrapper.setPrefSize(targetW, targetH);

    Rectangle clip = new Rectangle(targetW, targetH);
    clip.setArcWidth(16);
    clip.setArcHeight(16);
    imageWrapper.setClip(clip);

    // === TEKS ===
    VBox textBox = new VBox(4);
    textBox.setAlignment(Pos.TOP_LEFT);
    textBox.setPadding(new Insets(8, 6, 4, 6));

    Label titleLbl = new Label(title);
    titleLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));
    titleLbl.setTextFill(Color.web("#222222"));

    Label hargaLbl = new Label(hargaText);
    hargaLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 17));
    hargaLbl.setTextFill(Color.web("#1f7a3b"));

    HBox topRow = new HBox();
    topRow.setAlignment(Pos.CENTER_LEFT);
    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);
    topRow.getChildren().addAll(titleLbl, spacer, hargaLbl);

    Label restoLbl = new Label(restaurant);
    restoLbl.setFont(Font.font("Century Gothic", 12));
    restoLbl.setTextFill(Color.web("#777777"));

    Label stokLbl = new Label(stokText);
    stokLbl.setFont(Font.font("Century Gothic", 11));
    stokLbl.setTextFill(Color.web("#777777"));

    textBox.getChildren().addAll(topRow, restoLbl, stokLbl);

    card.getChildren().addAll(imageWrapper, textBox);

    // === CLICK BEHAVIOUR + GREY-OUT JIKA HABIS ===
    if ("Pelanggan".equalsIgnoreCase(userType)) {
        if (stokInt <= 0) {
            // stok habis → grey out & popup saja
            card.setOpacity(0.45);
            card.setCursor(Cursor.DEFAULT);

            // warna teks sedikit lebih pudar
            titleLbl.setTextFill(Color.web("#999999"));
            hargaLbl.setTextFill(Color.web("#999999"));
            restoLbl.setTextFill(Color.web("#aaaaaa"));
            stokLbl.setTextFill(Color.web("#aaaaaa"));

            card.setOnMouseClicked(e -> showOutOfStockPopup(stage));
        } else {
            // stok masih ada → normal
            card.setCursor(Cursor.HAND);
            card.setOnMouseClicked(e -> {
                FoodInspectionPage foodPage = new FoodInspectionPage();
                Scene inspectionScene = foodPage.getFoodInspectionScene(
                        stage,
                        bahan,
                        usernameStr,
                        userType
                );
                stage.setScene(inspectionScene);
            });
        }
    }

    grid.add(card, col, row);
}

private void showOutOfStockPopup(Stage stage) {
    Popup popup = new Popup();

    VBox box = new VBox(12);
    box.setAlignment(Pos.CENTER_LEFT);
    box.setPadding(new Insets(20));
    box.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 14;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 18, 0, 0, 6);"
    );
    box.setMinWidth(320);

    Label titleLbl = new Label("Stok Habis");
    titleLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
    titleLbl.setTextFill(Color.web("#d84315"));

    Label msgLbl = new Label("Maaf, silahkan pesan makanan lain.");
    msgLbl.setFont(Font.font("Century Gothic", 14));
    msgLbl.setTextFill(Color.web("#555555"));
    msgLbl.setWrapText(true);
    msgLbl.setMaxWidth(300);

    Button okBtn = new Button("OK");
    okBtn.setFont(Font.font("Century Gothic", 14));
    okBtn.setCursor(Cursor.HAND);
    okBtn.setStyle(
            "-fx-background-color: #d84315;" +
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
      private void addRestaurantCard(GridPane grid,
                               int col,
                               int row,
                               Toko toko,
                               Stage stage,
                               String userType,
                               String usernameStr,
                               PengirimanController pengiriman) {

    String title = toko.getNamaPenjual();
    String imagePath = toko.getImagePath();   // path foto toko

    VBox card = new VBox(10);
    card.setPadding(new Insets(10));
    card.setAlignment(Pos.TOP_CENTER);
    card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 16;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);"
    );
    card.setPrefWidth(330);
    card.setPrefHeight(300);

    // ==== IMAGE COVER ala food card ====
    double targetW = 310;   // dalam card, setelah padding
    double targetH = 200;

    Image img;
    try {
        if (imagePath != null && !imagePath.trim().isEmpty()) {
            img = new Image(imagePath);
        } else {
            img = new Image("/White.png");
        }
    } catch (Exception ex) {
        img = new Image("/White.png");
    }

    ImageView imgView = new ImageView(img);

    double imgW = img.getWidth();
    double imgH = img.getHeight();
    if (imgW > 0 && imgH > 0) {
        double viewRatio = targetW / targetH;
        double imgRatio  = imgW / imgH;

        double vw, vh, vx, vy;
        if (imgRatio > viewRatio) {
            // gambar lebih lebar → crop kiri–kanan
            vh = imgH;
            vw = vh * viewRatio;
            vx = (imgW - vw) / 2.0;
            vy = 0;
        } else {
            // gambar lebih tinggi → crop atas–bawah
            vw = imgW;
            vh = vw / viewRatio;
            vx = 0;
            vy = (imgH - vh) / 2.0;
        }
        imgView.setViewport(new Rectangle2D(vx, vy, vw, vh));
    }

    imgView.setFitWidth(targetW);
    imgView.setFitHeight(targetH);
    imgView.setPreserveRatio(true);
    imgView.setSmooth(true);

    StackPane imageWrapper = new StackPane(imgView);
    imageWrapper.setAlignment(Pos.CENTER);
    imageWrapper.setPrefSize(targetW, targetH);

    Rectangle clip = new Rectangle(targetW, targetH);
    clip.setArcWidth(16);
    clip.setArcHeight(16);
    imageWrapper.setClip(clip);

    // ==== TEXT ====
    VBox textBox = new VBox(4);
    textBox.setAlignment(Pos.TOP_LEFT);
    textBox.setPadding(new Insets(8, 6, 4, 6));

    Label titleLbl = new Label(title);
    titleLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));
    titleLbl.setTextFill(Color.web("#222222"));

    PengirimanController pengirimanController = new PengirimanController();
    System.out.println(String.valueOf("Pembeli" + usernameStr));
    System.out.println(String.valueOf("penjual" + title));
    Double jarak = pengirimanController.hitungJarakPelangganPenjual(usernameStr, title);
    System.out.println(String.valueOf(jarak));

    Label restoLbl = new Label(jarak.toString() + " km");
    restoLbl.setFont(Font.font("Century Gothic", 13));
    restoLbl.setTextFill(Color.GRAY);

    textBox.getChildren().addAll(titleLbl, restoLbl);

    card.getChildren().addAll(imageWrapper, textBox);

    // ==== CLICK BEHAVIOUR ====
    card.setCursor(Cursor.HAND);
    card.setOnMouseClicked(e -> {
        HomePagePenjual profilPage = new HomePagePenjual();
        stage.setScene(
                profilPage.getHomePenjual(
                        stage,
                        userType,
                        usernameStr,
                        toko.getNamaPenjual(),
                        jarak
                )
        );
    });

    grid.add(card, col, row);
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
