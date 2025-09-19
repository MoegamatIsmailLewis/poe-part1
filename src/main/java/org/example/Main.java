package org.example;

import java.util.Scanner;



public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);



        // --- Registration ---

        System.out.println("=== User Registration ===");

        System.out.print("Enter First Name: ");

        String firstName = scanner.nextLine();



        System.out.print("Enter Last Name: ");

        String lastName = scanner.nextLine();



        System.out.print("Enter Username (must contain _ and <= 5 characters): ");

        String username = scanner.nextLine();



        System.out.print("Enter Password (>=8 chars, 1 uppercase, 1 number, 1 special char): ");

        String password = scanner.nextLine();



        System.out.print("Enter Cell Number (with international code, e.g. +27838968976): ");

        String cellNumber = scanner.nextLine();



        // Create Login object

        Login user = new Login(username, password, cellNumber, firstName, lastName);



        // Check registration

        System.out.println("\n" + user.registerUser());



        // --- Login ---

        System.out.println("\n=== Login ===");

        System.out.print("Enter Username: ");

        String enteredUsername = scanner.nextLine();



        System.out.print("Enter Password: ");

        String enteredPassword = scanner.nextLine();



        // Show login result

        System.out.println(user.returnLoginStatus(enteredUsername, enteredPassword));



        scanner.close();

    }

}


/*

Bibliography/Reference List

OpenAI. (2023). ChatGPT (Mar 14 version) [Large language model]. https://chat.openai.com/chat

        */