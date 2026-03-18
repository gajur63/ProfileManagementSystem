package com.profilemanagement.view;

import com.profilemanagement.controller.UserController;

import java.util.Scanner;

public class MainView {

    Scanner sc = new Scanner(System.in);

    UserController controller = new UserController();

    public void startProgram() {

        while (true) {

            showMenu();

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addUser();
                    break;

                case 2:
                    viewAllUsers();
                    break;

                case 3:
                    viewUserById();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    public void showMenu() {

        System.out.println("\n===== MENU =====");
        System.out.println("1. Add User Profile");
        System.out.println("2. View All Users");
        System.out.println("3. View My Profile (by ID)");
        System.out.println("4. Exit");
        System.out.print("Choose option: ");
    }

    public void addUser() {

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        boolean result = controller.addUser(name, email, password);

        if (result)
            System.out.println("User added successfully!");
        else
            System.out.println("Insert failed.");
    }

    public void viewAllUsers() {

        controller.showAllUsers();
    }

    public void viewUserById() {

        System.out.print("Enter user ID: ");
        int id = sc.nextInt();

        controller.showUserById(id);
    }

    public static void main(String[] args) {

        MainView view = new MainView();
        view.startProgram();
    }
}