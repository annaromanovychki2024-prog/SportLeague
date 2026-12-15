
/** Матч регулярного чемпіонату. */
public final class LeagueMatch extends Match {

    public LeagueMatch(String homeTeam, String awayTeam,
                       int homeScore, int awayScore, int attendance) {
        super(homeTeam, awayTeam, homeScore, awayScore,
              attendance, MatchKind.LEAGUE);
    }

    /** Перемога — 3 очки, нічия — 1, поразка — 0. */
    @Override
    public int calculatePoints() {
        if (getHomeScore() > getAwayScore()) {
            return 3;
        }
        if (getHomeScore() == getAwayScore()) {
            return 1;
        }
        return 0;
    }
}
