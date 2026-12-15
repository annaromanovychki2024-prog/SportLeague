"""Tests for the command-line interface."""

import sys

from kzp_lab07.cli import main


def test_cli_success(tmp_path, monkeypatch):
    input_file = tmp_path / "matches.csv"
    output_file = tmp_path / "report.txt"

    input_file.write_text(
        "home,away,date,home_score,away_score,round\nВовки,Леви,2026-01-01,2,1,1\n",
        encoding="utf-8",
    )

    monkeypatch.setattr(
        sys,
        "argv",
        ["cli", str(input_file), str(output_file)],
    )

    assert main() == 0
    assert output_file.exists()
    assert "ЗВІТ СПОРТИВНОЇ ЛІГИ" in output_file.read_text(encoding="utf-8")


def test_cli_missing_file(tmp_path, monkeypatch):
    output_file = tmp_path / "report.txt"

    monkeypatch.setattr(
        sys,
        "argv",
        ["cli", str(tmp_path / "missing.csv"), str(output_file)],
    )

    assert main() == 1
