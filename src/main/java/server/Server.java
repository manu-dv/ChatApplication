package server;

import thread.UserThread;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;

public class Server {
    private Set<String> usernames = new HashSet<>();
    private Set<UserThread> userThreads = new HashSet<>();

    private static final int PORT = 5454;

    public static void main(String[] args) {
        Server server = new Server();
        server.execute();
    }

    private void execute() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("[SERVER READY]");

            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("New user connected");

                UserThread userThread = new UserThread(client, this);
                userThreads.add(userThread);
                Thread user = new Thread(userThread);
                user.start();
            }

        } catch (IOException e) {
            System.out.println("Error in the server: " + e.getMessage());
        }
    }

    public void broadcast(String msg, UserThread excludedUser) {
        for (UserThread userThread : userThreads) {
            if (userThread != excludedUser) {
                userThread.send(msg);
            }
        }
    }

    public void addUsername(String username) {
        this.usernames.add(username);
    }

    public Set<String> getUsernames() {
        return this.usernames;
    }

    public void removeUser(String username, UserThread removedUser) {
        boolean removed = usernames.remove(username);

        if (removed) {
            userThreads.remove(removedUser);
            System.out.println("The user " + username + " quited");
        }
    }

    public boolean hasUsers() {
        return !this.usernames.isEmpty();
    }
}
