    package com.mycompany.app.Front;

    import com.mycompany.app.Back.DAO.*;
    import com.mycompany.app.Back.Logic.PengirimanController;
    import com.mycompany.app.Back.Logic.PesananController;
    import com.mycompany.app.Back.Logic.TimerController;

    import javafx.animation.KeyFrame;
    import javafx.animation.Timeline;
    import javafx.beans.property.IntegerProperty;
    import javafx.beans.property.SimpleIntegerProperty;
    import javafx.geometry.Bounds;
    import javafx.geometry.Insets;
    import javafx.geometry.Point2D;
    import javafx.geometry.Pos;
    import javafx.scene.Cursor;
    import javafx.scene.Scene;
    import javafx.scene.control.Label;
    import javafx.scene.effect.ColorAdjust;
    import javafx.scene.image.Image;
    import javafx.scene.image.ImageView;
    import javafx.scene.layout.*;
    import javafx.scene.paint.Color;
    import javafx.stage.Popup;
    import javafx.stage.Stage;
    import javafx.util.Duration;
    import javafx.scene.text.Font;
    import javafx.scene.text.FontWeight;
    import javafx.scene.control.ScrollPane;

    public class PesananPage {

        private PengirimanController pengirimanController;

        public Scene getDataPesananScene(Stage stage, String userType, String usernameStr) {
            this.pengirimanController = new PengirimanController();
            BorderPane root = new BorderPane();
            root.setStyle("-fx-background-color: #f4f5f7;");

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
            pesananLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
            pesananLabel.setStyle("-fx-underline: true;");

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

            homeLabel.setCursor(Cursor.HAND);
            pesananLabel.setCursor(Cursor.DEFAULT);
            saldoLabel.setCursor(Cursor.HAND);
            extraMenuLabel.setCursor(Cursor.DEFAULT);
            pesananUlasanLabel.setCursor(Cursor.DEFAULT);

            homeLabel.setOnMouseClicked(e -> {
                HomePage homePage = new HomePage();
                stage.setScene(homePage.getHomeScene(stage, userType, usernameStr));
            });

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

                pesananUlasanLabel.setCursor(Cursor.HAND);
                pesananUlasanLabel.setOnMouseClicked(e -> {
                    UlasanPelanggan ulasanPage = new UlasanPelanggan();
                    stage.setScene(ulasanPage.getUlasanScene(stage, userType, usernameStr));
                });
            } else {
                pesananLabel.setCursor(Cursor.HAND);
                pesananLabel.setOnMouseClicked(e -> {
                    DaftarPesananPage daftarPesananPage = new DaftarPesananPage();
                    stage.setScene(daftarPesananPage.getDaftarPesananScene(stage, userType, usernameStr));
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

            VBox centerBox = new VBox(40);
            centerBox.setAlignment(Pos.TOP_CENTER);
            centerBox.setPadding(new Insets(40, 0, 40, 0));

            ImageView mapView = new ImageView(
                    new Image(getClass().getResource("/Map.png").toExternalForm())
            );
            mapView.setPreserveRatio(true);
            mapView.setFitWidth(900);

            Pane pinLayer = new Pane();
            pinLayer.setPickOnBounds(false);

            StackPane mapWrapper = new StackPane();
            mapWrapper.getChildren().addAll(mapView, pinLayer);
            mapWrapper.setPadding(new Insets(0, 0, 20, 0));

            Point2D pelangganPoint = null;
            Point2D penjualPoint = null;
            
            PesananController pesananController = new PesananController();
            if (pesananController.getDetailStatusPesanan(usernameStr) != -1) {
                try {
                    pelangganPoint = pengirimanController.getPointPelanggan(usernameStr);
                    penjualPoint   = pengirimanController.getPointPenjual(usernameStr);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }

            ImageView pelangganPin = new ImageView();
            ImageView penjualPin   = new ImageView();

            Image imgPel = loadImageSafe("/pinPelanggan.png");
            if (imgPel != null) {
                pelangganPin.setImage(imgPel);
                pelangganPin.setFitWidth(40);
                pelangganPin.setPreserveRatio(true);
            }

            Image imgPen = loadImageSafe("/pinPenjual.png");
            if (imgPen != null) {
                penjualPin.setImage(imgPen);
                penjualPin.setFitWidth(40);
                penjualPin.setPreserveRatio(true);
            }

            if (pelangganPoint != null && imgPel != null) {
                pinLayer.getChildren().add(pelangganPin);
            }
            if (penjualPoint != null && imgPen != null) {
                pinLayer.getChildren().add(penjualPin);
            }

            Point2D finalPelangganPoint = pelangganPoint;
            Point2D finalPenjualPoint = penjualPoint;

            mapView.boundsInParentProperty().addListener((obs, oldB, newB) -> {
                if (newB == null) return;

                if (finalPelangganPoint != null && pelangganPin.getImage() != null) {
                    double x = newB.getMinX() + finalPelangganPoint.getX() * newB.getWidth();
                    double y = newB.getMinY() + finalPelangganPoint.getY() * newB.getHeight();

                    double w = pelangganPin.getFitWidth();
                    if (w <= 0) {
                        w = pelangganPin.getImage().getWidth();
                    }

                    pelangganPin.setLayoutX(x - w / 2);
                    pelangganPin.setLayoutY(y - w);
                }

                if (finalPenjualPoint != null && penjualPin.getImage() != null) {
                    double x = newB.getMinX() + finalPenjualPoint.getX() * newB.getWidth();
                    double y = newB.getMinY() + finalPenjualPoint.getY() * newB.getHeight();

                    double w = penjualPin.getFitWidth();
                    if (w <= 0) {
                        w = penjualPin.getImage().getWidth();
                    }

                    penjualPin.setLayoutX(x - w / 2);
                    penjualPin.setLayoutY(y - w);
                }
            });

            VBox statusCard = new VBox(20);
            statusCard.setPadding(new Insets(22, 32, 24, 32));
            statusCard.setAlignment(Pos.TOP_LEFT);
            statusCard.setMaxWidth(800);
            statusCard.setStyle(
                    "-fx-background-color: #e5431bff;" +
                            "-fx-background-radius: 20;"
            );

            HBox topRow = new HBox();
            topRow.setAlignment(Pos.CENTER_LEFT);

            Label statusLabel = new Label("Pesanan sedang berlangsung...");
            statusLabel.setTextFill(Color.WHITE);
            statusLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 22));

            Region topSpacer = new Region();
            HBox.setHgrow(topSpacer, Priority.ALWAYS);

            long duration = 0;
            try {
                TimerController timer = TimerController.createTimer();
                // timer.startTimerPelanggan(usernameStr, pengirimanController.timerCounter(usernameStr));
                duration = timer.getSecondTimerPelanggan(usernameStr);
                System.out.println(String.valueOf("duration : " + duration));
                System.out.println(String.valueOf(System.currentTimeMillis()/1000));
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            if (duration < 0) {
                duration = 0;
            }

            int totalSeconds = (int) (duration);

            Label timeLabel = new Label();
            timeLabel.setTextFill(Color.WHITE);
            timeLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));
            timeLabel.setText(formatSecondsToMMSS(totalSeconds));

            String diterimaPath = "/ProgressPesanan/Diterima.png";
            String diantarPath  = "/ProgressPesanan/Diantar.png";
            String selesaiPath  = "/ProgressPesanan/Selesai.png";

            ImageView progressView = createProgressImageView(diterimaPath);
            progressView.setPreserveRatio(true);
            progressView.setFitWidth(750);

            int status = pesananController.getDetailStatusPesanan(usernameStr);
            PengirimanController pengirimanController = new PengirimanController();
            Pengiriman pengirimanInit = pengirimanController.getDataPengiriman(usernameStr);
            

            // default: hide map & time
            mapWrapper.setVisible(true);
            mapWrapper.setManaged(true);
            timeLabel.setVisible(false);

            // pilih progress image default (diterima)
            Image imgDefault = loadImageSafe(diterimaPath);
            if (imgDefault != null) progressView.setImage(imgDefault);

            // ===== STATUS HANDLING =====
            if (status == -1 || status == 0) {
                // Tidak ada pesanan
                mapWrapper.setVisible(false);
                mapWrapper.setManaged(false);
                statusLabel.setText("Tidak ada pesanan saat ini");

            } else if (status == 1) {
                // Menunggu toko terima
                statusLabel.setText("Menunggu pesanan diterima toko");

            } else if (status == 2) {
                // Masak
                statusLabel.setText("Pesananmu sedang dimasak toko");

            } else if (status == 3 && pengirimanInit != null) {
                if (pengirimanInit.getMetodePengiriman() == 1) {
                    // DIANTAR → masih pakai fase "sedang diantar"
                    statusLabel.setText("Pesananmu sedang diantar oleh kurir");
                    timeLabel.setVisible(true);

                    Image img = loadImageSafe(diantarPath);
                    if (img != null) progressView.setImage(img);
                } else {
                    // DIAMBIL → langsung dianggap selesai
                    mapWrapper.setVisible(false);
                    mapWrapper.setManaged(false);

                    statusLabel.setText("Hore! Pesananmu sudah selesai, silakan menikmati!");
                    Image img = loadImageSafe(selesaiPath);
                    if (img != null) progressView.setImage(img);
                }
            } else if (pesananController.isPesananDone(usernameStr)) {
                mapWrapper.setVisible(false);
                mapWrapper.setManaged(false);
                Image img = loadImageSafe(selesaiPath);
                if (img != null) progressView.setImage(img);
            }


            final boolean[] isDoneFlag = {false};
            PelangganDAO pelangganDAO = new PelangganDAO();
            Pelanggan pelanggan = pelangganDAO.searchPelangganByName(usernameStr);
            PesananDAO pesananDAO = new PesananDAO();
            Pesanan pesanan = pesananDAO.getPesananOngoingByIDPelanggan(pelanggan.getIdPelanggan());     
            PengirimanDAO pengirimanDAO = new PengirimanDAO();
            
            Timeline checkTimerTimeline = new Timeline(
            new KeyFrame(Duration.seconds(1), e -> {
                timerController.getSecondTimerPelanggan(usernameStr);
                if (pesanan != null) {
                    Pengiriman pengiriman = pengirimanDAO.searchPengirimanByIdPesanan(pesanan.getIdPesanan());
                    if (pengiriman.getStatusPengiriman() == Pengiriman.statusPengirimanEnum.DONE.ordinal() && !isDoneFlag[0]) {
                        isDoneFlag[0] = true; 

                        // Hide map
                        mapWrapper.setVisible(false);
                        mapWrapper.setManaged(false);

                        // Update label
                        if (pengiriman.getMetodePengiriman() == 1) {
                            statusLabel.setText("Hore! Pesananmu sudah sampai!");
                        }
                        else {
                            statusLabel.setText("Hore! Pesananmu sudah selesai, silakan menikmati!");
                        }
                        

                        // progress selesai
                        Image img = loadImageSafe(selesaiPath);
                        if (img != null) {
                            progressView.setImage(img);
                        }
                        // sembunyikan timer
                        timeLabel.setVisible(false);
                    }
                }
            })
        );

        checkTimerTimeline.setCycleCount(Timeline.INDEFINITE);
        checkTimerTimeline.play();
           
            // ========== TIMER ONLY IF STATUS 3 ==========
        if (status == 3) {
                IntegerProperty remainingSeconds = new SimpleIntegerProperty(totalSeconds);

                timeLabel.setText(formatSecondsToMMSS(remainingSeconds.get()));
                final int finalTotal = totalSeconds;

                Timeline timeline = new Timeline(
                    new KeyFrame(Duration.seconds(1), e -> {

                        int current = remainingSeconds.get() - 1;
                        remainingSeconds.set(current);

                        if (current < 0) {
                            remainingSeconds.set(0);
                            return;
                        }

                        // update label
                        timeLabel.setText(formatSecondsToMMSS(current));

                        // Ubah progress image setelah 60 detik berjalan
                        int elapsed = finalTotal - current;
                        if (elapsed == 60) {
                            Image img = loadImageSafe(diantarPath);
                            if (img != null) progressView.setImage(img);
                        }

                        // timer habis → set image selesai
                        if (current == 0) {
                            Image img = loadImageSafe(selesaiPath);
                            if (img != null) progressView.setImage(img);
                        }

                    })
                );

                timeline.setCycleCount(totalSeconds);
                timeline.play();
            }


            // ====== BUILD LAYOUT (harus dipasang lagi!) ======
            topRow.getChildren().addAll(statusLabel, topSpacer, timeLabel);
            statusCard.getChildren().addAll(topRow, progressView);
            centerBox.getChildren().addAll(mapWrapper, statusCard);

            ScrollPane scrollPane = new ScrollPane(centerBox);
            scrollPane.setFitToWidth(true);
            scrollPane.setPannable(true);
            scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
            scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
            scrollPane.setStyle("-fx-background-color: transparent;");

            root.setTop(navbar);
            root.setCenter(scrollPane);


            Scene scene = new Scene(root);
            root.prefWidthProperty().bind(stage.widthProperty());
            root.prefHeightProperty().bind(stage.heightProperty());

            return scene;
        }

        private String formatSecondsToMMSS(int totalSeconds) {
            int minutes = totalSeconds / 60;
            int seconds = totalSeconds % 60;
            return String.format("%02d:%02d", minutes, seconds);
        }

        private Image loadImageSafe(String path) {
            var url = getClass().getResource(path);
            if (url == null) {
                System.out.println("Resource tidak ditemukan: " + path);
                return null;
            }
            return new Image(url.toExternalForm());
        }

        private ImageView createProgressImageView(String path) {
            Image img = loadImageSafe(path);
            ImageView iv = new ImageView();
            if (img != null) {
                iv.setImage(img);
            }
            return iv;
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
