package com.mycompany.app.Front;

import com.mycompany.app.Back.DAO.*;
import com.mycompany.app.Back.Logic.PesananController;
import com.mycompany.app.Back.Logic.TimerController;
import com.mycompany.app.Back.Logic.TokoController;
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
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.geometry.Rectangle2D;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;

public class HomePagePenjual {

    private Stage ownerStage;
    private boolean isPelanggan;
    private String currentUserType;
    private String currentUserName;
    private String currentNamaToko;
    private Double currentJarak;

    private TokoController tokoController = new TokoController();

    private FlowPane menuGrid;

    private StackPane rootContainer;
    private StackPane profileOverlay;
    private Rectangle profileDimLayer;

    public Scene getHomePenjual(Stage stage,
                                String userType,
                                String userName,
                                String namaToko,
                                Double jarak) {

        this.ownerStage = stage;
        this.currentUserType = userType;
        this.currentUserName = userName;
        this.currentNamaToko = namaToko;
        this.currentJarak = jarak;
        this.isPelanggan = "Pelanggan".equalsIgnoreCase(userType);

        TimerController timerController = TimerController.createTimer();
        long tumbal = timerController.getSecondTimerPelanggan(userName);

        StackPane root = new StackPane();
        this.rootContainer = root;
        BorderPane mainRoot = new BorderPane();
        root.getChildren().add(mainRoot);

        root.setStyle("-fx-background-color: #f4f5f7;");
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
        if (isPelanggan) {
            homeLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 18));
            homeLabel.setStyle("-fx-underline: false;");
        } else {
            homeLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
            homeLabel.setStyle("-fx-underline: true;");
        }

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
        mainRoot.setTop(navbar);

        homeLabel.setCursor(isPelanggan ? Cursor.HAND : Cursor.DEFAULT);
        pesananLabel.setCursor(Cursor.HAND);
        saldoLabel.setCursor(Cursor.HAND);
        extraMenuLabel.setCursor(isPelanggan ? Cursor.HAND : Cursor.DEFAULT);
        pesananUlasanLabel.setCursor(isPelanggan ? Cursor.HAND : Cursor.DEFAULT);

        if (isPelanggan) {
            homeLabel.setOnMouseClicked(e -> {
                HomePage homePage = new HomePage();
                stage.setScene(homePage.getHomeScene(stage, currentUserType, currentUserName));
            });

            pesananLabel.setOnMouseClicked(e -> {
                PesananPage pesananPage = new PesananPage();
                stage.setScene(pesananPage.getDataPesananScene(stage, currentUserType, currentUserName));
            });

            pesananUlasanLabel.setOnMouseClicked(e -> {
                UlasanPelanggan ulasanPage = new UlasanPelanggan();
                stage.setScene(ulasanPage.getUlasanScene(stage, currentUserType, currentUserName));
            });

            extraMenuLabel.setOnMouseClicked(e -> {
                KeranjangPage keranjangPage = new KeranjangPage();
                stage.setScene(keranjangPage.getKeranjangScene(stage, currentUserType, currentUserName));
            });
        } else {
            pesananLabel.setOnMouseClicked(e -> {
                DaftarPesananPage daftarPesananPage = new DaftarPesananPage();
                stage.setScene(daftarPesananPage.getDaftarPesananScene(stage, currentUserType, currentUserName));
            });
        }

        saldoLabel.setOnMouseClicked(e -> {
            SaldoPage saldoPage = new SaldoPage();
            stage.setScene(saldoPage.getSaldoScene(stage, currentUserType, currentUserName));
        });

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

        VBox centerRoot = new VBox();
        centerRoot.setAlignment(Pos.TOP_CENTER);
        centerRoot.setPadding(new Insets(30, 0, 40, 0));

        VBox contentBox = new VBox(28);
        contentBox.setAlignment(Pos.TOP_LEFT);
        contentBox.setMaxWidth(1060);
        contentBox.setFillWidth(true);

        HBox topRow = new HBox(24);
        topRow.setAlignment(Pos.TOP_LEFT);

        VBox profileCard = buildProfileCard(userType);
        VBox reviewPreview = buildReviewPreview();

        Button lihatSemuaBtn = new Button("Lihat Semua Ulasan");
        lihatSemuaBtn.setCursor(Cursor.HAND);
        lihatSemuaBtn.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 18));
        lihatSemuaBtn.setTextFill(Color.WHITE);
        lihatSemuaBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 999;" +
                        "-fx-padding: 10 60 10 60;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 6, 0, 0, 2);"
        );

        lihatSemuaBtn.setOnMouseEntered(e -> lihatSemuaBtn.setStyle(
                "-fx-background-color: #16602d;" +
                        "-fx-background-radius: 999;" +
                        "-fx-padding: 10 60 10 60;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 6, 0, 0, 2);"
        ));
        lihatSemuaBtn.setOnMouseExited(e -> lihatSemuaBtn.setStyle(
                "-fx-background-color: #1f7a3b;" +
                        "-fx-background-radius: 999;" +
                        "-fx-padding: 10 60 10 60;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.18), 6, 0, 0, 2);"
        ));

        lihatSemuaBtn.setOnAction(e -> showReviewsPopup(stage, currentNamaToko, userType));
        HBox lihatSemuaWrapper = new HBox(lihatSemuaBtn);
        lihatSemuaWrapper.setAlignment(Pos.CENTER);
        lihatSemuaWrapper.setPadding(new Insets(12, 0, 0, 0));

        VBox rightColumn = new VBox(12, reviewPreview, lihatSemuaWrapper);
        rightColumn.setAlignment(Pos.TOP_CENTER);
        topRow.getChildren().addAll(profileCard, rightColumn);

        contentBox.getChildren().add(topRow);

        if (!isPelanggan) {
            HBox addRow = new HBox(12);
            addRow.setAlignment(Pos.CENTER_LEFT);

            StackPane plusCircle = new StackPane();
            plusCircle.setCursor(Cursor.HAND);
            plusCircle.setStyle(
                    "-fx-background-color: #1f7a3b;" +
                            "-fx-background-radius: 999;" +
                            "-fx-min-width: 54;" +
                            "-fx-min-height: 54;" +
                            "-fx-max-width: 54;" +
                            "-fx-max-height: 54;" +
                            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 8, 0, 0, 3);"
            );
            Label plusLabel = new Label("+");
            plusLabel.setTextFill(Color.WHITE);
            plusLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 36));
            plusCircle.getChildren().add(plusLabel);

            Label tambahText = new Label("Tambah bahan");
            tambahText.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 18));
            tambahText.setTextFill(Color.web("#333333"));

            HBox clickable = new HBox(12, plusCircle, tambahText);
            clickable.setAlignment(Pos.CENTER_LEFT);
            clickable.setCursor(Cursor.HAND);
            clickable.setOnMouseClicked(e -> showAddMenuPopup());

            Button statusBtn = new Button("Open");
            statusBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));
            statusBtn.setTextFill(Color.WHITE);
            statusBtn.setCursor(Cursor.HAND);
            statusBtn.setStyle(
                    "-fx-background-color: #28a745;" +
                            "-fx-background-radius: 999;" +
                            "-fx-padding: 6 28 6 28;"
            );

            final boolean[] isOpen = { true };
            TokoController tokoController = new TokoController();
            statusBtn.setOnAction(e -> {
                isOpen[0] = !isOpen[0];
                if (isOpen[0]) {
                                    statusBtn.setText("Open");
                statusBtn.setStyle(
                        "-fx-background-color: #28a745;" +
                                "-fx-background-radius: 999;" +
                                "-fx-padding: 6 28 6 28;"
                );
                    tokoController.openToko(namaToko);

                } else {
                    statusBtn.setText("Close");
                statusBtn.setStyle(
                        "-fx-background-color: #ff0000;" +
                                "-fx-background-radius: 999;" +
                                "-fx-padding: 6 28 6 28;"
                );
                    tokoController.closeToko(namaToko);
                }
            });
        
            if (tokoController.isTokoOpen(namaToko)) {
                statusBtn.setText("Open");
                statusBtn.setStyle(
                        "-fx-background-color: #28a745;" +
                                "-fx-background-radius: 999;" +
                                "-fx-padding: 6 28 6 28;"
                );
            }
            else {
                statusBtn.setText("Close");
                statusBtn.setStyle(
                        "-fx-background-color: #ff0000;" +
                                "-fx-background-radius: 999;" +
                                "-fx-padding: 6 28 6 28;"
                );
            }

            statusBtn.setOnMouseEntered(e -> statusBtn.setOpacity(0.9));
            statusBtn.setOnMouseExited(e -> statusBtn.setOpacity(1.0));

            Region statusSpacer = new Region();
            HBox.setHgrow(statusSpacer, Priority.ALWAYS);

            addRow.getChildren().addAll(clickable, statusSpacer, statusBtn);
            contentBox.getChildren().add(addRow);
        }

        menuGrid = new FlowPane();
        menuGrid.setVgap(28);
        menuGrid.setHgap(28);
        menuGrid.setPadding(new Insets(10, 0, 10, 0));
        menuGrid.setPrefWrapLength(2000);
        menuGrid.setAlignment(Pos.TOP_CENTER);

        loadMenuFromDB();

        contentBox.getChildren().add(menuGrid);

        centerRoot.getChildren().add(contentBox);

        ScrollPane mainScroll = new ScrollPane(centerRoot);
        mainScroll.setFitToWidth(true);
        mainScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        mainScroll.setStyle("-fx-background-color: transparent;");

        mainRoot.setCenter(mainScroll);

        Scene scene = new Scene(root);
        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return scene;
    }

    private VBox buildProfileCard(String userType) {
        VBox card = new VBox(10);
        card.setPadding(new Insets(18, 24, 18, 24));
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 10, 0, 0, 3);"
        );
        card.setMaxWidth(520);

        HBox content = new HBox(18);
        content.setAlignment(Pos.CENTER_LEFT);

        StackPane photoBox = new StackPane();
        photoBox.setMinSize(130, 130);
        photoBox.setMaxSize(130, 130);

        Rectangle photoRect = new Rectangle(130, 130);
        photoRect.setArcWidth(26);
        photoRect.setArcHeight(26);
        photoRect.setFill(Color.web("#eeeeee"));

        boolean hasProfilePhoto = false;

        StackPane photoStack = new StackPane();
        photoStack.getChildren().add(photoRect);

        ImageView profileImageView;
        Toko toko1 = tokoController.getDataToko(currentNamaToko);
        if (toko1.getImagePath() != null && !toko1.getImagePath().isEmpty()) {
            Image img = new Image(toko1.getImagePath());
            profileImageView = new ImageView(img);
            applyCoverCenter(profileImageView, 130, 130);   
        } else {
            profileImageView = new ImageView();
            profileImageView.setFitWidth(130);
            profileImageView.setFitHeight(130);
        }


        Rectangle clip = new Rectangle(130, 130);
        clip.setArcWidth(26);
        clip.setArcHeight(26);
        profileImageView.setClip(clip);

        photoStack.getChildren().add(profileImageView);

        StackPane plusIcon = new StackPane();
        Circle plusCircle = new Circle(14);
        plusCircle.setFill(Color.web("#28a745"));

        Label plusLabel = new Label("+");
        plusLabel.setTextFill(Color.WHITE);
        plusLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        plusIcon.getChildren().addAll(plusCircle, plusLabel);
        plusIcon.setCursor(Cursor.HAND);

        photoStack.getChildren().add(plusIcon);

        plusIcon.setOnMouseClicked(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Pilih foto profil");
            fileChooser.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
            );
            File chosenFile = fileChooser.showOpenDialog(ownerStage);
            if (chosenFile != null) {
                try {
                    String relativeImagePath = copyImageToResources(
                            chosenFile.getAbsolutePath(),
                            currentUserName,
                            "Profile_Picture"
                    );

                    TokoController tokoController = new TokoController();
                    TokoDAO tokoDAO = new TokoDAO();
                    Toko toko = tokoDAO.searchTokoByName(currentNamaToko);
                    tokoController.editToko(currentNamaToko, toko.getDescription(), relativeImagePath);

                    Image img;
                    try {
                        img = new Image(
                                getClass().getResource(relativeImagePath).toExternalForm()
                        );
                    } catch (Exception ex) {
                        img = new Image(chosenFile.toURI().toString());
                    }

                    profileImageView.setImage(img);
                    applyCoverCenter(profileImageView, 130, 130);

                    plusIcon.setVisible(false);

                    photoStack.setOnMouseEntered(ev -> {
                        plusIcon.setVisible(true);
                        photoStack.setCursor(Cursor.HAND);
                    });

                    photoStack.setOnMouseExited(ev -> {
                        plusIcon.setVisible(false);
                        photoStack.setCursor(Cursor.DEFAULT);
                    });

                } catch (Exception ex) {
                    ex.printStackTrace();

                    Image fallbackImg = new Image(chosenFile.toURI().toString());
                    profileImageView.setImage(fallbackImg);
                    applyCoverCenter(profileImageView, 130, 130);

                    plusIcon.setVisible(false);
                    photoStack.setOnMouseEntered(ev -> {
                        plusIcon.setVisible(true);
                        photoStack.setCursor(Cursor.HAND);
                    });
                    photoStack.setOnMouseExited(ev -> {
                        plusIcon.setVisible(false);
                        photoStack.setCursor(Cursor.DEFAULT);
                    });
                }
            }
        });

        if (!hasProfilePhoto) {
            plusIcon.setVisible(true);
            photoStack.setOnMouseEntered(e -> photoStack.setCursor(Cursor.HAND));
            photoStack.setOnMouseExited(e -> photoStack.setCursor(Cursor.DEFAULT));
        } else {
            plusIcon.setVisible(false);

            photoStack.setOnMouseEntered(e -> {
                plusIcon.setVisible(true);
                photoStack.setCursor(Cursor.HAND);
            });

            photoStack.setOnMouseExited(e -> {
                plusIcon.setVisible(false);
                photoStack.setCursor(Cursor.DEFAULT);
            });
        }

        photoBox.getChildren().clear();
        photoBox.getChildren().add(photoStack);
        photoBox.setAlignment(Pos.CENTER);

        VBox infoBox = new VBox(6);
        infoBox.setAlignment(Pos.TOP_LEFT);

        Label namaLabel = new Label(currentNamaToko);
        namaLabel.setTextFill(Color.web("#222222"));
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));

        int views = 0;
        String deskripsi = "";
        int jumlahUlasan = 0;
        double ratingToko = 0;

        try {
            Toko toko = tokoController.getDataToko(currentNamaToko);
            UlasanController ulasanController = new UlasanController();
            if (toko != null) {
                views = toko.getViews();
                if (toko.getDescription() != null && !toko.getDescription().trim().isEmpty()) {
                    deskripsi = toko.getDescription();
                }
                jumlahUlasan = ulasanController.getListUlasan(currentNamaToko).size();
                ratingToko = toko.getReview();

            }
            if (userType == "Pelanggan") {
                tokoController.addViewToko(currentNamaToko);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        HBox ratingRow = new HBox(6);
        ratingRow.setAlignment(Pos.CENTER_LEFT);

        Label ratingLabel = new Label(ratingToko + "★");
        ratingLabel.setTextFill(Color.web("#FFC107"));
        ratingLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 14));

        Label ulasanLabel = new Label("(" + jumlahUlasan + " ulasan)");
        ulasanLabel.setTextFill(Color.web("#777777"));
        ulasanLabel.setFont(Font.font("Century Gothic", 12));

        Label viewLabel = new Label("· " + views + " view");
        viewLabel.setTextFill(Color.web("#777777"));
        viewLabel.setFont(Font.font("Century Gothic", 12));

        ratingRow.getChildren().addAll(ratingLabel, ulasanLabel, viewLabel);

        Label descLabel = new Label();
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(320);
        descLabel.setFont(Font.font("Century Gothic", 12));

        final boolean[] isPlaceholderDesc = new boolean[1];

        if (deskripsi == null || deskripsi.trim().isEmpty()) {
            descLabel.setText("Tambahkan deskripsi");
            descLabel.setTextFill(Color.web("#999999"));
            descLabel.setStyle("-fx-font-style: italic;");
            isPlaceholderDesc[0] = true;
        } else {
            descLabel.setText(deskripsi);
            descLabel.setTextFill(Color.web("#555555"));
            descLabel.setStyle("");
            isPlaceholderDesc[0] = false;
        }
        if (!isPelanggan) {
            descLabel.setCursor(Cursor.HAND);
            descLabel.setOnMouseClicked(e -> {
                if (!(descLabel.getParent() instanceof Pane)) {
                    return;
                }
                Pane parent = (Pane) descLabel.getParent();

                TextArea editArea = new TextArea();
                editArea.setWrapText(true);
                editArea.setMaxWidth(descLabel.getMaxWidth());
                editArea.setFont(descLabel.getFont());

                if (!isPlaceholderDesc[0]) {
                    editArea.setText(descLabel.getText());
                } else {
                    editArea.clear();
                }

                int idx = parent.getChildren().indexOf(descLabel);
                if (idx < 0) {
                    return;
                }
                parent.getChildren().set(idx, editArea);

                editArea.requestFocus();
                editArea.positionCaret(editArea.getText().length());

                editArea.setOnKeyPressed(keyEvent -> {
                    if (keyEvent.getCode() == KeyCode.ENTER && !keyEvent.isShiftDown()) {
                        keyEvent.consume();

                        String newText = editArea.getText().trim();
                        if (newText.isEmpty()) {
                            descLabel.setText("Tambahkan deskripsi");
                            descLabel.setTextFill(Color.web("#999999"));
                            descLabel.setStyle("-fx-font-style: italic;");
                            isPlaceholderDesc[0] = true;
                        } else {
                            descLabel.setText(newText);
                            descLabel.setTextFill(Color.web("#555555"));
                            descLabel.setStyle("");
                            isPlaceholderDesc[0] = false;

                        }
                        Toko toko = tokoController.getDataToko(currentNamaToko);
                        tokoController.editToko(currentNamaToko, newText, toko.getImagePath());
                        parent.getChildren().set(idx, descLabel);
                    }
                });
            });
        }

        infoBox.getChildren().addAll(namaLabel, ratingRow, descLabel);

        content.getChildren().addAll(photoBox, infoBox);
        card.getChildren().add(content);

        return card;
    }

    private VBox buildReviewPreview() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.TOP_LEFT);

        HBox row = new HBox(14);
        row.setAlignment(Pos.CENTER_LEFT);

        UlasanController ulasanController = new UlasanController();
        Ulasan ulasanTerbaik = ulasanController.getBestReview(currentNamaToko);
        Ulasan ulasanTerburuk = ulasanController.getWorstReview(currentNamaToko);

        if (ulasanTerbaik != null && ulasanTerburuk == null) {
            row.getChildren().addAll(
                    createMiniReviewCard(ulasanTerbaik.getNamaPelanggan(), (int) ulasanTerbaik.getRatingUlasan(),
                            ulasanTerbaik.getIsiUlasan())
            );
        } else if (ulasanTerbaik == null && ulasanTerburuk != null) {
            row.getChildren().addAll(
                    createMiniReviewCard(ulasanTerburuk.getNamaPelanggan(), (int) ulasanTerburuk.getRatingUlasan(),
                            ulasanTerburuk.getIsiUlasan())
            );
        } else if (ulasanTerbaik != null && ulasanTerburuk != null) {
            row.getChildren().addAll(
                    createMiniReviewCard(ulasanTerbaik.getNamaPelanggan(), (int) ulasanTerbaik.getRatingUlasan(),
                            ulasanTerbaik.getIsiUlasan()),
                    createMiniReviewCard(ulasanTerburuk.getNamaPelanggan(), (int) ulasanTerburuk.getRatingUlasan(),
                            ulasanTerburuk.getIsiUlasan())
            );
        }

        box.getChildren().add(row);
        return box;
    }

    private VBox createMiniReviewCard(String nama, int rating, String isi) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(12, 14, 12, 14));
        card.setPrefWidth(220);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 16;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 6, 0, 0, 2);"
        );

        Label namaLabel = new Label(nama);
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.SEMI_BOLD, 13));
        namaLabel.setTextFill(Color.web("#333333"));

        HBox starBox = new HBox(2);
        for (int i = 0; i < 5; i++) {
            Label star = new Label(i < rating ? "★" : "☆");
            star.setFont(Font.font("Century Gothic", 12));
            star.setTextFill(Color.web("#FFC107"));
            starBox.getChildren().add(star);
        }

        Label isiLabel = new Label(isi);
        isiLabel.setFont(Font.font("Century Gothic", 11));
        isiLabel.setTextFill(Color.web("#555555"));
        isiLabel.setWrapText(true);

        card.getChildren().addAll(namaLabel, starBox, isiLabel);
        return card;
    }

    private void loadMenuFromDB() {
        menuGrid.getChildren().clear();

        try {
            List<Bahan> list = tokoController.getAllBahanToko(currentNamaToko);
            if (list == null || list.isEmpty()) {
                Label empty = new Label("Belum ada menu terdaftar.");
                empty.setFont(Font.font("Century Gothic", 13));
                empty.setTextFill(Color.GRAY);
                menuGrid.getChildren().add(empty);
                return;
            }

            for (Bahan b : list) {
                menuGrid.getChildren().add(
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
            menuGrid.getChildren().add(error);
        }
    }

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

    private void showReviewsPopup(Stage owner, String namaToko, String userType) {
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.35);");
        overlay.setAlignment(Pos.CENTER);

        VBox popup = new VBox(15);
        popup.setPadding(new Insets(20));
        popup.setAlignment(Pos.TOP_CENTER);
        popup.setMaxHeight(600);
        popup.setMaxWidth(800);
        popup.setStyle(
                "-fx-background-color: #f5f5f5ff;" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 20, 0, 0, 4);"
        );

        Label title = new Label("Semua Ulasan");
        title.setTextFill(Color.web("#222222"));
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));

        Region headerSpacer = new Region();
        Label closeIcon = new Label("✕");
        closeIcon.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        closeIcon.setTextFill(Color.web("#777777"));
        closeIcon.setCursor(Cursor.HAND);
        closeIcon.setOnMouseEntered(e -> closeIcon.setTextFill(Color.web("#333333")));
        closeIcon.setOnMouseExited(e -> closeIcon.setTextFill(Color.web("#777777")));
        closeIcon.setOnMouseClicked(e ->
                ((StackPane) ownerStage.getScene().getRoot()).getChildren().remove(overlay)
        );

        HBox header = new HBox(title, headerSpacer, closeIcon);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setSpacing(8);
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        VBox reviewList = new VBox(14);
        reviewList.setFillWidth(true);

        UlasanController ulasanController = new UlasanController();
        List<Ulasan> listUlasan = ulasanController.getListUlasan(namaToko);
        BalasanUlasanDAO balasanUlasanDAO = new BalasanUlasanDAO();

        if (listUlasan.isEmpty()) {
            Label emptyLabel = new Label("Ulasan masih kosong");
            emptyLabel.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 14));
            emptyLabel.setTextFill(Color.web("#777777"));
            emptyLabel.setAlignment(Pos.CENTER);
            emptyLabel.setMaxWidth(Double.MAX_VALUE);
            reviewList.getChildren().add(emptyLabel);
        } else {
            for (Ulasan ulasan : listUlasan) {
                BalasanUlasan balasanUlasan =
                        balasanUlasanDAO.searchBalasanUlasanByIDUlasan(ulasan.getIdUlasan());
                if (balasanUlasan == null) {
                    reviewList.getChildren().add(
                            createReviewCard(
                                    ulasan.getNamaPelanggan(),
                                    (int) ulasan.getRatingUlasan(),
                                    ulasan.getIsiUlasan(),
                                    "",
                                    ulasan.getIdPesanan(),
                                    userType
                            )
                    );
                } else {
                    reviewList.getChildren().add(
                            createReviewCard(
                                    ulasan.getNamaPelanggan(),
                                    (int) ulasan.getRatingUlasan(),
                                    ulasan.getIsiUlasan(),
                                    balasanUlasan.getIsiBalasan(),
                                    ulasan.getIdPesanan(),
                                    userType
                            )
                    );
                }
            }
        }

        ScrollPane scroll = new ScrollPane(reviewList);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scroll.setStyle("-fx-background-color: transparent;");

        popup.getChildren().addAll(header, scroll);

        overlay.getChildren().add(popup);
        ((StackPane) ownerStage.getScene().getRoot()).getChildren().add(overlay);
    }

    private VBox createReviewCard(String nama, int rating, String isiUlasan, String balasanPenjualAwal, int idPesanan, String userType) {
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
        replyBtn.setOnAction(e -> showReplyPopup(replyText, replyBox, replyBtn, idPesanan));

        HBox bottomRow = new HBox();
        bottomRow.setAlignment(Pos.CENTER_RIGHT);
        bottomRow.getChildren().add(replyBtn);

        if (adaBalasanAwal || userType == "Pelanggan") {
            replyBtn.setVisible(false);
            replyBtn.setManaged(false);
        }

        card.getChildren().addAll(header, ulasanLabel, replyBox, bottomRow);
        return card;
    }

    private void showReplyPopup(Label replyText, VBox replyBox, Button replyBtn, int idPesanan) {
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

            UlasanController ulasanController = new UlasanController();
            ulasanController.createBalasanUlasanController(idPesanan, balasan, WaktuTanggalController.getCurrentDate());

            root.getChildren().remove(overlay);
        });

        buttonRow.getChildren().addAll(batalBtn, kirimBtn);

        popup.getChildren().addAll(title, textArea, buttonRow);
        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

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
        popup.setMaxHeight(500);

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

            int result;
            try {

                String relativeImagePath = copyImageToResources(
                        selectedImagePath[0],
                        currentUserName,
                        nama
                );

                result = tokoController.createBahanController(
                        currentNamaToko,
                        nama,
                        stok,
                        harga,
                        relativeImagePath,
                        deskripsi
                );
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menambah bahan");
                alert.setHeaderText(null);
                alert.setContentText("Terjadi kesalahan pada database.");
                alert.showAndWait();
                return;
            }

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

            loadMenuFromDB();
            root.getChildren().remove(overlay);
        });

        VBox.setMargin(kirimBtn, new Insets(10, 0, 0, 0));
        popup.getChildren().addAll(header, form, kirimBtn);

        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

    private String copyImageToResources(String absolutePath,
                                        String usernamePenjual,
                                        String namaBahan) throws IOException {

        if (absolutePath == null || absolutePath.isEmpty()) {
            return null;
        }

        String baseDir = System.getProperty("user.dir");

        Path targetDir = Paths.get(
                baseDir,
                "src",
                "main",
                "resources",
                "Penjual",
                "Penjual_" + usernamePenjual
        );

        Files.createDirectories(targetDir);

        String ext = "";
        int dotIdx = absolutePath.lastIndexOf('.');
        if (dotIdx >= 0 && dotIdx < absolutePath.length() - 1) {
            ext = absolutePath.substring(dotIdx);
        }

        String sanitizedNama = namaBahan == null ? "" : namaBahan.trim().toLowerCase();
        sanitizedNama = sanitizedNama.replaceAll("[^a-z0-9]+", "_");
        if (sanitizedNama.isEmpty()) {
            sanitizedNama = "bahan";
        }

        String fileName = "bahan_" + sanitizedNama + ext;

        Path targetPath = targetDir.resolve(fileName);

        Files.copy(Paths.get(absolutePath), targetPath, StandardCopyOption.REPLACE_EXISTING);

        return "/Penjual/Penjual_" + usernamePenjual + "/" + fileName;
    }

    private VBox createFoodCard(String namaMenu,
                                String harga,
                                String stok,
                                String deskripsi,
                                String imagePath,
                                boolean externalImage,
                                Bahan bahanRef) {

        VBox card = new VBox(12);
        card.setStyle(
                "-fx-background-color: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 8, 0, 0, 2);"
        );
        card.setPrefWidth(330);
        card.setPrefHeight(300);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(14, 14, 14, 14));

        double targetW = 300;
        double targetH = 240;

        Image img;
        try {
            if (externalImage) {
                img = new Image(imagePath);
            } else {
                ImageView tmp = loadFoodImage(imagePath);
                img = tmp.getImage();
            }
        } catch (Exception e) {
            img = new Image("/White.png");
        }

        ImageView imageView = new ImageView(img);

        double imgW = img.getWidth();
        double imgH = img.getHeight();
        if (imgW > 0 && imgH > 0) {
            double viewRatio = targetW / targetH;
            double imgRatio = imgW / imgH;

            double vw, vh, vx, vy;
            if (imgRatio > viewRatio) {
                vh = imgH;
                vw = vh * viewRatio;
                vx = (imgW - vw) / 2;
                vy = 0;
            } else {
                vw = imgW;
                vh = vw / viewRatio;
                vx = 0;
                vy = (imgH - vh) / 2;
            }
            imageView.setViewport(new Rectangle2D(vx, vy, vw, vh));
        }

        imageView.setFitWidth(targetW);
        imageView.setFitHeight(targetH);
        imageView.setPreserveRatio(true);
        imageView.setSmooth(true);

        StackPane imageWrapper = new StackPane(imageView);
        imageWrapper.setAlignment(Pos.CENTER);
        imageWrapper.setPrefSize(targetW, targetH);

        Rectangle clip = new Rectangle(targetW, targetH);
        clip.setArcWidth(20);
        clip.setArcHeight(20);
        imageWrapper.setClip(clip);

        VBox textBox = new VBox(5);
        textBox.setAlignment(Pos.TOP_LEFT);

        Label namaLabel = new Label(namaMenu);
        namaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 15));
        namaLabel.setTextFill(Color.web("#222222"));

        Label hargaLabel = new Label(harga);
        hargaLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        hargaLabel.setTextFill(Color.web("#1f7a3b"));

        Label stokLabel = new Label(stok);
        stokLabel.setFont(Font.font("Century Gothic", 12));
        stokLabel.setTextFill(Color.web("#777777"));

        textBox.getChildren().addAll(namaLabel, hargaLabel, stokLabel);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        card.getChildren().addAll(imageWrapper, textBox, spacer);

        int stokInt;
        if (bahanRef != null) {
            stokInt = bahanRef.getStok();
        } else {
            String digits = stok.replaceAll("[^0-9]", "");
            stokInt = digits.isEmpty() ? 0 : Integer.parseInt(digits);
        }

        if (stokInt <= 0) {
            card.setOpacity(0.45);
            namaLabel.setTextFill(Color.web("#999999"));
            hargaLabel.setTextFill(Color.web("#999999"));
            stokLabel.setTextFill(Color.web("#aaaaaa"));

            if (isPelanggan) {
                card.setCursor(Cursor.DEFAULT);
                card.setOnMouseClicked(e -> showOutOfStockPopup(ownerStage));
            } else {
                card.setCursor(Cursor.HAND);
                card.setOnMouseClicked(e ->
                        showEditMenuPopup(card, namaLabel, hargaLabel, stokLabel, deskripsi, bahanRef)
                );
            }
        } else {
            if (isPelanggan && bahanRef != null) {
                card.setCursor(Cursor.HAND);
                card.setOnMouseClicked(e -> {
                    FoodInspectionPage foodPage = new FoodInspectionPage();
                    ownerStage.setScene(
                            foodPage.getFoodInspectionScene(
                                    ownerStage,
                                    bahanRef,
                                    currentUserName,
                                    currentUserType
                            )
                    );
                });
            } else {
                card.setCursor(Cursor.HAND);
                card.setOnMouseClicked(e ->
                        showEditMenuPopup(card, namaLabel, hargaLabel, stokLabel, deskripsi, bahanRef)
                );
            }
        }

        return card;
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

    private void showEditMenuPopup(
            VBox card,
            Label namaLabel,
            Label hargaLabel,
            Label stokLabel,
            String deskripsiAwal,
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
        popup.setMaxHeight(500);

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
        descArea.setText(deskripsiAwal == null ? "" : deskripsiAwal);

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

        String namaBahanBackend = (bahanRef != null && bahanRef.getNamaBahan() != null && !bahanRef.getNamaBahan().isEmpty())
                ? bahanRef.getNamaBahan()
                : namaLabel.getText();

        deleteBtn.setOnAction(e -> {
            try {
                int result = tokoController.deleteBahanController(currentNamaToko, namaBahanBackend);
                if (result != 1) {
                    Alert alert = new Alert(Alert.AlertType.ERROR);
                    alert.initOwner(ownerStage);
                    alert.setTitle("Gagal menghapus");
                    alert.setHeaderText(null);
                    alert.setContentText("Bahan tidak ditemukan atau gagal dihapus.");
                    alert.showAndWait();
                    return;
                }
                loadMenuFromDB();
                root.getChildren().remove(overlay);
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menghapus");
                alert.setHeaderText(null);
                alert.setContentText("Terjadi kesalahan pada database.");
                alert.showAndWait();
            }
        });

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

            int result;
            try {
                result = tokoController.editBahanController(
                        currentNamaToko,
                        namaBahanBackend,
                        stokVal,
                        hargaVal,
                        imagePath,
                        deskripsiBaru
                );
            } catch (Exception ex) {
                ex.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.initOwner(ownerStage);
                alert.setTitle("Gagal menyimpan");
                alert.setHeaderText(null);
                alert.setContentText("Terjadi kesalahan pada database.");
                alert.showAndWait();
                return;
            }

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

            loadMenuFromDB();
            root.getChildren().remove(overlay);
        });

        popup.getChildren().addAll(header, form, buttonRow);
        overlay.getChildren().add(popup);
        root.getChildren().add(overlay);
    }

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
            image = new Image("https:");
        }

        return new ImageView(image);
    }

    private void applyCoverCenter(ImageView imageView, double targetW, double targetH) {
        Image img = imageView.getImage();
        if (img == null || img.getWidth() <= 0 || img.getHeight() <= 0) {
            imageView.setFitWidth(targetW);
            imageView.setFitHeight(targetH);
            return;
        }

        double imgW = img.getWidth();
        double imgH = img.getHeight();

        double viewRatio = targetW / targetH;
        double imgRatio = imgW / imgH;

        double vw, vh, vx, vy;
        if (imgRatio > viewRatio) {
            vh = imgH;
            vw = vh * viewRatio;
            vx = (imgW - vw) / 2;
            vy = 0;
        } else {
            vw = imgW;
            vh = vw / viewRatio;
            vx = 0;
            vy = (imgH - vh) / 2;
        }

        imageView.setViewport(new Rectangle2D(vx, vy, vw, vh));
        imageView.setFitWidth(targetW);
        imageView.setFitHeight(targetH);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);
    }


    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {
            Image userImg = new Image(HomePagePenjual.class.getResource("/User.jpg").toExternalForm());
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

    private void showProfileOverlay() {
        if (profileOverlay == null) {
            buildProfileOverlay();
        }
        profileDimLayer.setVisible(true);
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

        profileDimLayer = new Rectangle();
        profileDimLayer.setFill(Color.rgb(0, 0, 0, 0.45));
        profileDimLayer.widthProperty().bind(rootContainer.widthProperty());
        profileDimLayer.heightProperty().bind(rootContainer.heightProperty());
        profileDimLayer.setVisible(false);
        profileDimLayer.setOnMouseClicked(e -> hideProfileOverlay());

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

        int dummyTotalPesanan = listPesanan.size();
        int dummyTotalPenghasilan = 0;

        for (Pesanan pesanan : listPesanan) {
            dummyTotalPenghasilan += pesananController.getTotalHargaBahanFromIDPesanan(pesanan.getIdPesanan());
        }

        VBox pesananCard = createProfileStatCard(
                "Total Pesanan Diterima",
                String.valueOf(dummyTotalPesanan),
                "pesanan",
                "#2196f3"
        );

        VBox penghasilanCard = createProfileStatCard(
                "Total Penghasilan Didapat",
                "Rp " + dummyTotalPenghasilan,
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

    private String saveBahanImage(File sourceFile, int idPenjual, int idBahan) {
        if (sourceFile == null) {
            return null;
        }

        try {

            String baseDir = System.getProperty("user.dir");

            Path targetDir = Paths.get(baseDir, "Bahan", "Penjual" + idPenjual);

            Files.createDirectories(targetDir);

            String fileName = sourceFile.getName();
            String ext = "";
            int dotIdx = fileName.lastIndexOf('.');
            if (dotIdx >= 0) {
                ext = fileName.substring(dotIdx);
            }

            String targetFileName = "bahan" + idBahan + ext;
            Path targetPath = targetDir.resolve(targetFileName);

            Files.copy(sourceFile.toPath(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            String relativePath = "/Bahan/Penjual" + idPenjual + "/" + targetFileName;
            return relativePath;

        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }
}
