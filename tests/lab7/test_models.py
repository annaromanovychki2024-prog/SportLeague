"""Tests for sports league models."""

import pytest

from kzp_lab07.models import (
    GroupMatch,
    LeagueSummary,
    PlayoffMatch,
)


def test_group_match_points():
    match = GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1)
    assert match.points() == (3, 0)


def test_draw_points():
    match = GroupMatch("Вовки", "Леви", "2026-01-01", 1, 1, 1)
    assert match.points() == (1, 1)


def test_playoff_match_points():
    match = PlayoffMatch("Вовки", "Леви", "2026-01-01", 2, 1, 4)
    assert match.points() == (2, 0)


def test_property_validation():
    match = GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1)

    with pytest.raises(ValueError):
        match.home_score = -1

    with pytest.raises(ValueError):
        match.home = ""


def test_equality():
    first = GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1)
    second = GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1)

    assert first == second


def test_frozen_dataclass():
    summary = LeagueSummary(2, 5, 3, 4)

    with pytest.raises(AttributeError):
        summary.total_goals = 10


def test_string_methods():
    match = GroupMatch("Вовки", "Леви", "2026-01-01", 2, 1, 1)

    assert "Вовки" in str(match)
    assert "GroupMatch" in repr(match)
