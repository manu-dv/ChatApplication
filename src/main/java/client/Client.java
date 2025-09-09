package client;

import thread.ReadThread;
import thread.WriteThread;

import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    private String username;
    private Socket socket;

    private static final String SERVER = "localhost";
    private static final int PORT = 5454;

    public static void main(String[] args) throws IOException {
        Client client = new Client();
        client.execute();
    }

    public void execute() throws IOException {
        try {
            socket = new Socket(SERVER, PORT);

            System.out.println("Connected to the chat server");

            Thread readThread = new Thread(new ReadThread(socket, this));
            Thread writeThread = new Thread(new WriteThread(socket, this));
            readThread.start();
            writeThread.start();

        } catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
