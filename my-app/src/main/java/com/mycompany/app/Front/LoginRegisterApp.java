package com.mycompany.app.Front;

import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.Cursor;
import javafx.scene.layout.Pane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;

import com.mycompany.app.App;
import com.mycompany.app.Back.Logic.LoginController;
import com.mycompany.app.Back.Logic.RegisterController;
import com.mycompany.app.Back.Logic.TimerController;

public class LoginRegisterApp {

    private Stage stage;
    private Label loginTitle;
    private Label registerTitle;
    private VBox formBox;

    private StackPane root;
    private Point2D selectedLocation;

    private static final String TITLE_ACTIVE  = "-fx-font-size: 32; -fx-font-weight: bold;";
    private static final String TITLE_INACTIVE = "-fx-font-size: 32;";

    private enum MapRole { PELANGGAN, PENJUAL }

    private LoginController loginService;
    private RegisterController registerService;

    public Scene getLoginScene(Stage stage) {
        this.stage = stage;
        this.registerService = new RegisterController();
        this.loginService = new LoginController();

        root = new StackPane();
        String imageUrl = getClass().getResource("/MainBackground.jpg").toExternalForm();
        root.setStyle(
                "-fx-background-image: url('" + imageUrl + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;" +
                "-fx-font-family: 'Century Gothic';"
        );

        VBox card = new VBox(45);
        card.setPadding(new Insets(40, 70, 40, 70));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.25), 15, 0, 0, 4);"
        );
        card.setMaxWidth(520);
        card.setMaxHeight(400);
        card.setTranslateX(300);

        loginTitle = new Label("Login");
        registerTitle = new Label("Register");

        loginTitle.setStyle(TITLE_ACTIVE);
        registerTitle.setStyle(TITLE_INACTIVE);

        loginTitle.setStyle(loginTitle.getStyle() + "-fx-cursor: hand;");
        registerTitle.setStyle(registerTitle.getStyle() + "-fx-cursor: hand;");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(150);
        header.getChildren().addAll(loginTitle, registerTitle);

        formBox = new VBox(40);
        formBox.setAlignment(Pos.TOP_LEFT);

        loginTitle.setOnMouseClicked(e -> showLoginForm());
        registerTitle.setOnMouseClicked(e -> showRegisterForm());

        showLoginForm();

        card.getChildren().addAll(header, formBox);

        root.getChildren().add(card);
        StackPane.setAlignment(card, Pos.CENTER);

        root.prefWidthProperty().bind(stage.widthProperty());
        root.prefHeightProperty().bind(stage.heightProperty());

        return new Scene(root);
    }

private void switchToHome(Stage stage, String userType, String username) {
    if ("Penjual".equalsIgnoreCase(userType)) {
        HomePagePenjual homePenjual = new HomePagePenjual();
        stage.setScene(
                homePenjual.getHomePenjual(
                        stage,
                        userType,   
                        username,   
                        username,  
                        0.0        
                )
        );
    } else {
        HomePage home = new HomePage();
        stage.setScene(home.getHomeScene(stage, userType, username));
    }
}


    private void showLoginForm() {
        loginTitle.setStyle(TITLE_ACTIVE + "-fx-cursor: hand;");
        registerTitle.setStyle(TITLE_INACTIVE + "-fx-cursor: hand;");

        VBox usernameBox = createUnderlineField("Nama Pengguna");
        VBox passwordBox = createUnderlineField("Password");

        TextField usernameField = (TextField) usernameBox.getChildren().get(1);
        TextField passwordField = (TextField) passwordBox.getChildren().get(1);

        HBox forgotRow = new HBox();
        forgotRow.setAlignment(Pos.CENTER_RIGHT);
        Label forgotLabel = new Label("Lupa password?");
        forgotLabel.setStyle("-fx-font-size: 16;");
        forgotRow.getChildren().add(forgotLabel);

        Button loginButton = new Button("Login");
        loginButton.setPrefWidth(170);
        loginButton.setPrefHeight(40);

        String normalStyle =
                "-fx-background-color: #00a9ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        String hoverStyle =
                "-fx-background-color: #00a2d3ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        loginButton.setStyle(normalStyle);
        loginButton.setOnMouseEntered(e -> loginButton.setStyle(hoverStyle));
        loginButton.setOnMouseExited(e -> loginButton.setStyle(normalStyle));

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username == null || username.trim().isEmpty()) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Nama pengguna tidak boleh kosong.",
                        false,
                        null
                );
                return;
            }

            if (password == null || password.trim().isEmpty()) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Password tidak boleh kosong.",
                        false,
                        null
                );
                return;
            }

            int resultCode = loginService.loginPengguna(username, password);
            String userType;
            if (resultCode == 1) {
                if (loginService.getTipePengguna() == 1) {
                        userType = "Pelanggan";
                }
                else {
                        userType = "Penjual";
                }

                switchToHome(stage, userType, username);
            } else if (resultCode == 2) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Nama pengguna tidak ditemukan.",
                        false,
                        null
                );
            } else if (resultCode == 3) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Nama pengguna tidak boleh kosong.",
                        false,
                        null
                );
            } else if (resultCode == 4) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Password tidak boleh kosong.",
                        false,
                        null
                );
            } else if (resultCode == 5) {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Password salah.",
                        false,
                        null
                );
            } else {
                showRegisterResultPopup(
                        "Login Gagal",
                        "Terjadi kesalahan tidak dikenal.",
                        false,
                        null
                );
            }
        });

        VBox buttonBox = new VBox(loginButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        formBox.getChildren().setAll(
                usernameBox,
                passwordBox,
                forgotRow,
                buttonBox
        );
    }

    private void showRegisterForm() {
        loginTitle.setStyle(TITLE_INACTIVE + "-fx-cursor: hand;");
        registerTitle.setStyle(TITLE_ACTIVE + "-fx-cursor: hand;");

        Label registerAsLabel = new Label("Register sebagai");
        registerAsLabel.setStyle("-fx-font-size: 17;");

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Pelanggan", "Penjual");
        roleCombo.setValue("Pelanggan");
        roleCombo.setPrefWidth(180);

        String normalComboStyle =
                "-fx-background-color: #00c853;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;" +
                "-fx-mark-color: white;";

        String hoverComboStyle =
                "-fx-background-color: #00b14aff;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;" +
                "-fx-mark-color: white;";

        roleCombo.setStyle(normalComboStyle);
        roleCombo.setCursor(Cursor.HAND);
        roleCombo.setOnMouseEntered(e -> roleCombo.setStyle(hoverComboStyle));
        roleCombo.setOnMouseExited(e -> roleCombo.setStyle(normalComboStyle));

        roleCombo.setButtonCell(new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item);
                setTextFill(Color.WHITE);
            }
        });

        VBox registerAsBox = new VBox(8, registerAsLabel, roleCombo);
        registerAsBox.setAlignment(Pos.TOP_LEFT);

        VBox usernameBox = createUnderlineField("Nama Pengguna");
        Label usernameLabel = (Label) usernameBox.getChildren().get(0);
        TextField usernameField = (TextField) usernameBox.getChildren().get(1);

        roleCombo.valueProperty().addListener((obs, oldVal, newVal) -> {
            if ("Pelanggan".equals(newVal)) {
                usernameLabel.setText("Nama Pengguna");
            } else {
                usernameLabel.setText("Nama Toko");
            }
        });

        Label alamatLabel = new Label("Alamat");
        alamatLabel.setStyle("-fx-font-size: 17;");

        Button alamatDropdown = new Button("Pilih alamat");
        alamatDropdown.setPrefWidth(140);
        alamatDropdown.setMinHeight(40);
        alamatDropdown.setAlignment(Pos.CENTER);

        String alamatNormalStyle =
                "-fx-background-color: #f14b18ff;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;";

        String alamatHoverStyle =
                "-fx-background-color: #e44818ff;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 3 12 3 12;" +
                "-fx-font-size: 17;" +
                "-fx-text-fill: white;";

        alamatDropdown.setStyle(alamatNormalStyle);
        alamatDropdown.setCursor(Cursor.HAND);
        alamatDropdown.setOnMouseEntered(e -> alamatDropdown.setStyle(alamatHoverStyle));
        alamatDropdown.setOnMouseExited(e -> alamatDropdown.setStyle(alamatNormalStyle));

        alamatDropdown.setOnAction(e -> {
            MapRole role;
            if ("Pelanggan".equals(roleCombo.getValue())) {
                role = MapRole.PELANGGAN;
            } else {
                role = MapRole.PENJUAL;
            }
            showMapPopup(role, alamatDropdown);
        });

        VBox alamatBox = new VBox(8, alamatLabel, alamatDropdown);
        alamatBox.setAlignment(Pos.TOP_LEFT);

        VBox passwordBox = createUnderlineField("Password");
        TextField passwordField = (TextField) passwordBox.getChildren().get(1);

        HBox forgotRow = new HBox();
        forgotRow.setAlignment(Pos.CENTER_RIGHT);
        Label forgotLabel = new Label("Lupa password?");
        forgotLabel.setStyle("-fx-font-size: 16;");
        forgotRow.getChildren().add(forgotLabel);

        Button registerButton = new Button("Register");
        registerButton.setPrefWidth(170);
        registerButton.setPrefHeight(40);

        String normalStyle =
                "-fx-background-color: #00a9ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        String hoverStyle =
                "-fx-background-color: #00a2d3ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 21;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;";

        registerButton.setStyle(normalStyle);
        registerButton.setOnMouseEntered(e -> registerButton.setStyle(hoverStyle));
        registerButton.setOnMouseExited(e -> registerButton.setStyle(normalStyle));

        registerButton.setOnAction(e -> {
            String role     = roleCombo.getValue();
            String username = usernameField.getText();
            String password = passwordField.getText();

            int resultCode;
            if ("Pelanggan".equals(role)) {
                resultCode = registerService.registerPelanggan(
                        username,
                        password,
                        selectedLocation,
                        0
                        
                );
            } else {
                resultCode = registerService.registerPenjual(
                        username,
                        password,
                        0,
                        selectedLocation,
                        0
                );
            }

            if (resultCode == 1) {
                switchToHome(stage, role, username);

            } else if (resultCode == 2) {
                showRegisterResultPopup(
                        "Registrasi Gagal",
                        "Nama pengguna sudah digunakan. Silakan pilih nama lain.",
                        false,
                        null
                );
            } else if (resultCode == 3) {
                showRegisterResultPopup(
                        "Registrasi Gagal",
                        "Nama pengguna tidak boleh kosong.",
                        false,
                        null
                );
            } else if (resultCode == 4) {
                showRegisterResultPopup(
                        "Registrasi Gagal",
                        "Password tidak boleh kosong.",
                        false,
                        null
                );
            } else if (resultCode == 5) {
                showRegisterResultPopup(
                        "Registrasi Gagal",
                        "Alamat harus diisi.",
                        false,
                        null
                );
            } else {
                showRegisterResultPopup(
                        "Regitrasi Gagal",
                        "Kesalahan tidak diketahui",
                        false,
                        null
                );
            }
        });

        VBox buttonBox = new VBox(registerButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 0, 0));

        formBox.getChildren().setAll(
                registerAsBox,
                usernameBox,
                alamatBox,
                passwordBox,
                forgotRow,
                buttonBox
        );
    }

    private void showMapPopup(MapRole role, Button alamatDropdown) {
        Rectangle dim = new Rectangle();
        dim.widthProperty().bind(root.widthProperty());
        dim.heightProperty().bind(root.heightProperty());
        dim.setFill(Color.rgb(0, 0, 0, 0.45));

        ImageView mapView = new ImageView(
                new Image(getClass().getResource("/Map.png").toExternalForm())
        );
        mapView.setPreserveRatio(true);
        mapView.setFitWidth(560);

        Pane pinLayer = new Pane();
        pinLayer.setPickOnBounds(false);

        StackPane mapContainer = new StackPane(mapView, pinLayer);
        mapContainer.setPrefSize(560, 460);
        mapContainer.setMaxSize(560, 460);

        final Point2D[] pickedPoint = new Point2D[1];

        mapContainer.setOnMouseClicked(e -> {
            double x = e.getX();
            double y = e.getY();

            double relX = x / mapContainer.getWidth();
            double relY = y / mapContainer.getHeight();

            pinLayer.getChildren().clear();

            String pinPath = (role == MapRole.PELANGGAN)
                    ? "/pinPelanggan.png"
                    : "/pinPenjual.png";

            ImageView pin = new ImageView(
                    new Image(getClass().getResource(pinPath).toExternalForm())
            );
            pin.setFitWidth(40);
            pin.setPreserveRatio(true);

            pin.setLayoutX(x - pin.getFitWidth() / 2);
            pin.setLayoutY(y - pin.getFitWidth());

            pinLayer.getChildren().add(pin);
            pickedPoint[0] = new Point2D(relX, relY);
        });

        Button closeBtn = new Button("X");
        closeBtn.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #555;" +
                "-fx-font-size: 18;" +
                "-fx-font-weight: bold;"
        );
        closeBtn.setCursor(Cursor.HAND);
        HBox header = new HBox(closeBtn);
        header.setAlignment(Pos.TOP_RIGHT);

        Label instructionLabel = new Label("Pilih alamat pada peta");
        instructionLabel.setStyle(
                "-fx-font-size: 18;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #555555;"
        );
        instructionLabel.setAlignment(Pos.CENTER);
        instructionLabel.setMaxWidth(Double.MAX_VALUE);

        Button tambahAlamatBtn = new Button("Tambah alamat");
        tambahAlamatBtn.setStyle(
                "-fx-background-color: #00c853;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 17;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 8 20 8 20;"
        );
        tambahAlamatBtn.setCursor(Cursor.HAND);
        VBox footer = new VBox(tambahAlamatBtn);
        footer.setAlignment(Pos.CENTER);
        footer.setPadding(new Insets(10, 0, 0, 0));

        VBox popupCard = new VBox(10, header, instructionLabel, mapContainer, footer);
        popupCard.setAlignment(Pos.TOP_CENTER);
        popupCard.setPadding(new Insets(15));
        popupCard.setPrefSize(600, 600);
        popupCard.setMaxSize(600, 600);
        popupCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 20;" +
                "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.4), 15, 0, 0, 6);"
        );

        StackPane overlay = new StackPane(dim, popupCard);
        StackPane.setAlignment(popupCard, Pos.CENTER);

        Runnable close = () -> root.getChildren().remove(overlay);

        closeBtn.setOnAction(e -> close.run());

        tambahAlamatBtn.setOnAction(e -> {
            if (pickedPoint[0] != null) {
                selectedLocation = pickedPoint[0];
                alamatDropdown.setText("Lokasi dipilih");
                String alamatNormalStyle =
                        "-fx-background-color: #11c252ff;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 3 12 3 12;" +
                        "-fx-font-size: 17;" +
                        "-fx-text-fill: white;";

                String alamatHoverStyle =
                        "-fx-background-color: #13b24dff;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 3 12 3 12;" +
                        "-fx-font-size: 17;" +
                        "-fx-text-fill: white;";

                alamatDropdown.setStyle(alamatNormalStyle);
                alamatDropdown.setCursor(Cursor.HAND);
                alamatDropdown.setOnMouseEntered(ev -> alamatDropdown.setStyle(alamatHoverStyle));
                alamatDropdown.setOnMouseExited(ev -> alamatDropdown.setStyle(alamatNormalStyle));
            }
            close.run();
        });

        root.getChildren().add(overlay);
    }

    private void showRegisterResultPopup(String title,
                                         String message,
                                         boolean success,
                                         Runnable onOk) {

        Rectangle dim = new Rectangle();
        dim.widthProperty().bind(root.widthProperty());
        dim.heightProperty().bind(root.heightProperty());
        dim.setFill(Color.rgb(0, 0, 0, 0.45));

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-font-size: 20;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + (success ? "#00c853;" : "#e53935;")
        );

        Label messageLabel = new Label(message);
        messageLabel.setWrapText(true);
        messageLabel.setStyle(
                "-fx-font-size: 16;" +
                "-fx-text-fill: #555555;"
        );

        Button okButton = new Button("OK");
        okButton.setStyle(
                "-fx-background-color: #00a9ff;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 16;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 20;" +
                "-fx-padding: 6 20 6 20;"
        );
        okButton.setCursor(Cursor.HAND);

        VBox content = new VBox(10, titleLabel, messageLabel, okButton);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(20));

        VBox popupCard = new VBox(content);
        popupCard.setAlignment(Pos.CENTER);     
        popupCard.setPadding(new Insets(10));
        popupCard.setMaxWidth(550);
        popupCard.setMaxHeight(150);
        popupCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 18;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.35), 15, 0, 0, 4);"
        );

        StackPane overlay = new StackPane(dim, popupCard);
        StackPane.setAlignment(popupCard, Pos.CENTER);

        Runnable close = () -> root.getChildren().remove(overlay);

        okButton.setOnAction(e -> {
            close.run();
            if (onOk != null) {
                onOk.run();
            }
        });

        root.getChildren().add(overlay);
    }

    private VBox createUnderlineField(String labelText) {
        Label label = new Label(labelText);
        label.setStyle("-fx-font-size: 17;");

        TextField field = new TextField();
        field.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent transparent #555555 transparent;" +
                "-fx-border-width: 0 0 1 0;" +
                "-fx-padding: 5 0 5 0;" +
                "-fx-font-size: 17;"
        );

        return new VBox(5, label, field);
    }
}
