import argparse
import sys

from kzp_lab06.analysis import analyze_matches
from kzp_lab06.loader import load_matches
from kzp_lab06.reporting import write_report


def main() -> int:
    parser = argparse.ArgumentParser(description="Обробка даних спортивної ліги")
    parser.add_argument("input", help="Шлях до CSV-файлу")
    parser.add_argument("output", help="Шлях для збереження звіту")
    parser.add_argument("--round", type=int, default=2, dest="target_round")
    args = parser.parse_args()

    try:
        matches = load_matches(args.input)
        result = analyze_matches(matches, args.target_round)
        write_report(result, args.output)
        print(f"Звіт успішно збережено: {args.output}")
        return 0
    except (ValueError, OSError) as error:
        print(f"Помилка: {error}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    raise SystemExit(main())