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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import com.mycompany.app.Back.DAO.Bahan;

public class FoodInspectionPage {

    private static final String FONT = "Century Gothic";

    public static Scene getFoodInspectionScene(Stage stage,
                                               Bahan bahan,
                                               Scene previousScene) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: white;");

        StackPane leftPane = new StackPane();
        leftPane.setMinWidth(900);
        leftPane.setPrefWidth(900);

        BackgroundImage bgImg = new BackgroundImage(
                new Image(
                        FoodInspectionPage.class
                                .getResource(bahan.getImagePath())
                                .toExternalForm(),
                        0, 0, true, true
                ),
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
            if (previousScene != null) stage.setScene(previousScene);
        });

        StackPane.setAlignment(backButton, Pos.TOP_LEFT);
        StackPane.setMargin(backButton, new Insets(15));
        leftPane.getChildren().add(backButton);

        BorderPane rightPane = new BorderPane();
        rightPane.setPadding(new Insets(40, 60, 40, 60));

        VBox topArea = new VBox(15);
        topArea.setAlignment(Pos.TOP_LEFT);

        Label titleLabel = new Label(bahan.getNamaBahan());
        titleLabel.setFont(Font.font(FONT, 44));
        titleLabel.setTextFill(Color.BLACK);

        Label restoLabel = new Label(bahan.getNamaPenjual());
        restoLabel.setFont(Font.font(FONT, 26));
        restoLabel.setTextFill(Color.GRAY);

        Label descLabel = new Label(
                "Description placeholder. Deskripsi ini bisa diganti nanti. " +
                        "Wrap text aktif sehingga panjang berapa pun tidak masalah..."
        );
        descLabel.setFont(Font.font(FONT, 17));
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(Double.MAX_VALUE);

        topArea.getChildren().addAll(titleLabel, restoLabel, descLabel);
        rightPane.setTop(topArea);

        VBox fixedMiddle = new VBox(20);
        fixedMiddle.setAlignment(Pos.TOP_LEFT);

        Label infoLabel = new Label(" ");
        fixedMiddle.getChildren().add(infoLabel);

        VBox centerBox = new VBox();
        centerBox.setAlignment(Pos.TOP_LEFT);

        Region spacerTop = new Region();
        spacerTop.setMaxHeight(300);
        VBox.setVgrow(spacerTop, Priority.ALWAYS);

        centerBox.getChildren().addAll(spacerTop, fixedMiddle);
        rightPane.setCenter(centerBox);

        VBox bottomBox = new VBox(20);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setFillWidth(true);

        HBox qtyBox = new HBox(15);
        qtyBox.setAlignment(Pos.CENTER);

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

        Label qtyLabel = new Label("1");
        qtyLabel.setFont(Font.font(FONT, 18));

        qtyBox.getChildren().addAll(minusBtn, qtyLabel, plusBtn);

        Label totalPriceLabel = new Label();
        totalPriceLabel.setFont(Font.font(FONT, 20));
        totalPriceLabel.setTextFill(Color.web("#555555"));

        StackPane qtyAndPriceRow = new StackPane();
        qtyAndPriceRow.getChildren().addAll(qtyBox, totalPriceLabel);

        StackPane.setAlignment(qtyBox, Pos.CENTER);
        StackPane.setAlignment(totalPriceLabel, Pos.CENTER_RIGHT);
        StackPane.setMargin(totalPriceLabel, new Insets(0, 40, 0, 0));

        Runnable updateTotal = () -> {
            int v = Integer.parseInt(qtyLabel.getText());
            int total = v * bahan.getHarga();
            totalPriceLabel.setText("Rp " + total);
        };

        updateTotal.run();

        minusBtn.setOnAction(e -> {
            int v = Integer.parseInt(qtyLabel.getText());
            if (v > 1) {
                qtyLabel.setText(String.valueOf(v - 1));
                updateTotal.run();
            }
        });

        plusBtn.setOnAction(e -> {
            int v = Integer.parseInt(qtyLabel.getText());
            qtyLabel.setText(String.valueOf(v + 1));
            updateTotal.run();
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

        bottomBox.getChildren().addAll(qtyAndPriceRow, orderButton);
        rightPane.setBottom(bottomBox);

        HBox mainContent = new HBox(leftPane, rightPane);
        HBox.setHgrow(leftPane, Priority.NEVER);
        HBox.setHgrow(rightPane, Priority.ALWAYS);

        root.setCenter(mainContent);

        return new Scene(root, 1200, 700);
    }
}
