package su5;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LibraryServer {
    private static final int PORT = 8080;

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        ExecutorService clientPool = Executors.newCachedThreadPool();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nСпиране на сървъра и запис на данните...");
            manager.saveAllData();
            clientPool.shutdownNow();
            System.out.println("Данните са записани успешно.");
        }));

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Библиотечният сървър слуша на порт " + PORT + "...");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Нов клиент се свърза: " + clientSocket.getRemoteSocketAddress());
                clientPool.execute(new ClientHandler(clientSocket, manager));
            }
        } catch (IOException e) {
            System.err.println("Сървърна грешка: " + e.getMessage());
        } finally {
            manager.saveAllData();
            clientPool.shutdown();
        }
    }
}
