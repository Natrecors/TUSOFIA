package su5;

public class Librarian extends User {
    private static final long serialVersionUID = 1L;

    public Librarian(String username, String password) {
        super(username, password);
    }

    @Override
    public UserType getUserType() {
        return UserType.LIBRARIAN;
    }
}
