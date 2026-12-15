
import java.util.Objects;

/**
 * Описує матч спортивної ліги.
 */
public final class Match {
    private final String homeTeam;
    private final String awayTeam;
    private final int homeScore;
    private final int awayScore;
    private final int attendance;

    public Match(String homeTeam, String awayTeam,
                 int homeScore, int awayScore, int attendance) {

        Objects.requireNonNull(homeTeam, "Назва команди не може бути null");
        Objects.requireNonNull(awayTeam, "Назва команди не може бути null");

        if (homeTeam.isBlank() || awayTeam.isBlank()) {
            throw new IllegalArgumentException("Назва команди не може бути порожньою");
        }

        if (homeScore < 0 || awayScore < 0 || attendance < 0) {
            throw new IllegalArgumentException("Числові значення не можуть бути від'ємними");
        }

        this.homeTeam = homeTeam.trim();
        this.awayTeam = awayTeam.trim();
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.attendance = attendance;
    }

    public static Match fromCsv(String line) {
        Objects.requireNonNull(line, "Рядок не може бути null");

        String[] fields = line.split(";", -1);

        if (fields.length != 5) {
            throw new IllegalArgumentException("Очікується 5 полів");
        }

        try {
            return new Match(
                fields[0].trim(),
                fields[1].trim(),
                Integer.parseInt(fields[2].trim()),
                Integer.parseInt(fields[3].trim()),
                Integer.parseInt(fields[4].trim())
            );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "Числове поле має помилковий формат", e
            );
        }
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public int getAttendance() {
        return attendance;
    }

    public int getTotalGoals() {
        return homeScore + awayScore;
    }

    @Override
    public String toString() {
        return String.format(
            "%s — %s: %d:%d, відвідуваність: %d",
            homeTeam, awayTeam, homeScore, awayScore, attendance
        );
    }
}
