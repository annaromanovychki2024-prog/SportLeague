"""Analysis functions for sports league matches."""

from typing import Protocol

from kzp_lab07.models import LeagueSummary, Match


class MatchProtocol(Protocol):
    """Protocol describing the required match interface."""

    home: str
    away: str
    home_score: int
    away_score: int
    round_number: int

    def points(self) -> tuple[int, int]:
        """Return points for both teams."""


def calculate_summary(matches: list[Match]) -> LeagueSummary:
    """Calculate general league statistics."""
    teams = {team for match in matches for team in (match.home, match.away)}

    return LeagueSummary(
        match_count=len(matches),
        total_goals=sum(match.home_score + match.away_score for match in matches),
        max_goal_difference=max(
            (abs(match.home_score - match.away_score) for match in matches),
            default=0,
        ),
        unique_teams=len(teams),
    )


def matches_by_round(
    matches: list[MatchProtocol],
) -> dict[int, int]:
    """Count matches in each round."""
    result: dict[int, int] = {}

    for match in matches:
        result[match.round_number] = result.get(match.round_number, 0) + 1

    return dict(sorted(result.items()))


def get_unique_teams(matches: list[MatchProtocol]) -> list[str]:
    """Return sorted unique team names."""
    return sorted({team for match in matches for team in (match.home, match.away)})


def calculate_standings(
    matches: list[MatchProtocol],
) -> dict[str, int]:
    """Calculate team points without checking concrete match types."""
    standings: dict[str, int] = {}

    for match in matches:
        home_points, away_points = match.points()

        standings[match.home] = standings.get(match.home, 0) + home_points
        standings[match.away] = standings.get(match.away, 0) + away_points

    return dict(sorted(standings.items(), key=lambda item: (-item[1], item[0])))
