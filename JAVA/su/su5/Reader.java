package su5;

public class Reader extends User {
    private static final long serialVersionUID = 1L;

    public Reader(String username, String password) {
        super(username, password);
    }

    @Override
    public UserType getUserType() {
        return UserType.READER;
    }
}
