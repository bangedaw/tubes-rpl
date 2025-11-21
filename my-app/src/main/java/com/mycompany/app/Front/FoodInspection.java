// package com.mycompany.app.Front;

// import javafx.geometry.Insets;
// import javafx.geometry.Pos;
// import javafx.scene.Scene;
// import javafx.scene.control.Button;
// import javafx.scene.control.Label;
// import javafx.scene.control.RadioButton;
// import javafx.scene.control.ToggleGroup;
// import javafx.scene.image.Image;
// import javafx.scene.image.ImageView;
// import javafx.scene.layout.BorderPane;
// import javafx.scene.layout.HBox;
// import javafx.scene.layout.Priority;
// import javafx.scene.layout.StackPane;
// import javafx.scene.layout.VBox;
// import javafx.scene.paint.Color;
// import javafx.scene.text.Font;
// import javafx.stage.Stage;

// // sesuaikan package Bahan dengan punyamu
// import com.mycompany.app.Back.DAO.Bahan;

// public class FoodInspectionPage {

//     /**
//      * Membuat Scene detail makanan seperti desain mockup.
//      *
//      * @param stage         stage utama (buat switch scene dan tombol back)
//      * @param bahan         objek Bahan yang mau ditampilkan
//      * @param previousScene scene sebelum masuk halaman ini (buat back)
//      */
//     public static Scene getFoodInspectionScene(Stage stage,
//                                                Bahan bahan,
//                                                Scene previousScene) {

//         BorderPane root = new BorderPane();
//         root.setStyle("-fx-background-color: white;");

//         // =============== LEFT: IMAGE + BACK BUTTON ===============
//         StackPane leftPane = new StackPane();
//         leftPane.setStyle("-fx-background-color: #f0f0f0;");

//         ImageView imageView = new ImageView();
//         try {
//             // diasumsikan imagePath adalah path file lokal
//             Image img = new Image("file:" + bahan.getImagePath(),
//                                   600, 0, true, true);
//             imageView.setImage(img);
//         } catch (Exception e) {
//             e.printStackTrace(); // optional: log kalau gambar gagal load
//         }
//         imageView.setPreserveRatio(true);
//         imageView.setFitWidth(600);

//         Button backButton = new Button("←");
//         backButton.setFont(Font.font(18));
//         backButton.setStyle(
//                 "-fx-background-radius: 20;" +
//                 "-fx-background-color: rgba(255,255,255,0.9);" +
//                 "-fx-border-radius: 20;" +
//                 "-fx-border-color: #cccccc;"
//         );
//         backButton.setOnAction(e -> {
//             if (previousScene != null) {
//                 stage.setScene(previousScene);
//             }
//         });

//         StackPane.setAlignment(backButton, Pos.TOP_LEFT);
//         StackPane.setMargin(backButton, new Insets(15));

//         leftPane.getChildren().addAll(imageView, backButton);
//         root.setLeft(leftPane);

//         // ================= RIGHT: DETAIL CONTENT =================
//         BorderPane rightPane = new BorderPane();
//         rightPane.setPadding(new Insets(40, 60, 40, 60));

//         VBox infoBox = new VBox(10);
//         infoBox.setAlignment(Pos.TOP_LEFT);

//         // Title = nama makanan
//         Label titleLabel = new Label(bahan.getNamaBahan());
//         titleLabel.setFont(Font.font("System", 36));
//         titleLabel.setTextFill(Color.BLACK);

//         // Restaurant name = nama penjual
//         Label restoLabel = new Label(bahan.getNamaPenjual());
//         restoLabel.setFont(Font.font("System", 18));
//         restoLabel.setTextFill(Color.GRAY);

//         // Rating dummy (bisa dihubungkan ke data beneran nanti)
//         HBox ratingBox = new HBox(5);
//         ratingBox.setAlignment(Pos.CENTER_LEFT);
//         Label starLabel = new Label("★★★★★");
//         starLabel.setTextFill(Color.ORANGE);
//         Label scoreLabel = new Label("(4.8 from 24 reviews)");
//         scoreLabel.setTextFill(Color.GRAY);
//         scoreLabel.setFont(Font.font(12));
//         ratingBox.getChildren().addAll(starLabel, scoreLabel);

//         // Deskripsi placeholder
//         Label descLabel = new Label(
//                 "DescriptionDescriptionDescriptionDescription "
//               + "DescriptionDescriptionDescriptionDescription "
//               + "DescriptionDescriptionDescriptionDescription");
//         descLabel.setWrapText(true);
//         descLabel.setFont(Font.font(14));

//         // ===== Metode Pembayaran =====
//         Label pembayaranLabel = new Label("Metode Pembayaran");
//         pembayaranLabel.setFont(Font.font(18));
//         pembayaranLabel.setPadding(new Insets(20, 0, 5, 0));

//         ToggleGroup groupPembayaran = new ToggleGroup();
//         RadioButton eMoneyRb = new RadioButton("E-Money");
//         eMoneyRb.setToggleGroup(groupPembayaran);
//         RadioButton tunaiRb = new RadioButton("Tunai");
//         tunaiRb.setToggleGroup(groupPembayaran);

//         VBox pembayaranBox = new VBox(5, pembayaranLabel, eMoneyRb, tunaiRb);

//         // ===== Metode Pengantaran =====
//         Label pengantaranLabel = new Label("Metode Pengantaran");
//         pengantaranLabel.setFont(Font.font(18));
//         pengantaranLabel.setPadding(new Insets(20, 0, 5, 0));

//         ToggleGroup groupPengantaran = new ToggleGroup();
//         RadioButton pl1 = new RadioButton("placeholder 1");
//         pl1.setToggleGroup(groupPengantaran);
//         RadioButton pl2 = new RadioButton("placeholder 2");
//         pl2.setToggleGroup(groupPengantaran);

//         VBox pengantaranBox = new VBox(5, pengantaranLabel, pl1, pl2);

//         infoBox.getChildren().addAll(
//                 titleLabel,
//                 restoLabel,
//                 ratingBox,
//                 descLabel,
//                 pembayaranBox,
//                 pengantaranBox
//         );
//         rightPane.setTop(infoBox);

//         // ================= BOTTOM: QTY + BUTTON =================
//         VBox bottomBox = new VBox(20);
//         bottomBox.setAlignment(Pos.CENTER);

//         // selector jumlah
//         HBox qtyBox = new HBox(15);
//         qtyBox.setAlignment(Pos.CENTER);

//         Button minusBtn = new Button("−");
//         Button plusBtn = new Button("+");
//         Label qtyLabel = new Label("1");
//         qtyLabel.setFont(Font.font(18));

//         minusBtn.setPrefSize(40, 30);
//         plusBtn.setPrefSize(40, 30);
//         minusBtn.setStyle("-fx-background-radius: 20;");
//         plusBtn.setStyle("-fx-background-radius: 20;");

//         minusBtn.setOnAction(e -> {
//             int current = Integer.parseInt(qtyLabel.getText());
//             if (current > 1) qtyLabel.setText(String.valueOf(current - 1));
//         });

//         plusBtn.setOnAction(e -> {
//             int current = Integer.parseInt(qtyLabel.getText());
//             qtyLabel.setText(String.valueOf(current + 1));
//         });

//         qtyBox.getChildren().addAll(minusBtn, qtyLabel, plusBtn);

//         // tombol "Pesan sekarang"
//         Button orderButton = new Button("Pesan sekarang");
//         orderButton.setMaxWidth(Double.MAX_VALUE);
//         orderButton.setPrefHeight(50);
//         orderButton.setStyle(
//                 "-fx-background-color: #ff6600;" +
//                 "-fx-text-fill: white;" +
//                 "-fx-font-size: 16px;" +
//                 "-fx-font-weight: bold;"
//         );
//         orderButton.setOnAction(e -> {
//             int jumlah = Integer.parseInt(qtyLabel.getText());
//             int totalHarga = jumlah * bahan.getHarga();
//             System.out.println("Pesan " + jumlah + " x "
//                     + bahan.getNamaBahan() + " = " + totalHarga);
//             // TODO: di sini sambungkan ke keranjang / PesananDAO
//         });

//         VBox.setVgrow(orderButton, Priority.NEVER);
//         bottomBox.getChildren().addAll(qtyBox, orderButton);

//         rightPane.setBottom(bottomBox);

//         // masukkan rightPane ke root
//         root.setCenter(rightPane);

//         // ukuran bisa kamu sesuaikan
//         return new Scene(root, 1200, 700);
//     }
// }
