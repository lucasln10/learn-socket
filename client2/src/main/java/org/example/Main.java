package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Client client = new Client();
        client.startClient("localhost", 8080);
        while (true) {
            String response = client.sendMessage(new Scanner(System.in).nextLine());
            System.out.println("Response from server: " + response);
        }
    }
}