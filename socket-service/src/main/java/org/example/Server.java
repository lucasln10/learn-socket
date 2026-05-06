package org.example;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.util.HashSet;
import java.util.Set;

public class Server {
    private Set<PrintWriter> clients = new HashSet<>();
    public void startServer(Integer port){
        try(ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server is listening on port " + port);
            while (true){
                new Thread(new ClientHandler(server.accept(), clients)).start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
