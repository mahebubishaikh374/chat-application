package client;

import java.io.*;
import java.net.*;

public class ChatClient {
    private static final String SERVER_IP = "localhost"; // Or your server IP
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {
        try {
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            System.out.println("Connected to the chat server.");

            new Thread(new ReceiveMessages(socket)).start(); // Receive messages
            new Thread(new SendMessages(socket)).start();    // Send messages

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ReceiveMessages implements Runnable {
    private BufferedReader in;

    public ReceiveMessages(Socket socket) {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        String message;
        try {
            while ((message = in.readLine()) != null) {
                System.out.println(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class SendMessages implements Runnable {
    private PrintWriter out;
    private BufferedReader consoleInput;

    public SendMessages(Socket socket) {
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            consoleInput = new BufferedReader(new InputStreamReader(System.in));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        String message;
        try {
            while ((message = consoleInput.readLine()) != null) {
                out.println(message);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
