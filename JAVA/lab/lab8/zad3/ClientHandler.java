package lab.lab8.zad3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClientHandler extends Thread {
    private final Socket socket;
    private final SharedCounter counter;

    public ClientHandler(Socket socket, SharedCounter counter) {
        this.socket = socket;
        this.counter = counter;
    }

    @Override
    public void run() {
        try (
            Socket clientSocket = this.socket;
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(
                new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8), true)
        ) {
            String line;
            while ((line = in.readLine()) != null) {
                if ("CLICK".equals(line)) {
                    int total = counter.increase();
                    out.println("Общо: " + total);
                } else if ("QUIT".equals(line)) {
                    break;
                } else {
                    out.println("Непозната команда");
                }
            }
        } catch (IOException e) {
            System.err.println("Грешка при връзката с клиент: " + e.getMessage());
        }
    }
}
