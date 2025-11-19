package com.mycompany.app.Front;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class FoodReview extends Application {

    private boolean showingImage = true;

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #333333;");

        HBox main = new HBox();
        main.setPadding(new Insets(20, 20, 10, 20));
        main.setSpacing(0);
        main.setStyle("-fx-background-color: white;");

        // gambar makanan dan arrow
        StackPane leftStack = new StackPane();
        leftStack.setStyle("-fx-background-color: transparent;");
        HBox.setHgrow(leftStack, Priority.ALWAYS);

        // gambar makanan
        StackPane imagePane = new StackPane();
        imagePane.setStyle("-fx-background-color: #dddddd;");
        imagePane.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        Label imgText = new Label("IMAGE PLACEHOLDER");
        imgText.setFont(Font.font("Century Gothic", FontWeight.BOLD, 24));
        imagePane.getChildren().add(imgText);

        VBox reviewsList = buildReviewsList();

        ScrollPane reviewsScroll = new ScrollPane(reviewsList);
        reviewsScroll.setFitToWidth(true);
        reviewsScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        reviewsScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        reviewsScroll.setStyle("-fx-background: #f5f5f5; -fx-background-color: #f5f5f5;");

        reviewsScroll.prefHeightProperty().bind(leftStack.heightProperty());
        reviewsScroll.viewportBoundsProperty().addListener((obs, oldB, newB) -> {
            reviewsList.setMinHeight(newB.getHeight());
        });

        HBox inputRow = buildReviewInputBar(reviewsList);  

        BorderPane reviewsRoot = new BorderPane();
        reviewsRoot.setCenter(reviewsScroll);
        reviewsRoot.setBottom(inputRow);
        reviewsRoot.setStyle("-fx-background-color: #f5f5f5;");
        BorderPane.setMargin(inputRow, new Insets(10, 110, 20, 20));
        reviewsRoot.setVisible(false); 

        // arrow 
        Button arrowBtn = new Button("▶");
        arrowBtn.setPrefSize(40, 40);
        arrowBtn.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: #cccccc;" +
                "-fx-background-radius: 20;" +
                "-fx-border-radius: 20;" +
                "-fx-font-size: 18;"
        );
        arrowBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        StackPane.setAlignment(arrowBtn, Pos.CENTER_RIGHT);
        StackPane.setMargin(arrowBtn, new Insets(0, 20, 0, 0));

        leftStack.getChildren().addAll(imagePane, reviewsRoot, arrowBtn);

        // toggle image dan ulasan
        arrowBtn.setOnAction(e -> {
            showingImage = !showingImage;
            imagePane.setVisible(showingImage);
            reviewsRoot.setVisible(!showingImage);
            arrowBtn.setText(showingImage ? "▶" : "◀");
        });

        // detail makanan dan pesaan
        BorderPane rightPane = new BorderPane();
        rightPane.setPadding(new Insets(30, 40, 30, 40));
        rightPane.setPrefWidth(450);

        VBox detailCenter = new VBox(15);

        Label title = new Label("Title");
        title.setFont(Font.font("Century Gothic", FontWeight.BOLD, 42));

        Label restoName = new Label("Restaurant name");
        restoName.setFont(Font.font("Century Gothic", 24));

        HBox ratingRow = new HBox(8);
        Label stars = new Label("★★★★★");
        stars.setFont(Font.font("Century Gothic", 20));
        stars.setStyle("-fx-text-fill: #ff9800;");
        Label ratingText = new Label("(4.8 from 24 reviews)");
        ratingText.setFont(Font.font("Century Gothic", 18));
        ratingText.setStyle("-fx-text-fill: #888888;");
        ratingRow.getChildren().addAll(stars, ratingText);

        Label desc = new Label(
                "DescriptionDescriptionDescriptionDescriptionDescription\n"
                        + "DescriptionDescriptionDescriptionDescriptionDescription\n"
                        + "DescriptionDescriptionDescriptionDescriptionDescription");
        desc.setFont(Font.font("Century Gothic", 18));
        desc.setWrapText(true);

        // metode Pembayaran
        VBox paymentBox = new VBox(10);
        Label payTitle = new Label("Metode Pembayaran");
        payTitle.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));
        ToggleGroup payGroup = new ToggleGroup();
        RadioButton rbEmoney = new RadioButton("E-Money");
        rbEmoney.setFont(Font.font("Century Gothic", 16));
        RadioButton rbCash = new RadioButton("Tunai");
        rbCash.setFont(Font.font("Century Gothic", 16));
        rbEmoney.setToggleGroup(payGroup);
        rbCash.setToggleGroup(payGroup);
        paymentBox.getChildren().addAll(payTitle, rbEmoney, rbCash);

        // metode Pengantaran
        VBox deliveryBox = new VBox(10);
        Label delTitle = new Label("Metode Pengantaran");
        delTitle.setFont(Font.font("Century Gothic", FontWeight.BOLD, 20));
        ToggleGroup delGroup = new ToggleGroup();
        RadioButton rb1 = new RadioButton("placeholder 1");
        rb1.setFont(Font.font("Century Gothic", 16));
        RadioButton rb2 = new RadioButton("placeholder 2");
        rb2.setFont(Font.font("Century Gothic", 16));
        rb1.setToggleGroup(delGroup);
        rb2.setToggleGroup(delGroup);
        deliveryBox.getChildren().addAll(delTitle, rb1, rb2);

        detailCenter.getChildren().addAll(
                title, restoName, ratingRow, desc, paymentBox, deliveryBox
        );

        // qty dan tombol pesan
        VBox bottomBox = new VBox(10);
        bottomBox.setAlignment(Pos.CENTER);

        HBox qtyBox = new HBox(10);
        qtyBox.setAlignment(Pos.CENTER);

        int[] qty = {1};

        Button minusBtn = new Button("−");
        minusBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        minusBtn.setPrefSize(30, 30);
        minusBtn.setStyle(
                "-fx-background-color: #9ee3a4ff;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 18;"
        );

        Button plusBtn = new Button("+");
        plusBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        plusBtn.setPrefSize(30, 30);
        plusBtn.setStyle(
                "-fx-background-color: #37c762ff;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 18;"
        );

        Label qtyLabel = new Label(String.valueOf(qty[0]));
        qtyLabel.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));

        qtyBox.getChildren().addAll(minusBtn, qtyLabel, plusBtn);

        plusBtn.setOnAction(e -> {
            qty[0]++;
            qtyLabel.setText(String.valueOf(qty[0]));
        });
        minusBtn.setOnAction(e -> {
            if (qty[0] > 0) {
                qty[0]--;
                qtyLabel.setText(String.valueOf(qty[0]));
            }
        });

        Button orderBtn = new Button("Pesan sekarang");
        orderBtn.setMaxWidth(Double.MAX_VALUE);
        orderBtn.setPrefHeight(48);
        orderBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 16));
        orderBtn.setStyle(
                "-fx-background-color: #ff5722;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 0;"
        );

        bottomBox.getChildren().addAll(qtyBox, orderBtn);

        rightPane.setCenter(detailCenter);
        rightPane.setBottom(bottomBox);

        main.getChildren().addAll(leftStack, rightPane);
        root.setCenter(main);

        Scene scene = new Scene(root, 1200, 700);
        scene.getRoot().setStyle("-fx-font-family: 'Century Gothic';");

        stage.setTitle("Detail Food Responsive");
        stage.setScene(scene);
        stage.show();

        leftStack.prefWidthProperty().bind(main.widthProperty().multiply(0.50));
        rightPane.prefWidthProperty().bind(main.widthProperty().multiply(0.50));
    }

    // scrollable list ulasan
    private VBox buildReviewsList() {
        VBox container = new VBox(15);
        container.setPadding(new Insets(20, 110, 0, 20)); 
        container.setStyle("-fx-background-color: #f5f5f5;");
        container.setFillWidth(true);

        Label header = new Label("Customer Reviews");
        header.setFont(Font.font("Century Gothic", FontWeight.BOLD, 18));
        container.getChildren().add(header);

        container.getChildren().add(createReviewThread(
                "Customer Name",
                "Date placeholder",
                "Customer review text placeholder. The actual review will appear here."
        ));
        container.getChildren().add(createReviewThread(
                "Customer Name 2",
                "Date placeholder",
                "Another customer review placeholder text."
        ));

        return container;
    }

    // input ulasan
    private HBox buildReviewInputBar(VBox reviewsList) {
        HBox inputRow = new HBox(10);
        inputRow.setAlignment(Pos.CENTER_LEFT);

        TextArea inputArea = new TextArea();
        inputArea.setPromptText("Tulis ulasan Anda di sini...");
        inputArea.setWrapText(true);
        inputArea.setPrefRowCount(2);
        inputArea.setFont(Font.font("Century Gothic", 12));
        HBox.setHgrow(inputArea, Priority.ALWAYS);

        Button sendBtn = new Button("➤");
        sendBtn.setFont(Font.font("Century Gothic", FontWeight.BOLD, 14));
        sendBtn.setPrefSize(38, 38);
        sendBtn.setStyle(
                "-fx-background-color: #09a665ff;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 19;"
        );

        inputRow.getChildren().addAll(inputArea, sendBtn);

        sendBtn.setOnAction(e -> {
            String text = inputArea.getText().trim();
            if (!text.isEmpty()) {
                VBox newReview = createReviewCard(
                        "New Customer",
                        "New date placeholder",
                        text
                );
                reviewsList.getChildren().add(newReview);
                inputArea.clear();
            }
        });

        return inputRow;
    }

    private VBox createReviewThread(String customerName, String date, String reviewText) {
        VBox thread = new VBox(8);

        VBox customerCard = createReviewCard(customerName, date, reviewText);
        thread.getChildren().add(customerCard);

        HBox replyRow = new HBox(10);
        Region spacer = new Region();
        spacer.setPrefWidth(40);

        VBox sellerCard = createReplyCard(
                "Seller name",
                "Reply date placeholder",
                "Seller reply placeholder. The seller response will be displayed here."
        );

        replyRow.getChildren().addAll(spacer, sellerCard);
        thread.getChildren().add(replyRow);

        return thread;
    }

    private VBox createReviewCard(String name, String date, String text) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(10));
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 8, 0, 0, 2);"
        );

        Label nameLbl = new Label(name);
        nameLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 13));

        Label dateLbl = new Label(date);
        dateLbl.setFont(Font.font("Century Gothic", 11));
        dateLbl.setStyle("-fx-text-fill: #777777;");

        Label stars = new Label("★★★★★");
        stars.setFont(Font.font("Century Gothic", 20));
        stars.setStyle("-fx-text-fill: #ff9800;");

        Label body = new Label(text);
        body.setFont(Font.font("Century Gothic", 12));
        body.setWrapText(true);

        card.getChildren().addAll(nameLbl, dateLbl, stars, body);
        return card;
    }

    //ulasan
    private VBox createReplyCard(String name, String date, String text) {
        VBox card = new VBox(6);
        card.setPadding(new Insets(10));
        card.setStyle(
                "-fx-background-color: #fff8e1;" +
                "-fx-background-radius: 10;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.10), 6, 0, 0, 1);"
        );

        Label nameLbl = new Label(name);
        nameLbl.setFont(Font.font("Century Gothic", FontWeight.BOLD, 13));

        Label dateLbl = new Label(date);
        dateLbl.setFont(Font.font("Century Gothic", 11));
        dateLbl.setStyle("-fx-text-fill: #777777;");

        Label body = new Label(text);
        body.setFont(Font.font("Century Gothic", 12));
        body.setWrapText(true);

        card.getChildren().addAll(nameLbl, dateLbl, body);
        return card;
    }
}
