package org.example;

import com.sun.source.doctree.EscapeTree;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Enter your username: ");
        Scanner scanner = new Scanner(System.in);
        Client client = new Client();
        client.startClient("localhost", 8080);
        while (true) {
            String response = client.sendMessage(scanner.nextLine());
            System.out.println(response);
        }
    }
}