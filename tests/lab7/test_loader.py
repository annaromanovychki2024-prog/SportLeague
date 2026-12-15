"""Tests for CSV loading."""

import pytest

from kzp_lab07.errors import DataValidationError
from kzp_lab07.loader import load_matches
from kzp_lab07.models import GroupMatch, PlayoffMatch


def test_load_matches(tmp_path):
    csv_file = tmp_path / "matches.csv"
    csv_file.write_text(
        "home,away,date,home_score,away_score,round\n"
        "Вовки,Леви,2026-01-01,2,1,1\n"
        "Орли,Тигри,2026-01-02,1,0,4\n",
        encoding="utf-8",
    )

    matches = load_matches(csv_file)

    assert len(matches) == 2
    assert isinstance(matches[0], GroupMatch)
    assert isinstance(matches[1], PlayoffMatch)


def test_empty_file(tmp_path):
    csv_file = tmp_path / "empty.csv"
    csv_file.write_text(
        "home,away,date,home_score,away_score,round\n",
        encoding="utf-8",
    )

    assert load_matches(csv_file) == []


def test_invalid_data(tmp_path):
    csv_file = tmp_path / "invalid.csv"
    csv_file.write_text(
        "home,away,date,home_score,away_score,round\nВовки,Леви,2026-01-01,-2,1,1\n",
        encoding="utf-8",
    )

    with pytest.raises(DataValidationError):
        load_matches(csv_file)


def test_missing_columns(tmp_path):
    csv_file = tmp_path / "bad.csv"
    csv_file.write_text("home,away\nВовки,Леви\n", encoding="utf-8")

    with pytest.raises(DataValidationError):
        load_matches(csv_file)
