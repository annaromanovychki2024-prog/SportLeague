/** Матч плей-оф. */
public final class PlayoffMatch extends Match {

    public PlayoffMatch(String homeTeam, String awayTeam,
                        int homeScore, int awayScore, int attendance) {
        super(homeTeam, awayTeam, homeScore, awayScore,
              attendance, MatchKind.PLAYOFF);
    }

    /** Перемога — 3 очки, нічия або поразка — 0. */
    @Override
    public int calculatePoints() {
        return getHomeScore() > getAwayScore() ? 3 : 0;
    }
}