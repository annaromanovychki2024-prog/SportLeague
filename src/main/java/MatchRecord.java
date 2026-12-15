import java.time.LocalDate;
import java.util.Objects;

/**
 * Запис про футбольний матч для збереження у CSV.
 */
public class MatchRecord {

    @CsvColumn("господарі")
    private final String homeTeam;

    @CsvColumn("гості")
    private final String awayTeam;

    @CsvColumn("дата")
    private final LocalDate date;

    @CsvColumn("рахунок господарів")
    private final int homeScore;

    @CsvColumn("рахунок гостей")
    private final int awayScore;

    @CsvColumn("тур")
    private final int round;

    public MatchRecord(String homeTeam, String awayTeam,
                       LocalDate date, int homeScore,
                       int awayScore, int round) {
        this.homeTeam = Objects.requireNonNull(homeTeam);
        this.awayTeam = Objects.requireNonNull(awayTeam);
        this.date = Objects.requireNonNull(date);
        this.homeScore = homeScore;
        this.awayScore = awayScore;
        this.round = round;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getHomeScore() {
        return homeScore;
    }

    public int getAwayScore() {
        return awayScore;
    }

    public int getRound() {
        return round;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MatchRecord other)) return false;

        return homeScore == other.homeScore
                && awayScore == other.awayScore
                && round == other.round
                && homeTeam.equals(other.homeTeam)
                && awayTeam.equals(other.awayTeam)
                && date.equals(other.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(homeTeam, awayTeam, date,
                homeScore, awayScore, round);
    }
    /**
 * Створює запис матчу з рядка CSV.
 */
public static MatchRecord fromCsv(String line) {
    java.util.List<String> values = new java.util.ArrayList<>();
    StringBuilder current = new StringBuilder();
    boolean insideQuotes = false;

    for (int i = 0; i < line.length(); i++) {
        char c = line.charAt(i);

        if (c == '"') {
            if (insideQuotes && i + 1 < line.length()
                    && line.charAt(i + 1) == '"') {
                current.append('"');
                i++;
            } else {
                insideQuotes = !insideQuotes;
            }
        } else if (c == ',' && !insideQuotes) {
            values.add(current.toString());
            current.setLength(0);
        } else {
            current.append(c);
        }
    }

    values.add(current.toString());

    if (insideQuotes || values.size() != 6) {
        throw new IllegalArgumentException("Неправильний формат CSV");
    }

    return new MatchRecord(
            values.get(0),
            values.get(1),
            java.time.LocalDate.parse(values.get(2)),
            Integer.parseInt(values.get(3)),
            Integer.parseInt(values.get(4)),
            Integer.parseInt(values.get(5))
    );
}
}