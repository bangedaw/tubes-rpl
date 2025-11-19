package com.mycompany.app;

import javafx.application.Application;
import javafx.scene.Scene;

import com.mycompany.app.Front.LoginRegisterApp;
import com.mycompany.app.Front.MainPage;

import java.util.Scanner;

import com.mycompany.app.Back.login;
import com.mycompany.app.Back.register;
import com.mycompany.app.Front.FoodReview;

public class App {
    //     public static void main(String[] args) {
    //     Application.launch(LoginRegisterApp.class, args); //buat jalanin LoginRegister
    //     //  Application.launch(MainPage.class,args); //buat jalanin MainPage
    //     // Application.launch(FoodReview.class, args); // buat jalanin FoodReview
    // }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        register registerService = new register();
        login loginService = new login();

        while (true) {
            System.out.println("Welcome! Please choose an option:");
            System.out.println("1: Register as Pelanggan");
            System.out.println("2: Register as Penjual");
            System.out.println("3: Login");
            System.out.println("4: Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume the newline character

            if (choice == 1) {
                // Register as Pelanggan
                System.out.println("Register as Pelanggan");

                System.out.print("Enter your name: ");
                String namaPelanggan = scanner.nextLine();

                System.out.print("Enter your password: ");
                String passwordPelanggan = scanner.nextLine();

                System.out.print("Enter your post: ");
                int postPelanggan = scanner.nextInt();
                scanner.nextLine(); // consume the newline character

                int result = registerService.registerPelanggan(namaPelanggan, passwordPelanggan, postPelanggan);
                handleRegistrationResult(result);

            } else if (choice == 2) {
                // Register as Penjual
                System.out.println("Register as Penjual");

                System.out.print("Enter your name: ");
                String namaPenjual = scanner.nextLine();

                System.out.print("Enter your password: ");
                String passwordPenjual = scanner.nextLine();

                System.out.print("Enter your status: ");
                int statusPenjual = scanner.nextInt();
                scanner.nextLine(); // consume the newline character

                System.out.print("Enter your post: ");
                int postPenjual = scanner.nextInt();
                scanner.nextLine(); // consume the newline character

                int result = registerService.registerPenjual(namaPenjual, passwordPenjual, statusPenjual, postPenjual);
                handleRegistrationResult(result);

            } else if (choice == 3) {
                // Login
                System.out.println("Login");

                System.out.print("Enter your username: ");
                String namaPengguna = scanner.nextLine();

                System.out.print("Enter your password: ");
                String passwordPengguna = scanner.nextLine();

                int result = loginService.loginPengguna(namaPengguna, passwordPengguna);
                handleLoginResult(result);

            } else if (choice == 4) {
                // Exit the program
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid option, please try again.");
            }
        }
        scanner.close();
    }

    // Handle registration result
    private static void handleRegistrationResult(int result) {
        switch (result) {
            case 1:
                System.out.println("Registration successful!");
                break;
            case 2:
                System.out.println("Error: Account already exists.");
                break;
            case 3:
                System.out.println("Error: Username cannot be null or empty.");
                break;
            case 4:
                System.out.println("Error: Password cannot be null or empty.");
                break;
            default:
                System.out.println("Unknown error during registration.");
        }
    }

    // Handle login result
    private static void handleLoginResult(int result) {
        switch (result) {
            case 1:
                System.out.println("Login successful!");
                break;
            case 2:
                System.out.println("Error: Username is incorrect.");
                break;
            case 3:
                System.out.println("Error: Username cannot be null or empty.");
                break;
            case 4:
                System.out.println("Error: Password cannot be null or empty.");
                break;
            case 5:
                System.out.println("Error: Incorrect password.");
                break;
            default:
                System.out.println("Unknown error during login.");
        }
    }

}
