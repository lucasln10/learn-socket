package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    Socket client;
    BufferedReader input;
    PrintWriter output;

    public void startClient(String ip, Integer port){
        try {
            client = new Socket(ip, port);
            input = new BufferedReader(new java.io.InputStreamReader(client.getInputStream()));
            output = new java.io.PrintWriter(client.getOutputStream(), true);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void stopClient(){
        try {
            if (client != null) client.close();
            if (input != null) input.close();
            if (output != null) output.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String sendMessage(String message){
        try {
            output.println(message);
            return input.readLine();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
