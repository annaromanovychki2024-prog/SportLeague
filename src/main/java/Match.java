
import java.util.Objects;

/** Спільний абстрактний клас матчів спортивної ліги. */
public abstract class Match {
    private final String homeTeam;
    private final String awayTeam;
    private final int homeScore;
    private final int awayScore;
    private final int attendance;
    private final MatchKind kind;

    protected Match(String homeTeam, String awayTeam,
                    int homeScore, int awayScore,
                    int attendance, MatchKind kind) {

        if (homeTeam == null || homeTeam.isBlank()
                || awayTeam == null || awayTeam.isBlank()) {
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
        this.kind = Objects.requireNonNull(kind);
    }

    public static Match fromCsv(String line) {
        String[] fields = line.split(";", -1);

        if (fields.length != 5) {
            throw new IllegalArgumentException("Очікується 5 полів");
        }

        try {
            return new LeagueMatch(
                fields[0].trim(),
                fields[1].trim(),
                Integer.parseInt(fields[2].trim()),
                Integer.parseInt(fields[3].trim()),
                Integer.parseInt(fields[4].trim())
            );
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Неправильний числовий формат", e);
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

    public MatchKind getKind() {
        return kind;
    }

   public int getTotalGoals() {
    return homeScore + awayScore;
}

    /** Повертає кількість очок за результат матчу. */
    public abstract int calculatePoints();
}
