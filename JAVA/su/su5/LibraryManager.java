package su5;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LibraryManager {
    private static final String USERS_FILE = "users.bin";
    private static final String BOOKS_FILE = "books.bin";

    private final Object usersLock = new Object();
    private final Object booksLock = new Object();

    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    public LibraryManager() {
        loadAllData();
    }

    @SuppressWarnings("unchecked")
    public void loadAllData() {
        synchronized (usersLock) {
            File file = new File(USERS_FILE);
            if (file.exists() && file.length() > 0) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                    users = (List<User>) ois.readObject();
                } catch (IOException | ClassNotFoundException e) {
                    System.err.println("Грешка при зареждане на " + USERS_FILE + ": " + e.getMessage());
                    users = new ArrayList<>();
                }
            }
        }

        synchronized (booksLock) {
            File file = new File(BOOKS_FILE);
            if (file.exists() && file.length() > 0) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                    books = (List<Book>) ois.readObject();
                } catch (IOException | ClassNotFoundException e) {
                    System.err.println("Грешка при зареждане на " + BOOKS_FILE + ": " + e.getMessage());
                    books = new ArrayList<>();
                }
            }
        }
    }

    public void saveAllData() {
        synchronized (usersLock) {
            saveUsersUnsafe();
        }
        synchronized (booksLock) {
            saveBooksUnsafe();
        }
    }

    private void saveUsersUnsafe() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (IOException e) {
            System.err.println("Грешка при запис в " + USERS_FILE + ": " + e.getMessage());
        }
    }

    private void saveBooksUnsafe() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(BOOKS_FILE))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.err.println("Грешка при запис в " + BOOKS_FILE + ": " + e.getMessage());
        }
    }


    public void registerUser(UserType type, String username, String password) throws CredentialsException {
        User newUser = UserFactory.createUser(type, username, password);

        synchronized (usersLock) {
            boolean exists = users.stream().anyMatch(u -> u.getUsername().equals(newUser.getUsername()));
            if (exists) {
                throw new CredentialsException("Потребителското име вече е заето.");
            }
            users.add(newUser);
            saveUsersUnsafe();
        }
    }

    public User login(String username, String password) throws CredentialsException {
        synchronized (usersLock) {
            for (User user : users) {
                if (user.getUsername().equals(username) && user.checkPassword(password)) {
                    return user;
                }
            }
        }
        throw new CredentialsException("Невалидно потребителско име или парола.");
    }


    public void addBook(String title, String author, int year) {
        synchronized (booksLock) {
            books.add(new Book(title, author, year));
            saveBooksUnsafe();
        }
    }

    public boolean removeBook(String title) {
        synchronized (booksLock) {
            boolean removed = books.removeIf(b -> b.getTitle().equalsIgnoreCase(title));
            if (removed) {
                saveBooksUnsafe();
            }
            return removed;
        }
    }

    public List<Book> getAllBooks() {
        synchronized (booksLock) {
            return new ArrayList<>(books);
        }
    }

    public List<Book> getAvailableBooks() {
        synchronized (booksLock) {
            return books.stream()
                    .filter(Book::isAvailable)
                    .collect(Collectors.toList());
        }
    }

    public List<Book> getBooksByAuthor(String authorUsername) {
        synchronized (booksLock) {
            return books.stream()
                    .filter(b -> b.getAuthor().equalsIgnoreCase(authorUsername))
                    .collect(Collectors.toList());
        }
    }

    public String borrowBook(String title) {
        synchronized (booksLock) {
            boolean foundAny = false;
            for (Book book : books) {
                if (book.getTitle().equalsIgnoreCase(title)) {
                    foundAny = true;
                    if (book.isAvailable()) {
                        book.setAvailable(false);
                        saveBooksUnsafe();
                        return "Успешно заехте книгата: " + book.getTitle();
                    }
                }
            }
            if (foundAny) {
                return "Книгата \"" + title + "\" вече е заета.";
            }
            return "Не е намерена книга със заглавие \"" + title + "\".";
        }
    }
}
