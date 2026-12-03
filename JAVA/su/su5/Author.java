package su5;


public class Author extends User {
    private static final long serialVersionUID = 1L;

    public Author(String username, String password) {
        super(username, password);
    }

    @Override
    public UserType getUserType() {
        return UserType.AUTHOR;
    }
}