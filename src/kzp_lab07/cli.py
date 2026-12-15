"""Command-line interface for the sports league application."""

import argparse
import sys

from kzp_lab07.errors import SportLeagueError
from kzp_lab07.loader import load_matches
from kzp_lab07.reporting import create_report, save_report


def main() -> int:
    """Run the command-line application."""
    parser = argparse.ArgumentParser(description="Аналіз спортивної ліги")
    parser.add_argument("input", help="Шлях до CSV-файлу")
    parser.add_argument("output", help="Шлях до звіту")
    parser.add_argument(
        "--round",
        type=int,
        dest="selected_round",
        help="Номер туру для фільтрації",
    )

    args = parser.parse_args()

    try:
        matches = load_matches(args.input)

        report = create_report(matches, args.selected_round)
        save_report(report, args.output)

        print(f"Звіт успішно створено: {args.output}")
        return 0

    except SportLeagueError as error:
        print(f"Помилка: {error}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    raise SystemExit(main())
