"""Report generation for the sports league."""

from pathlib import Path

from kzp_lab07.analysis import (
    calculate_standings,
    calculate_summary,
    get_unique_teams,
    matches_by_round,
)
from kzp_lab07.models import Match


def create_report(
    matches: list[Match],
    selected_round: int | None = None,
) -> str:
    """Create a text report with league statistics."""
    summary = calculate_summary(matches)
    rounds = matches_by_round(matches)
    teams = get_unique_teams(matches)

    lines = [
        "ЗВІТ СПОРТИВНОЇ ЛІГИ",
        "==============================",
        f"Загальна кількість голів: {summary.total_goals}",
        f"Найбільша різниця рахунку: {summary.max_goal_difference}",
        "",
        "Кількість матчів за турами:",
    ]

    for round_number, count in rounds.items():
        lines.append(f"Тур {round_number}: {count} матч(ів)")

    lines.extend(["", "Унікальні команди:"])
    lines.extend(teams)

    if selected_round is not None:
        count = sum(1 for match in matches if match.round_number == selected_round)
        lines.extend(
            [
                "",
                f"Матчі вибраного туру: {count}",
            ]
        )
    standings = calculate_standings(matches)
    lines.extend(["", "Турнірна таблиця (очки):"])

    for team, points in standings.items():
        lines.append(f"{team}: {points}")
    return "\n".join(lines) + "\n"


def save_report(content: str, path: str | Path) -> None:
    """Save report text to a UTF-8 file."""
    output_path = Path(path)
    output_path.parent.mkdir(parents=True, exist_ok=True)
    output_path.write_text(content, encoding="utf-8")
