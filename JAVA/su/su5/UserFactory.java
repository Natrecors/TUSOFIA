package su5;

import java.util.regex.Pattern;

public class UserFactory {

    private static final Pattern LIBRARIAN_USERNAME = Pattern.compile("^lib_\\S+$");
    private static final Pattern READER_EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern AUTHOR_USERNAME = Pattern.compile("^[\\p{L}]{3,}$");

    public static User createUser(UserType type, String username, String password) throws CredentialsException {
        if (type == null || username == null || password == null) {
            throw new CredentialsException("Типът, потребителското име и паролата не могат да бъдат празни.");
        }

        switch (type) {
            case LIBRARIAN:
                if (!LIBRARIAN_USERNAME.matcher(username).matches() || username.length() < 5) {
                    throw new CredentialsException("Потребителското име на библиотекаря трябва да започва с 'lib_' и да съдържа поне 5 символа.");
                }
                if (password.length() < 8) {
                    throw new CredentialsException("Паролата на библиотекаря трябва да е минимум 8 символа.");
                }
                return new Librarian(username, password);

            case READER:
                if (!READER_EMAIL.matcher(username).matches()) {
                    throw new CredentialsException("Потребителското име на читателя трябва да е валиден имейл адрес.");
                }
                if (password.length() < 6) {
                    throw new CredentialsException("Паролата на читателя трябва да е минимум 6 символа.");
                }
                return new Reader(username, password);

            case AUTHOR:
                if (!AUTHOR_USERNAME.matcher(username).matches()) {
                    throw new CredentialsException("Потребителското име на автора трябва да съдържа само букви (поне 3 символа).");
                }
                if (password.length() < 8) {
                    throw new CredentialsException("Паролата на автора трябва да е минимум 8 символа.");
                }
                return new Author(username, password);

            default:
                throw new CredentialsException("Невалиден тип потребител.");
        }
    }
}