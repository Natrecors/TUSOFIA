package su3.zad3;

public class OnlineParticipant extends CourseParticipant {
    private int completedTasks;

    public OnlineParticipant(String name, double baseScore, int completedTasks) {
        super(name, baseScore);
        this.completedTasks = completedTasks;
    }

    @Override
    public double calculateFinalScore() {
        return baseScore + (completedTasks * 2);
    }
}