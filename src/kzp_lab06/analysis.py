def analyze_matches(matches: list[dict], target_round: int = 2) -> dict:
    filtered = [
        match for match in matches
        if match["round"] == target_round
    ]

    matches_per_round = {
        round_number: sum(1 for match in matches if match["round"] == round_number)
        for round_number in sorted({match["round"] for match in matches})
    }

    teams = {
        team
        for match in matches
        for team in (match["home"], match["away"])
    }

    total_goals = sum(
        match["home_score"] + match["away_score"]
        for match in matches
    )

    largest_difference = max(
        (
            abs(match["home_score"] - match["away_score"])
            for match in matches
        ),
        default=0,
    )

    return {
        "filtered_matches": filtered,
        "matches_per_round": matches_per_round,
        "teams": sorted(teams),
        "total_goals": total_goals,
        "largest_difference": largest_difference,
    }


def describe_matches(*matches: dict, **options) -> str:
    title = options.get("title", "Результати спортивної ліги")
    return f"{title}: {len(matches)} матч(ів)"