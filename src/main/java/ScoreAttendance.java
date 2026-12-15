
/**
 * Зберігає підсумкові показники матчів.
 */
public record ScoreAttendance(
    int matchCount,
    int totalGoals,
    double averageGoals,
    int totalAttendance,
    int maxAttendance
) {
    public ScoreAttendance {
        if (matchCount < 0 || totalGoals < 0 || averageGoals < 0
                || totalAttendance < 0 || maxAttendance < 0) {
            throw new IllegalArgumentException("Показники не можуть бути від'ємними");
        }
    }
}
