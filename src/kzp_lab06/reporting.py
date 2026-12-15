from pathlib import Path


def write_report(result: dict, output_path: str | Path) -> None:
    lines = [
        "ЗВІТ СПОРТИВНОЇ ЛІГИ",
        "=" * 30,
        f"Загальна кількість голів: {result['total_goals']}",
        f"Найбільша різниця рахунку: {result['largest_difference']}",
        "",
        "Кількість матчів за турами:",
    ]

    for round_number, count in sorted(result["matches_per_round"].items()):
        lines.append(f"Тур {round_number}: {count} матч(ів)")

    lines.extend([
        "",
        "Унікальні команди:",
        *result["teams"],
        "",
        f"Матчі вибраного туру: {len(result['filtered_matches'])}",
    ])

    path = Path(output_path)
    path.parent.mkdir(parents=True, exist_ok=True)

    with path.open("w", encoding="utf-8", newline="\n") as file:
        file.write("\n".join(lines) + "\n")