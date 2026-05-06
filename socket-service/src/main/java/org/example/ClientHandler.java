package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Set;

public class ClientHandler implements Runnable {

    private Socket client;
    private PrintWriter writer;
    private Set<PrintWriter> clients;

    public ClientHandler(Socket client, Set<PrintWriter> clients) {
        this.client = client;
        this.clients = clients;
    }

    @Override
    public void run() {
        try (
                BufferedReader reader = new BufferedReader(new java.io.InputStreamReader(client.getInputStream()));
                ){
            writer = new PrintWriter(client.getOutputStream(), true);
            synchronized (clients) {
                clients.add(writer);
            }
            String usuario = reader.readLine();
            showAllClients("User " + usuario + " has joined the chat.");
            String message;
            while ((message = reader.readLine()) != null) {
                if(message.equals("exit")) {
                    showAllClients("User " + usuario + " has left the chat.");
                    break;
                }
                showAllClients(usuario + ": " + message);
            }
            synchronized (clients) {
                clients.remove(writer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void showAllClients(String message) {
        clients.forEach(cliente -> cliente.println(message));
    }
}
