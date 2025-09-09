package thread;

import client.Client;

import java.io.Console;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class WriteThread implements Runnable {
    private PrintWriter writer;
    private Socket socket;
    private Client client;

    public WriteThread(Socket socket, Client client) {
        this.socket = socket;
        this.client = client;

        try {
            OutputStream output = socket.getOutputStream();
            writer = new PrintWriter(output, true);
        } catch (IOException e) {
            System.out.println("Error getting output stream: " + e.getMessage());
        }
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Username: ");
        String user = scanner.nextLine();
        client.setUsername(user);
        writer.println(user);

        System.out.print("#:");
        String text;

        do {
            text = scanner.nextLine();
            writer.println(text);

        } while (!text.equals("/exit"));

        try {
            socket.close();
        } catch (IOException e) {

            System.out.println("Error writing to server: " + e.getMessage());
        }
    }
}
