import pytest

from kzp_lab06.analysis import analyze_matches, describe_matches
from kzp_lab06.loader import load_matches
from kzp_lab06.reporting import write_report


def test_load_matches():
    matches = load_matches("data/matches_python.csv")
    assert len(matches) == 7
    assert matches[0]["home_score"] == 2


def test_analysis():
    matches = load_matches("data/matches_python.csv")
    result = analyze_matches(matches)

    assert result["total_goals"] == 20
    assert result["largest_difference"] == 5
    assert len(result["teams"]) == 5
    assert len(result["filtered_matches"]) == 2


def test_empty_analysis():
    result = analyze_matches([])

    assert result["total_goals"] == 0
    assert result["largest_difference"] == 0
    assert result["teams"] == []


def test_describe_matches():
    assert describe_matches(title="Тест") == "Тест: 0 матч(ів)"


def test_report(tmp_path):
    result = analyze_matches(load_matches("data/matches_python.csv"))
    output = tmp_path / "report.txt"

    write_report(result, output)

    assert output.exists()
    assert "Загальна кількість голів: 20" in output.read_text(encoding="utf-8")


def test_bad_number(tmp_path):
    csv_file = tmp_path / "bad.csv"
    csv_file.write_text(
        "home,away,date,home_score,away_score,round\n"
        "Леви,Орли,2026-09-01,abc,1,1\n",
        encoding="utf-8",
    )

    with pytest.raises(ValueError):
        load_matches(csv_file)