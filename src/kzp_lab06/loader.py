import csv
from pathlib import Path

REQUIRED_COLUMNS = {
    "home",
    "away",
    "date",
    "home_score",
    "away_score",
    "round",
}


def load_matches(path: str | Path) -> list[dict]:
    matches = []

    try:
        with Path(path).open("r", encoding="utf-8", newline="") as file:
            reader = csv.DictReader(file)

            if not reader.fieldnames:
                raise ValueError("CSV-файл порожній або не має заголовків")

            missing = REQUIRED_COLUMNS - set(reader.fieldnames)
            if missing:
                raise ValueError(f"Відсутні стовпці: {', '.join(sorted(missing))}")

            for row_number, row in enumerate(reader, start=2):
                if any(not value or not value.strip() for value in row.values()):
                    raise ValueError(f"Порожнє значення у рядку {row_number}")

                try:
                    row["home_score"] = int(row["home_score"])
                    row["away_score"] = int(row["away_score"])
                    row["round"] = int(row["round"])
                except ValueError as error:
                    raise ValueError(
                        f"Некоректне числове значення у рядку {row_number}"
                    ) from error

                matches.append(row)

    except OSError as error:
        raise ValueError(f"Не вдалося прочитати файл: {path}") from error

    return matches