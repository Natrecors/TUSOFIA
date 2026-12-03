package lab.lab7;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class SumServer {
    private static final int PORT = 5001;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server listening on port " + PORT + "...");

            while (true) {
                try (
                    Socket clientSocket = serverSocket.accept();
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8)
                    );
                    PrintWriter out = new PrintWriter(
                        new OutputStreamWriter(clientSocket.getOutputStream(), StandardCharsets.UTF_8),
                        true // autoFlush
                    )
                ) {
                    System.out.println("Client connected.");
                    String line;
                    while ((line = in.readLine()) != null) {
                        String trimmed = line.trim();
                        if (trimmed.equalsIgnoreCase("край")) {
                            break;
                        }
                        out.println(processLine(trimmed));
                    }
                    System.out.println("Client disconnected.");
                } catch (IOException e) {
                    System.err.println("Client error: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Could not start server on port " + PORT + ": " + e.getMessage());
        }
    }

    private static String processLine(String line) {
        if (line.isEmpty()) {
            return "ГРЕШКА";
        }
        String[] parts = line.split("\\s+");
        long sum = 0;
        for (String part : parts) {
            try {
                sum += Integer.parseInt(part);
            } catch (NumberFormatException e) {
                return "ГРЕШКА";
            }
        }
        double avg = (double) sum / parts.length;
        return "Сума: " + sum + ", Средно: " + avg;
    }
}
