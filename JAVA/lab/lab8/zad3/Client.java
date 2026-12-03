package lab.lab8.zad3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {
    private static final String HOST = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(HOST, PORT);
            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(
                new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true);
            Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
        ) {
            System.out.println("Свързан към сървъра. Въведете команда (CLICK или QUIT):");

            while (scanner.hasNextLine()) {
                String command = scanner.nextLine();
                out.println(command);

                if ("QUIT".equals(command)) {
                    break;
                }

                String response = in.readLine();
                if (response == null) {
                    System.out.println("Връзката със сървъра е прекъсната.");
                    break;
                }
                System.out.println(response);
            }
        } catch (IOException e) {
            System.err.println("Грешка в клиента: " + e.getMessage());
        }
    }
}
