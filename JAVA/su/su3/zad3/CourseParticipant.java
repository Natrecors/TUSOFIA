package su3.zad3;

public abstract class CourseParticipant {
    public String name;
    protected double baseScore;

    public CourseParticipant(String name, double baseScore) {
        this.name = name;
        this.baseScore = baseScore;
    }

    public abstract double calculateFinalScore();
}