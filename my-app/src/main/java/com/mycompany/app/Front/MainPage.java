package com.mycompany.app.Front;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;


public class MainPage extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #333333;"); 

        // header green top
        HBox navbar = new HBox();
        navbar.setPadding(new Insets(10, 40, 10, 40));
        navbar.setSpacing(40);
        navbar.setAlignment(Pos.CENTER_LEFT);
        navbar.setStyle("-fx-background-color: #1f7a3b;");

        Image logoImg = new Image(
            getClass().getResource("/Logo.png").toExternalForm()
        );

        ImageView logo = new ImageView(logoImg);
        logo.setFitHeight(50);
        logo.setPreserveRatio(true);

        // font logo
        Font firstFont = Font.font("Segoe Script", 30); 
        Font secondFont= Font.font("Georgia", FontWeight.BOLD, 30); 

        // logo text
        Label logoSecond = new Label("Second ");
        logoSecond.setTextFill(Color.WHITE);
        logoSecond.setFont(firstFont);

        Label logoBite = new Label("Bite");
        logoBite.setTextFill(Color.WHITE);
        logoBite.setFont(secondFont);
        HBox logoTitle = new HBox(2, logoSecond, logoBite);
        logoTitle.setAlignment(Pos.CENTER_LEFT);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label username = new Label("username");
        username.setTextFill(Color.WHITE);
        username.setFont(Font.font("Century Gothic", 25));

        // user icon
        CircleIcon userIcon = new CircleIcon(35);

        navbar.getChildren().addAll(logo, logoTitle, spacer, username, userIcon);

        // content section
        VBox centerBox = new VBox(20);
        centerBox.setPadding(new Insets(20, 25, 25, 25));
        centerBox.setStyle("-fx-background-color: #f2f2f2;");
        centerBox.setAlignment(Pos.TOP_CENTER);

        // ads banner
        StackPane bannerStack = new StackPane();

        HBox banner = new HBox();
        banner.setPrefHeight(350);

        // left ads
        StackPane leftBanner = new StackPane();
        String imageUrl1 = getClass().getResource("/ads/1_1.jpg").toExternalForm();
        leftBanner.setStyle(
                "-fx-background-image: url('" + imageUrl1 + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;"
        );
        HBox.setHgrow(leftBanner, Priority.ALWAYS);
        //mask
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

        // right banner
        StackPane rightBanner = new StackPane();
        String imageUrl2 = getClass().getResource("/ads/1_2.jpg").toExternalForm();
        rightBanner.setStyle(
                "-fx-background-image: url('" + imageUrl2 + "');" +
                "-fx-background-size: cover;" +
                "-fx-background-position: center center;"
        );
        HBox.setHgrow(rightBanner, Priority.ALWAYS);
        // mask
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

        // gabungkan kiri & kanan
        banner.getChildren().addAll(leftBanner, rightBanner);

        // arrow kiri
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


        // arrow kanan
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

        // search bar
        HBox searchBox = new HBox();
        searchBox.setPadding(new Insets(15, 0, 10, 0));
        searchBox.setAlignment(Pos.CENTER);
        Image imgSearch = new Image(getClass().getResourceAsStream("/search.png"));
        ImageView ivSearch = new ImageView(imgSearch);
        ivSearch.setFitWidth(22);
        ivSearch.setFitHeight(22);
        TextField searchField = new TextField();
        searchField.setPromptText("Cari restoran atau makanan");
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
        StackPane stack = new StackPane(searchField);
        StackPane.setAlignment(ivSearch, Pos.CENTER_LEFT);
        StackPane.setMargin(ivSearch, new Insets(0, 0, 0, 10));
        stack.getChildren().add(ivSearch);
        searchBox.getChildren().add(stack);

        // grid kartu makanan
        GridPane grid = new GridPane();
        grid.setHgap(25);
        grid.setVgap(25);
        grid.setPadding(new Insets(5, 0, 0, 0));
        grid.setAlignment(Pos.TOP_CENTER);

        // placeholder buat kartu makanan
        addFoodCard(grid, 0, 0, "Nasi Ayam Geprek", "Bandung House");
        addFoodCard(grid, 1, 0, "Pecel Lele Nikmat", "Krispar");
        addFoodCard(grid, 2, 0, "Kue Tar", "Meranto");
        addFoodCard(grid, 3, 0, "Nasi Goreng Seafood", "Red Jaya");

        addFoodCard(grid, 0, 1, "Pecel Lele", "Krispar");
        addFoodCard(grid, 1, 1, "Nasi Ayam Geprek", "Bandung House");
        addFoodCard(grid, 2, 1, "Nasi Goreng Seafood", "Red Jaya");
        addFoodCard(grid, 3, 1, "Kue Tar", "Meranto");

        // masukkan semua ke centerBox
        centerBox.getChildren().addAll(bannerStack, searchBox, grid);

        // scroll
        ScrollPane scrollPane = new ScrollPane(centerBox);
        scrollPane.setFitToWidth(true);  
        scrollPane.setPannable(true);   
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");
        root.setTop(navbar);     
        root.setCenter(scrollPane); 

        Scene scene = new Scene(root, 1000, 640);
        stage.setTitle("Second Bite");
        stage.setScene(scene);
        stage.show();
    }

    /** Membuat 1 kartu makanan dan menambahkannya ke GridPane. */
    private void addFoodCard(GridPane grid, int col, int row,
                             String title, String restaurant) {

        VBox card = new VBox(8);
        card.setPadding(new Insets(10));
        card.setAlignment(Pos.TOP_CENTER);
        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 6;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 10, 0, 0, 3);"
        );
        card.setPrefSize(350, 350);

        // placeholder gambar makanan
        Rectangle imgPlaceholder = new Rectangle(350, 350);
        imgPlaceholder.setArcWidth(8);
        imgPlaceholder.setArcHeight(8);
        imgPlaceholder.setFill(Color.LIGHTGRAY);

        Label titleLbl = new Label(title);
        titleLbl.setFont(Font.font("Century Gothic", FontWeight.NORMAL, 17));

        Label restoLbl = new Label(restaurant);
        restoLbl.setFont(Font.font("Century Gothic", 15));
        restoLbl.setTextFill(Color.GRAY);

        card.getChildren().addAll(imgPlaceholder, titleLbl, restoLbl);

        grid.add(card, col, row);
    }

    //profile icon
    private static class CircleIcon extends StackPane {
        public CircleIcon(double size) {

            Image userImg = new Image(
                    MainPage.class.getResource("/User.jpg").toExternalForm()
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
