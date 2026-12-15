"""Tests for league analysis."""

from kzp_lab07.analysis import (
    calculate_standings,
    calculate_summary,
    get_unique_teams,
    matches_by_round,
)
from kzp_lab07.models import GroupMatch, PlayoffMatch


def test_summary():
    matches = [
        GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1),
        PlayoffMatch("Орли", "Тигри", "2026-01-02", 3, 0, 4),
    ]

    summary = calculate_summary(matches)

    assert summary.match_count == 2
    assert summary.total_goals == 6
    assert summary.max_goal_difference == 3
    assert summary.unique_teams == 4


def test_empty_summary():
    summary = calculate_summary([])

    assert summary.match_count == 0
    assert summary.total_goals == 0
    assert summary.max_goal_difference == 0


def test_matches_by_round():
    matches = [
        GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1),
        GroupMatch("Орли", "Тигри", "2026-01-02", 1, 0, 1),
    ]

    assert matches_by_round(matches) == {1: 2}


def test_unique_teams():
    matches = [
        GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1),
    ]

    assert get_unique_teams(matches) == ["Вовки", "Леви"]


def test_standings():
    matches = [
        GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1),
        PlayoffMatch("Вовки", "Орли", "2026-01-02", 1, 2, 4),
    ]

    standings = calculate_standings(matches)

    assert standings["Вовки"] == 3
    assert standings["Леви"] == 0
    assert standings["Орли"] == 2


def test_empty_standings():
    assert calculate_standings([]) == {}
