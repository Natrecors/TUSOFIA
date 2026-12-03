package su3.zad3;

public class ClassroomParticipant extends CourseParticipant {
    private double attendanceBonus;

    public ClassroomParticipant(String name, double baseScore, double attendanceBonus) {
        super(name, baseScore);
        this.attendanceBonus = attendanceBonus;
    }

    @Override
    public double calculateFinalScore() {
        return baseScore + attendanceBonus;
    }
}