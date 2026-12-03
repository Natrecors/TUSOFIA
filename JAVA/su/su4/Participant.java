package su4;

public class Participant {
    private String name;
    private String email;
    private int age;
    private String course;

    public Participant(String name, String email, int age, String course) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void print() {
        System.out.printf("Име: %s, Имейл: %s, Възраст: %d, Курс: %s%n",
                name, email, age, course);
    }
}
