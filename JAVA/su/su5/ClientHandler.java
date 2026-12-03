package su5;

import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final LibraryManager manager;

    public ClientHandler(Socket socket, LibraryManager manager) {
        this.socket = socket;
        this.manager = manager;
    }

    @Override
    public void run() {
        try (
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
            PrintWriter out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8), true)
        ) {
            out.println(" Добре дошли в Системата за управление на библиотека ");

            while (true) {
                out.println("\nНачално меню:");
                out.println("1. Вход");
                out.println("2. Регистрация");
                out.println("0. Изход");
                out.println("Изберете опция:");

                String choice = readLineSafe(in);
                if (choice == null || choice.equals("0")) {
                    out.println("Довиждане!");
                    break;
                }

                switch (choice) {
                    case "1":
                        handleLogin(in, out);
                        break;
                    case "2":
                        handleRegistration(in, out);
                        break;
                    default:
                        out.println("Невалиден избор. Опитайте отново.");
                }
            }
        } catch (IOException e) {
            System.err.println("Връзката с клиента беше прекъсната: " + e.getMessage());
        } finally {
            try {
                socket.close();
            } catch (IOException ignored) {
            }
        }
    }

    private void handleRegistration(BufferedReader in, PrintWriter out) throws IOException {
        out.println("\nИзберете тип потребител:");
        out.println("1. Библиотекар");
        out.println("2. Читател");
        out.println("3. Автор");
        out.println("Вашият избор:");

        String typeChoice = readLineSafe(in);
        if (typeChoice == null) return;

        UserType type;
        switch (typeChoice) {
            case "1": type = UserType.LIBRARIAN; break;
            case "2": type = UserType.READER; break;
            case "3": type = UserType.AUTHOR; break;
            default:
                out.println("Невалиден тип потребител.");
                return;
        }

        out.println("Въведете потребителско име:");
        String username = readLineSafe(in);
        if (username == null) return;

        out.println("Въведете парола:");
        String password = readLineSafe(in);
        if (password == null) return;

        try {
            manager.registerUser(type, username, password);
            out.println("Регистрацията е успешна!");
        } catch (CredentialsException e) {
            out.println("Грешка при регистрация: " + e.getMessage());
        }
    }

    private void handleLogin(BufferedReader in, PrintWriter out) throws IOException {
        out.println("\nПотребителско име:");
        String username = readLineSafe(in);
        if (username == null) return;

        out.println("Парола:");
        String password = readLineSafe(in);
        if (password == null) return;

        try {
            User user = manager.login(username, password);
            out.println("Успешен вход! Добре дошли, " + user.getUsername() + " (" + user.getUserType() + ").");

            switch (user.getUserType()) {
                case LIBRARIAN:
                    handleLibrarianMenu(in, out);
                    break;
                case READER:
                    handleReaderMenu(in, out);
                    break;
                case AUTHOR:
                    handleAuthorMenu((Author) user, in, out);
                    break;
            }
        } catch (CredentialsException e) {
            out.println("Грешка при вход: " + e.getMessage());
        }
    }

    private void handleLibrarianMenu(BufferedReader in, PrintWriter out) throws IOException {
        while (true) {
            out.println("\nМеню Библиотекар");
            out.println("1. Добави нова книга");
            out.println("2. Премахни книга");
            out.println("3. Списък с всички книги");
            out.println("0. Изход от профила");
            out.println("Изберете опция:");

            String choice = readLineSafe(in);
            if (choice == null || choice.equals("0")) break;

            switch (choice) {
                case "1":
                    out.println("Заглавие:");
                    String title = readLineSafe(in);
                    if (title == null || title.isEmpty()) {
                        out.println("Заглавието не може да е празно.");
                        break;
                    }

                    out.println("Автор:");
                    String author = readLineSafe(in);
                    if (author == null || author.isEmpty()) {
                        out.println("Авторът не може да е празен.");
                        break;
                    }

                    Integer year = readYear(in, out);
                    if (year == null) break;

                    manager.addBook(title, author, year);
                    out.println("Книгата \"" + title + "\" беше добавена успешно.");
                    break;

                case "2":
                    out.println("Въведете заглавие на книгата за премахване:");
                    String removeTitle = readLineSafe(in);
                    if (removeTitle == null) break;

                    if (manager.removeBook(removeTitle)) {
                        out.println("Книгата \"" + removeTitle + "\" беше премахната.");
                    } else {
                        out.println("Не е намерена книга с такова заглавие.");
                    }
                    break;

                case "3":
                    printBooks(manager.getAllBooks(), out, "В библиотеката няма книги.");
                    break;

                default:
                    out.println("Невалидна опция.");
            }
        }
    }

    private void handleReaderMenu(BufferedReader in, PrintWriter out) throws IOException {
        while (true) {
            out.println("\nМеню Читател");
            out.println("1. Разгледай наличните книги");
            out.println("2. Заеми книга");
            out.println("0. Изход от профила");
            out.println("Изберете опция:");

            String choice = readLineSafe(in);
            if (choice == null || choice.equals("0")) break;

            switch (choice) {
                case "1":
                    printBooks(manager.getAvailableBooks(), out, "В момента няма налични книги.");
                    break;

                case "2":
                    out.println("Въведете заглавие на книгата, която искате да заемете:");
                    String borrowTitle = readLineSafe(in);
                    if (borrowTitle == null) break;

                    out.println(manager.borrowBook(borrowTitle));
                    break;

                default:
                    out.println("Невалидна опция.");
            }
        }
    }

    private void handleAuthorMenu(Author author, BufferedReader in, PrintWriter out) throws IOException {
        while (true) {
            out.println("\nМеню Автор");
            out.println("1. Добави своя книга");
            out.println("2. Разгледай моите книги");
            out.println("0. Изход от профила");
            out.println("Изберете опция:");

            String choice = readLineSafe(in);
            if (choice == null || choice.equals("0")) break;

            switch (choice) {
                case "1":
                    out.println("Заглавие на книгата:");
                    String title = readLineSafe(in);
                    if (title == null || title.isEmpty()) {
                        out.println("Заглавието не може да е празно.");
                        break;
                    }

                    Integer year = readYear(in, out);
                    if (year == null) break;

                    manager.addBook(title, author.getUsername(), year);
                    out.println("Книгата \"" + title + "\" беше добавена с автор " + author.getUsername() + ".");
                    break;

                case "2":
                    printBooks(manager.getBooksByAuthor(author.getUsername()), out, "Все още нямате добавени книги.");
                    break;

                default:
                    out.println("Невалидна опция.");
            }
        }
    }

    private Integer readYear(BufferedReader in, PrintWriter out) throws IOException {
        out.println("Година на издаване:");
        String yearStr = readLineSafe(in);
        if (yearStr == null) return null;

        try {
            int year = Integer.parseInt(yearStr);
            if (year <= 0) {
                out.println("Годината трябва да е положително число.");
                return null;
            }
            return year;
        } catch (NumberFormatException e) {
            out.println("Невалидна година на издаване.");
            return null;
        }
    }

    private void printBooks(List<Book> list, PrintWriter out, String emptyMessage) {
        if (list.isEmpty()) {
            out.println(emptyMessage);
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            out.println((i + 1) + ". " + list.get(i));
        }
    }

    private String readLineSafe(BufferedReader in) throws IOException {
        String line = in.readLine();
        return line == null ? null : line.trim();
    }
}