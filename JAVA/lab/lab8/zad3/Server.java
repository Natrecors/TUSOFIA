package lab.lab8.zad3;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        SharedCounter counter = new SharedCounter();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Сървърът слуша на порт " + PORT + "...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Нов клиент: " + clientSocket.getRemoteSocketAddress());
                new ClientHandler(clientSocket, counter).start();
            }
        } catch (IOException e) {
            System.err.println("Грешка в сървъра: " + e.getMessage());
        }
    }
}
