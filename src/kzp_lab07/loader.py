"""CSV loading functions for sports league matches."""

import csv
from pathlib import Path

from kzp_lab07.errors import DataValidationError
from kzp_lab07.models import GroupMatch, Match, PlayoffMatch

REQUIRED_COLUMNS = {
    "home",
    "away",
    "date",
    "home_score",
    "away_score",
    "round",
}


def load_matches(path: str | Path) -> list[Match]:
    """Load matches from a CSV file and convert rows into objects."""
    file_path = Path(path)

    try:
        with file_path.open("r", encoding="utf-8", newline="") as file:
            reader = csv.DictReader(file)

            if reader.fieldnames is None:
                raise DataValidationError("CSV-файл порожній або не має заголовків")

            if not REQUIRED_COLUMNS.issubset(reader.fieldnames):
                raise DataValidationError("У CSV відсутні обов'язкові стовпці")

            matches = []

            for row_number, row in enumerate(reader, start=2):
                try:
                    home_score = int(row["home_score"])
                    away_score = int(row["away_score"])
                    round_number = int(row["round"])

                    match_class = PlayoffMatch if round_number >= 4 else GroupMatch

                    match = match_class(
                        home=row["home"],
                        away=row["away"],
                        date=row["date"],
                        home_score=home_score,
                        away_score=away_score,
                        round_number=round_number,
                    )
                    matches.append(match)

                except (ValueError, TypeError) as error:
                    raise DataValidationError(
                        f"Некоректні дані у рядку {row_number}: {error}"
                    ) from error

            return matches

    except OSError as error:
        raise DataValidationError(f"Не вдалося відкрити файл: {file_path}") from error
