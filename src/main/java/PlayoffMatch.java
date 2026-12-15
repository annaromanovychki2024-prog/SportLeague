
import java.time.LocalDate;

/** Матч плей-оф. */
public final class PlayoffMatch extends Match {

    public PlayoffMatch(String homeTeam, String awayTeam,
                        int homeScore, int awayScore, int attendance) {
        super(homeTeam, awayTeam, homeScore, awayScore,
              attendance, MatchKind.PLAYOFF);
    }

    public PlayoffMatch(String homeTeam, String awayTeam, LocalDate date,
                        int homeScore, int awayScore,
                        int round, int attendance) {
        super(homeTeam, awayTeam, date, homeScore, awayScore,
              round, attendance, MatchKind.PLAYOFF);
    }

    /** Перемога — 3 очки, нічия або поразка — 0. */
    @Override
    public int calculatePoints() {
        return getHomeScore() > getAwayScore() ? 3 : 0;
    }
}
