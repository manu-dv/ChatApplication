package thread;

import server.Server;

import java.io.*;
import java.net.Socket;

public class UserThread implements Runnable{
    private Socket socket;
    private Server server;
    private PrintWriter writer;

    public UserThread(Socket socket, Server server) {
        this.socket = socket;
        this.server = server;
    }

    @Override
    public void run() {
        try {
            InputStream inputStream = socket.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));

            OutputStream outputStream = socket.getOutputStream();
            writer = new PrintWriter(outputStream, true);

            printUsers();

            String username = bufferedReader.readLine();
            server.addUsername(username);

            String serverMessage = "New user connected: " + username;
            server.broadcast(serverMessage, this);

            String clientMsg;

            do {
                clientMsg = bufferedReader.readLine();
                serverMessage = "[" + username + "]: " + clientMsg;
                server.broadcast(serverMessage, this);
            } while (!clientMsg.equals("/exit"));

            server.removeUser(username, this);
            socket.close();

            serverMessage = username + " has quitted.";
            server.broadcast(serverMessage, this);

        } catch (IOException e) {
            System.err.println("Error in UserThread: " + e.getMessage());
        }
    }

    public void printUsers() {
        if (server.hasUsers()) {
            writer.println("Connected users: " + server.getUsernames());
        } else {
            writer.println("No other users connected");
        }
    }

    public void send(String message) {
        writer.println(message);
    }
}
